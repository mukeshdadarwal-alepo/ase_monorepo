package com.alepo.se.crm.subscriber.service.impl;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.DateUtil;
import com.alepo.se.administrator.utils.Result;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.inventory.threadlocal.CanceledInventoriesThreadLocal;
import com.alepo.se.crm.pc.constants.ProductCatalogErrorKeys;
import com.alepo.se.crm.pc.constants.ServiceOptionType;
import com.alepo.se.crm.pc.exception.NoSuchServiceOptionsException;
import com.alepo.se.crm.pc.model.ServiceOptionContractFees;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceOptionsFees;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.pc.service.FeesTypeLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.enums.RenewalOptions;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.enums.SubscriberType;
import com.alepo.se.crm.subscriber.exception.NoSuchServicesTransactionsException;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.model.impl.ServicesTransactionsImpl;
import com.alepo.se.crm.subscriber.model.impl.SubscriberDetailImpl;
import com.alepo.se.crm.subscriber.model.impl.SubscriberImpl;
import com.alepo.se.crm.subscriber.model.util.BaseModelComparator;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsUpdateHistoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.ServicesTransactionsLocalServiceBaseImpl;
import com.alepo.se.crm.subscriber.utils.MetaDataUtils;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.google.common.collect.Sets;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.Method;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.StringJoiner;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.osgi.service.component.annotations.Component;


/**
 * The ServicesTransactionsLocalServiceImpl class provides a local service implementation
 * for processing service transactions. It extends
 * ServicesTransactionsLocalServiceBaseImpl to inherit base service functionalities and
 * provides additional business logic for service transactions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.ServicesTransactions", service = AopService.class)
public class ServicesTransactionsLocalServiceImpl extends ServicesTransactionsLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalService</code>
     * via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil</
     * code>.
     */

    private static final Log logger = LogFactoryUtil.getLog(ServicesTransactionsLocalServiceImpl.class);
    private static final int BARRED = 1;
    private static final int UNBARRED = 0;
    private static boolean isDeriveFlagChecked = false;
    /**
     * A map to store the mapping of services transactions implementation method names to
     * their corresponding Method objects. The TreeMap is initialized with
     * case-insensitive ordering to facilitate method name lookup regardless of the case
     * used.
     *
     * @AIGeneratedComment.
     */
    private static Map<String, Method> servicesTransactionsImplMethodMap = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
    /**
     * A map to store the mapping of subscriber implementation method names to their
     * corresponding Method objects. The TreeMap is initialized with case-insensitive
     * ordering to allow for flexible method name lookup.
     *
     * @AIGeneratedComment.
     */
    private static Map<String, Method> subscriberImplGetMethodMap = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
    /**
     * A map to store getter methods of the SubscriberDetails implementation classes. This
     * map is case-insensitive and allows for the retrieval of method references based on
     * string keys, facilitating dynamic invocation of getter methods without hardcoding
     * them.
     *
     * @AIGeneratedComment.
     */
    private static Map<String, Method> subscriberDetailsImplGetMethodMap = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
    /**
     * A DecimalFormat instance for formatting currency values according to the pattern
     * defined in the system's configuration. This field is initialized with a format
     * pattern retrieved from the configuration, ensuring consistent currency formatting
     * across the application.
     *
     * @AIGeneratedComment.
     */
    private DecimalFormat currencyFormat = new DecimalFormat(ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf").get("currencyFormat"));
    static
    {
        try
        {
            servicesTransactionsImplMethodMap = AjaxHelper.getSetterMethods(ServicesTransactionsImpl.class);
            subscriberImplGetMethodMap = AjaxHelper.getGetterMethods(SubscriberImpl.class);
            subscriberDetailsImplGetMethodMap = AjaxHelper.getGetterMethods(SubscriberDetailImpl.class);
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
            logger.debug("Not able to get Getter method of Subscriber or ServicesTransactions class.");
        }
    }

    /**
     * Adds a new service transaction for a subscriber with the specified details and
     * service options. This method creates a record of a service transaction, capturing
     * all relevant data such as subscriber information, service option details, and any
     * additional input parameters. It also updates the services transaction index
     * accordingly.
     *
     * @param subscriber The subscriber for whom the service transaction is being added.
     * @param subscriberDetail Additional details about the subscriber that may be
     *            relevant to the transaction.
     * @param serviceOption The service option that is being transacted.
     * @param inputDataParam A map containing any other input parameters for the
     *            transaction.
     * @param servicesTransactionIndex A StringJoiner that is used to keep track of
     *            service transaction indices.
     * @return The newly created ServicesTransactions object representing the transaction.
     *
     * @AIGeneratedComment.
     */
    public ServicesTransactions addServicesTransactions(Subscriber subscriber, SubscriberDetail subscriberDetail, ServiceOptions serviceOption,
            Map<String, String> inputDataParam, StringJoiner servicesTransactionIndex)
            throws SystemException, NumberFormatException, PortalException, AlepoRollBackException
    {
        String subscriberToken = "";
        // Remove subscription token if fixed validity (e.g. validity - 2 hour, 3 days)
        // service is expired.
        // SER-3166
        if (serviceOption.isAutoRenew() || serviceOption.isPerpetual())
        {
            subscriberToken = subscriber.getUsertokens();
        }
        else
        {
            subscriberToken = removeSubscriptionToken(serviceOption, subscriber);
        }
        logger.info("tokens to validate" + subscriberToken);
        ServiceOptionsLocalServiceUtil.validateServices(serviceOption, subscriberToken);
        // validate required tokens by not considering pending services of subscriber
        validateRequiredTokens(subscriber, serviceOption);
        ServicesTransactions servicesTransaction = createServicesTransactions(
                CounterLocalServiceUtil.increment(ServicesTransactions.class.getName(), 1));
        servicesTransaction.setUserIndex(subscriber.getSubscriberIndex());
        servicesTransaction.setServiceIndex(serviceOption.getServiceIndex());
        // SER-4364:Service is in pending state on purchase, when the billing policy is
        // start on first connect.
        if (subscriber.getState().equals(SubscriberState.UNAPPROVED) || subscriber.getState().equals(SubscriberState.NOT_STARTED)
                || servicesTransaction.fetchService().isExternalActivationRequired())
        {
            servicesTransaction.setState(ServiceState.PENDING.getIntValue());
        }
        else
        {
            // SER-4890:SE - cancelNotActivatedService Services are getting billed
            servicesTransaction.setServiceActivationDate(ContextHelperUtil.getContextDate());
            servicesTransaction.setStartDate(ContextHelperUtil.getContextDate());
            servicesTransaction.setState(ServiceState.ACTIVE.getIntValue());
        }
        servicesTransaction.setServicePurchaseDate(ContextHelperUtil.getContextDate());
        servicesTransaction.setServiceOptionIndex((int) serviceOption.getServiceOptionIndex());
        servicesTransaction.setPlanIndex(subscriber.getProductIndex());
        servicesTransaction.setBarringStatus(subscriber.getBarringStatus());
        servicesTransaction.setSuspendDate(subscriber.getSuspendDate());
        setRenewalOptions(servicesTransaction, serviceOption);
        servicesTransaction.setEndDate(calculateEndDate(servicesTransaction, serviceOption, subscriber));
        servicesTransaction.updateTokens(serviceOption);
        mapServiceParameter(servicesTransaction, inputDataParam, serviceOption, subscriber, subscriberDetail, true, true, servicesTransactionIndex);
        servicesTransaction = addServicesTransactions(servicesTransaction);
        return servicesTransaction;
    }


    /**
     * Calculates the end date of a service transaction based on the service option and
     * subscriber details. This method determines when the service provided to a
     * subscriber will expire by taking into account the duration of the service option
     * and any subscriber-specific factors that may influence the end date.
     *
     * @param servicesTransaction The service transaction for which the end date is being
     *            calculated.
     * @param serviceOption The service option that defines the duration of the service.
     * @param subscriber The subscriber to whom the service is provided.
     * @return The calculated end date for the service transaction.
     *
     * @AIGeneratedComment.
     */
    public Date calculateEndDate(ServicesTransactions servicesTransaction, ServiceOptions serviceOption, Subscriber subscriber)
            throws PortalException, SystemException, AlepoRollBackException
    {
        if (serviceOption.isPerpetual())
        {
            logger.info("Service Option is perpetual so not setting end date " + serviceOption.getServiceOptionName());
            return servicesTransaction.getEndDate();
        }
        else
        {
            logger.info("Setting service end date for service option : " + serviceOption.getServiceOptionName());
            // as per fix in ARI-98 ATDD - Purchase service On Purchase of Add on
            // Service after Some days of user Addition Service &
            // Bank Validity Differ in behaviour from API And CRM Also User payment
            // balance not updated correctly.
            Date endDate = null;
            // adding expiry date chk in case add on service is purchased at the time of
            // user addition. SER-480
            endDate = BillingPolicyLocalServiceUtil.getEndDate(subscriber.getBillingPolicyIndex(), serviceOption, subscriber.getStartDate(),
                    ContextHelperUtil.getContextDate());
            logger.info("Service valid upto :" + endDate);
            return endDate;
        }
    }


    /**
     * Sets the renewal options for a service transaction based on the provided service
     * option. This method is responsible for updating the service transaction with
     * information related to renewal, such as renewal price and period, according to the
     * specifics of the service option.
     *
     * @param serviceTransaction The service transaction to be updated with renewal
     *            options.
     * @param serviceOption The service option that provides the renewal parameters.
     *
     * @AIGeneratedComment.
     */
    private void setRenewalOptions(ServicesTransactions serviceTransaction, ServiceOptions serviceOption)
    {
        int renewalOptionValue = determineRenewalOptionValue(serviceOption);
        if (renewalOptionValue != 0)
        {
            serviceTransaction.setRenewalOptions(renewalOptionValue);
            logger.info("Renewal option set to: " + renewalOptionValue);
        }
        else
        {
            logger.warn("No valid renewal option identified for the given service option");
        }
    }


    public int determineRenewalOptionValue(ServiceOptions serviceOption)
    {
        if (serviceOption.getExpiresAfterCycles() > 0)
        {
            return RenewalOptions.EXPIRES_AFTER_N_CYCLE.getIntValue();
        }
        else if (serviceOption.isPerpetual())
        {
            return RenewalOptions.PERPETUAL.getIntValue();
        }
        else if (serviceOption.getValidityDays() > 0 || serviceOption.getValidityHours() > 0)
        {
            return RenewalOptions.FIX_VALIDITY.getIntValue();
        }
        else if (serviceOption.isAutoRenew())
        {
            if (serviceOption.getRecurringFeeCycle() == 1)
                return RenewalOptions.AUTO_RENEW_EVERY_CYCLE.getIntValue();
            if (serviceOption.getRecurringFeeCycle() > 1)
                return RenewalOptions.RENEW_FOR_RECURRING_CYCLE_MORE_THAN_ONE.getIntValue();
        }
        return 0;
    }


    /**
     * Validates that a subscriber has all the required tokens for a given service option.
     * This method ensures compliance with service option requirements by checking the
     * subscriber's tokens against the tokens required by the service option.
     *
     * @param subscriber The subscriber whose tokens are to be validated.
     * @param serviceOption The service option against which the subscriber's tokens will
     *            be checked.
     * @throws InvalidTokenException If the subscriber does not have all the required
     *             tokens.
     *
     * @AIGeneratedComment.
     */
    private void validateRequiredTokens(Subscriber subscriber, ServiceOptions serviceOption)
            throws AlepoRollBackException, SystemException, PortalException
    {
        if (subscriber.getUsertokens() != null && !subscriber.getUsertokens().equals(""))
        {
            String[] subscriberToken = getTokensArray(fetchServiceTokensFromServicesTransactions(subscriber, serviceOption));
            String[] serviceOptionToken = getTokensArray(serviceOption.getRequiredTokens());
            long tokensCount = Arrays.asList(serviceOptionToken).parallelStream().filter(serviceOptionTokenString -> {
                for (String userToken : subscriberToken)
                {
                    if (userToken.equals(serviceOptionTokenString))
                    {
                        return true;
                    }
                }
                return false;
            }).count();
            if (tokensCount != serviceOptionToken.length)
            {
                throw new AlepoRollBackException(ProductCatalogErrorKeys.KEY_INVALID_REQUIRED_TOKENS);
            }
        }
    }


    /**
     * Retrieves a list of service tokens associated with a subscriber for a given service
     * option. This method is used to fetch tokens from service transactions that are
     * relevant to the subscriber's current service options, aiding in the management of
     * service-specific tokens.
     *
     * @param subscriber The subscriber whose service tokens are to be fetched.
     * @param serviceOption The service option for which tokens are to be retrieved.
     * @return A string of service tokens associated with the subscriber for the specified
     *         service option.
     *
     * @AIGeneratedComment.
     */
    private String fetchServiceTokensFromServicesTransactions(Subscriber subscriber, ServiceOptions serviceOption)
            throws SystemException, PortalException
    {
        List<ServicesTransactions> serviceTransactionsList = getServiceTransactionsOfSubscriberNotequal(subscriber.getSubscriberIndex(),
                subscriber.getPIndex(), -1);
        StringBuilder serviceTokens = new StringBuilder();
        for (ServicesTransactions servicesTxn : serviceTransactionsList)
        {
            if (StringUtils.isNotBlank(servicesTxn.getServiceTokens()))
            {
                serviceTokens.append(StringPool.COMMA);
                serviceTokens.append(servicesTxn.getServiceTokens());
            }
        }
        logger.debug(serviceTokens.toString());
        return serviceTokens.toString().replaceFirst(StringPool.COMMA, "");
    }


    /**
     * Removes a subscription token from a subscriber's record based on the service
     * options. This method is used to manage a subscriber's active tokens, ensuring that
     * tokens associated with certain service options are correctly removed when no longer
     * applicable.
     *
     * @param serviceOption The service options that may require a token to be removed.
     * @param subscriber The subscriber from whose record the token will be removed.
     * @return The updated string of tokens for the subscriber after removal of the
     *         specified token.
     *
     * @AIGeneratedComment.
     */
    private String removeSubscriptionToken(ServiceOptions serviceOption, Subscriber subscriber)
    {
        Map<String, String> serviceOptionsDisallowedTokens = new HashMap<String, String>();
        Arrays.stream(getTokensArray(serviceOption.getDisallowedTokens())).forEach((disallowedToken) -> {
            serviceOptionsDisallowedTokens.put(disallowedToken, null);
        });
        Map<String, String> allExpiredDisallowedTokens = new HashMap<String, String>();
        // This map is to check if there are two active services one with expiration date
        // reached and one which is yet to reach its expiration date.
        Map<Integer, Integer> activeServicesOption = new HashMap<Integer, Integer>();
        if (!serviceOptionsDisallowedTokens.isEmpty())
        {
            try
            {
                getActiveServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(), subscriber.getProductIndex()).stream()
                        .forEach(servicesTransactions -> {
                            activeServicesOption.put(servicesTransactions.getServiceOptionIndex(), servicesTransactions.getServiceIndex());
                        });
                List<ServicesTransactions> expiredServicesList = getExpiredServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(),
                        subscriber.getProductIndex()).stream()
                        .filter(servicesTransactions -> servicesTransactions.getState() == ServiceState.ACTIVE.getIntValue())
                        .collect(Collectors.toList());
                if (expiredServicesList != null)
                {
                    logger.info("expired servicesCount" + expiredServicesList.size());
                    for (Iterator<ServicesTransactions> iterator = expiredServicesList.iterator(); iterator.hasNext();)
                    {
                        ServicesTransactions servicesTransactions = (ServicesTransactions) iterator.next();
                        if (activeServicesOption != null && servicesTransactions != null
                                && !activeServicesOption.containsKey(servicesTransactions.getServiceOptionIndex()))
                        {
                            ServiceOptions expiredServiceOptions = ServiceOptionsLocalServiceUtil
                                    .getServiceOptions((long) servicesTransactions.getServiceOptionIndex());
                            logger.info("expired required tokens" + expiredServiceOptions.getProvidesTokens());
                            // Expired auto renew service should not be considered.
                            if (!expiredServiceOptions.isAutoRenew())
                            {
                                Arrays.stream(getTokensArray(expiredServiceOptions.getProvidesTokens())).forEach((disallowedToken) -> {
                                    allExpiredDisallowedTokens.put(disallowedToken, null);
                                });
                            }
                        }
                    }
                    return prepareSubscriberToken(serviceOptionsDisallowedTokens, allExpiredDisallowedTokens, subscriber.getUsertokens());
                }
            }
            catch (PortalException | SystemException e)
            {
                return subscriber.getUsertokens();
            }
        }
        return subscriber.getUsertokens();
    }


    /**
     * Prepares a token for a subscriber by filtering out disallowed and expired tokens.
     * This method ensures that the subscriber is only associated with valid and permitted
     * tokens by cross-referencing the provided tokens with disallowed and expired tokens
     * lists.
     *
     * @param serviceOptionsDisallowedTokens A map of tokens that are disallowed for the
     *            service options.
     * @param allExpiredDisallowedTokens A map of tokens that have expired and are
     *            disallowed.
     * @param subscriberTokens A string of tokens associated with a subscriber.
     * @return A string of filtered subscriber tokens, excluding any disallowed or expired
     *         tokens.
     *
     * @AIGeneratedComment.
     */
    private String prepareSubscriberToken(Map<String, String> serviceOptionsDisallowedTokens, Map<String, String> allExpiredDisallowedTokens,
            String subscriberTokens)
    {
        logger.info("SubscriberToken" + subscriberTokens);
        StringBuffer subscriberToken = new StringBuffer();
        String tokens[] = getTokensArray(subscriberTokens);
        for (int i = 0; i < tokens.length; i++)
        {
            if (serviceOptionsDisallowedTokens.containsKey(tokens[i]) && allExpiredDisallowedTokens.containsKey(tokens[i]))
            {
                continue;
            }
            subscriberToken.append(tokens[i]);
            if ((tokens.length - 1) != i)
            {
                subscriberToken.append(",");
            }
        }
        logger.info("calculated subscriberToken" + subscriberToken.toString());
        return subscriberToken.toString();
    }


    /**
     * Converts a string of tokens separated by commas into an array of individual tokens.
     * This method is typically used to parse a configuration setting or input where
     * multiple tokens are provided in a single string, facilitating further processing of
     * individual tokens.
     *
     * @param tokens A string containing tokens separated by commas.
     * @return An array of strings, each representing a single token.
     *
     * @AIGeneratedComment.
     */
    private String[] getTokensArray(String tokens)
    {
        if (StringUtils.isNotBlank(tokens))
        {
            if (tokens.contains(","))
            {
                return tokens.split(",");
            }
            else
            {
                String[] userTokensA = new String[1];
                userTokensA[0] = tokens;
                return userTokensA;
            }
        }
        else
        {       // returning empty array
            String[] userTokensA = new String[0];
            return userTokensA;
        }
    }


    /**
     * Sets the end date for a service transaction based on the associated service option
     * and subscriber. This method calculates the appropriate end date for a service
     * transaction and applies it, which is essential for tracking service durations and
     * expirations.
     *
     * @param servicesTransaction The transaction to be updated with an end date.
     * @param serviceOption The service option that influences the end date calculation.
     * @param subscriber The subscriber related to the transaction.
     * @return The updated services transaction with the new end date set.
     *
     * @AIGeneratedComment.
     */
    public ServicesTransactions setEndDate(ServicesTransactions servicesTransaction, ServiceOptions serviceOption, Subscriber subscriber)
            throws PortalException, SystemException, AlepoRollBackException
    {
        if (serviceOption.isPerpetual())
        {
            logger.info("Service Option is perpetual so not setting end date " + serviceOption.getServiceOptionName());
            return servicesTransaction;
        }
        else
        {
            logger.info("Setting service end date for service option : " + serviceOption.getServiceOptionName());
            // as per fix in ARI-98 ATDD - Purchase service On Purchase of Add on
            // Service after Some days of user Addition Service &
            // Bank Validity Differ in behaviour from API And CRM Also User payment
            // balance not updated correctly.
            Date endDate = null;
            // adding expiry date chk in case add on service is purchased at the time of
            // user addition. SER-480
            endDate = BillingPolicyLocalServiceUtil.getEndDate(subscriber.getBillingPolicyIndex(), serviceOption, subscriber.getStartDate(),
                    ContextHelperUtil.getContextDate());
            logger.info("Service valid upto :" + endDate);
            servicesTransaction.setEndDate(endDate);
            // SER-4202 if skipexpiry tag is configured do not update user end date
            validateAndSetUserExpirationDate(subscriber, serviceOption, endDate, servicesTransaction);
            return servicesTransaction;
        }
    }


    /**
     * Validates and sets the expiration date for a user's service option within a
     * transaction. This method ensures that the service end date is valid and updates the
     * transaction with the new expiration date. It is a critical step in maintaining the
     * integrity of service durations within the system.
     *
     * @param subscriber The subscriber whose expiration date is being set.
     * @param serviceOption The service option that dictates the expiration date.
     * @param serviceEndDate The proposed end date for the service.
     * @param servicetxn The transaction to which the expiration date applies.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-specific exception occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    private void validateAndSetUserExpirationDate(Subscriber subscriber, ServiceOptions serviceOption, Date serviceEndDate,
            ServicesTransactions servicetxn) throws SystemException, PortalException, AlepoRollBackException
    {
        List<ServicesTransactions> listOfTxnsWithDriveAccntValidity = getTxnsByDriveAccountValidity(subscriber);
        if (serviceOption.isDriveAccountValidity() && listOfTxnsWithDriveAccntValidity.size() > 0)
        {
            logger.info("multiple txns with drive account validity found");
            listOfTxnsWithDriveAccntValidity.add(servicetxn);
            Comparator<ServicesTransactions> dateComparator = Comparator.comparing(ServicesTransactions::getEndDate);
            ServicesTransactions maxDateTxn = listOfTxnsWithDriveAccntValidity.stream().filter(Txn -> Txn.getEndDate() != null).max(dateComparator)
                    .get();
            isDeriveFlagChecked = true;
            setExpirationDateForUser(subscriber, serviceOption, maxDateTxn.getEndDate());
        }
        else if (listOfTxnsWithDriveAccntValidity.size() > 0)
        {
            logger.info("This service is not eligible to set account validity");
        }
        else
        {
            logger.info("Default behaviour");
            setExpirationDateForUser(subscriber, serviceOption, serviceEndDate);
        }
    }


    /**
     * Retrieves a list of service transactions based on the validity of the drive account
     * associated with a subscriber. This method is used to fetch transactions that are
     * within the valid date range of a subscriber's drive account, which is essential for
     * maintaining accurate service records.
     *
     * @param subscriber The subscriber whose transactions are to be retrieved.
     * @return A list of valid service transactions associated with the subscriber's drive
     *         account.
     * @throws PortalException If a portal-specific exception occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getTxnsByDriveAccountValidity(Subscriber subscriber) throws PortalException, SystemException
    {
        List<ServicesTransactions> activeTxns = getActiveServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(),
                subscriber.getProductIndex());
        return activeTxns.parallelStream().filter(txn -> {
            try
            {
                return txn.fetchServiceOption().isDriveAccountValidity();
            }
            catch (PortalException | SystemException e)
            {
                return false;
            }
        }).collect(Collectors.toList());
    }


    /**
     * Sets the end date for a given services transaction. This method directly updates a
     * services transaction with the provided end date, ensuring that the transaction
     * reflects the correct service duration.
     *
     * @param endDate The end date to be set for the transaction.
     * @param servicesTransaction The transaction to be updated.
     * @throws PortalException If a portal-specific exception occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    private void setEndDate(Date endDate, ServicesTransactions servicesTransaction) throws PortalException, SystemException, AlepoRollBackException
    {
        servicesTransaction.setEndDate(endDate);
        // if service get expire in batch billing
        String operationCode = DelegateHandlerThreadLocal.getThreadObect().getContext().getOperationCode();
        boolean extendValidity = operationCode.equalsIgnoreCase(PipelineOperationsConstants.EXTENDVALIDITY) ? true : false;
        int state = servicesTransaction.getState();
        if (state == 5 || (extendValidity && (state == 3 || state == 6)))
        {
            if (endDate.after(ContextHelperUtil.getContextDate()))
            {
                servicesTransaction.setBarringStatus(UNBARRED);
                servicesTransaction.setState(0);
                servicesTransaction.reSetTokens();
            }
        }
        if (extendValidity && servicesTransaction.fetchService().getServiceType() == 3)
        {
            updateEndateInPriorityTokens(servicesTransaction);
        }
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(servicesTransaction);
    }


    /**
     * Sets the end date for a transaction with a specified interval period. This method
     * is responsible for calculating and setting the end date of a service transaction,
     * taking into account the interval period and the type of transaction.
     *
     * @param servicesTransactions The transaction for which the end date is to be set.
     * @param intervalPeriod The period of time (in milliseconds) to be added to the
     *            current date to calculate the end date.
     * @param transactionType The type of transaction being processed.
     * @param durationOption The duration option that affects how the interval is applied.
     *
     * @AIGeneratedComment.
     */
    public void setEndDateWithInterval(ServicesTransactions servicesTransactions, long intervalPeriod, String transactionType, String durationOption)
            throws AlepoRollBackException, PortalException, SystemException
    {
        Date serviceEndDate = servicesTransactions.getEndDate();
        if (serviceEndDate != null)
        {
            String intervalDays = String.valueOf(intervalPeriod);
            Date endDate = DateUtil.calculateValidityDate(serviceEndDate, transactionType, durationOption, intervalDays);
            setEndDate(endDate, servicesTransactions);
        }
    }


    /**
     * Sets the expiration date for a user's service option. This method is used to update
     * the subscriber's record with the appropriate service end date, based on the service
     * option provided.
     *
     * @param subscriber The subscriber whose service expiration date is to be set.
     * @param serviceOption The service option that dictates the end date.
     * @param serviceEndDate The end date to be set for the service option.
     *
     * @AIGeneratedComment.
     */
    private void setExpirationDateForUser(Subscriber subscriber, ServiceOptions serviceOption, Date serviceEndDate)
            throws SystemException, PortalException, AlepoRollBackException
    {
        if (subscriber.getType() == SubscriberType.NON_CYCLIC)
        {
            logger.info("Setting subscriber end date");
            Date endDate = serviceEndDate;
            logger.debug("Old subscriber end date " + subscriber.getExpiryDate());
            if (subscriber.getExpiryDate() == null)
            {
                subscriber.setExpiryDate(endDate);
                logger.info("Subscriber end date " + endDate);
                SubscriberLocalServiceUtil.updateSubscriber(subscriber);
            }
            else
            {
                if (!endDate.equals(subscriber.getExpiryDate()) && endDate.after(subscriber.getExpiryDate()))
                {
                    subscriber.setExpiryDate(endDate);
                    // if subscriber state is inactive then only below block get executed
                    if (subscriber.getState() == SubscriberState.INACTIVE)
                    {
                        subscriber.setUserActive(true);
                        subscriber.setBarringStatus(UNBARRED);
                        subscriber.calculateAndSetSubscriberRatingTokens(serviceOption);
                        subscriber.calculateAndSetSubscriberTokens(serviceOption);
                    }
                    logger.info("Subscriber end date " + endDate);
                    SubscriberLocalServiceUtil.updateSubscriber(subscriber);
                }
                else
                {
                    if (isDeriveFlagChecked)
                    {
                        logger.info("Derive account validity service found setting end date");
                        subscriber.setExpiryDate(endDate);
                        SubscriberLocalServiceUtil.updateSubscriber(subscriber);
                    }
                    else
                    {
                        logger.info("Service is active , status & end date remain unchanged.");
                    }
                }
            }
        }
        else
        {
            logger.info("Not setting subscriber end date as it is a postpaid subscriber ");
        }
    }


    /**
     * Maps service parameters to the corresponding service options within a transaction.
     * This method is responsible for associating service parameters with service options
     * and ensuring that the transaction is updated to reflect these mappings. It is used
     * in both new and existing transactions and accounts for dependent requests.
     *
     * @param servicesTransaction The services transaction being updated.
     * @param inputDataParam A map of input data parameters to be mapped.
     * @param serviceOption The service option to which the parameters are mapped.
     * @param subscriber The subscriber associated with the transaction.
     * @param subscriberDetail Additional subscriber details.
     * @param isNewTransaction Flag indicating whether this is a new transaction.
     * @param isDependentRequest Flag indicating if this is a dependent request.
     * @param servicesTransactionIndex A StringJoiner for maintaining an index of services
     *            transactions.
     * @return true if the mapping is successful, false otherwise.
     * @throws SystemException If a system-level error occurs.
     * @throws NumberFormatException If a number format related error occurs.
     * @throws PortalException If a portal-specific exception occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    private boolean mapServiceParameter(ServicesTransactions servicesTransaction, Map<String, String> inputDataParam, ServiceOptions serviceOption,
            Subscriber subscriber, SubscriberDetail subscriberDetail, boolean isNewTransaction, boolean isDependentRequest,
            StringJoiner servicesTransactionIndex) throws SystemException, NumberFormatException, PortalException, AlepoRollBackException
    {
        boolean identifierChanged = false;
        Map<String, ServiceParameters> serviceParamMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOption);
        if (serviceParamMap != null)
        {
            boolean hasMultipleDependentTransactions = false;
            ServiceParameters selectedServiceParameterForMultipleTransactions = null;
            String selectedInputDataForMultipleTransactions = "";
            if (inputDataParam == null)
            {
                inputDataParam = java.util.Collections.emptyMap();
            }
            for (Map.Entry<String, ServiceParameters> entry : serviceParamMap.entrySet())
            {
                String inputData = "";
                if (inputDataParam.containsKey(entry.getKey()))
                {
                    inputData = inputDataParam.get(entry.getKey());
                }
                ServiceParameters serviceParameter = entry.getValue();
                hasMultipleDependentTransactions = processServiceParameter(servicesTransaction, inputDataParam, subscriber, subscriberDetail,
                        isNewTransaction, inputData, serviceParameter, isDependentRequest, servicesTransactionIndex);
                if (hasMultipleDependentTransactions)
                {
                    selectedServiceParameterForMultipleTransactions = serviceParameter;
                    selectedInputDataForMultipleTransactions = inputData;
                    if (isNewTransaction && !selectedInputDataForMultipleTransactions.isEmpty()
                            && null != selectedServiceParameterForMultipleTransactions)
                    {
                        createMultipleServiceTransaction(selectedInputDataForMultipleTransactions, servicesTransaction, servicesTransactionIndex,
                                selectedServiceParameterForMultipleTransactions);
                    }
                }
            }
        }
        return identifierChanged;
    }


    /**
     * Processes paired service parameters for a given transaction and updates the
     * transaction accordingly. This method is crucial for handling service options that
     * are paired with specific parameters, ensuring that the transaction reflects the
     * correct service state.
     *
     * @param servicesTransaction The services transaction to be updated.
     * @param inputDataParam A map containing the input data parameters.
     * @param serviceOption The service option related to the parameter.
     * @param subscriber The subscriber associated with the service transaction.
     * @param subscriberDetail Additional details about the subscriber.
     * @param isNewTransaction Indicates if the transaction is new or existing.
     * @return true if the paired service parameter was processed successfully, false
     *         otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean processPairedServiceParameter(ServicesTransactions servicesTransaction, Map<String, String> inputDataParam,
            ServiceOptions serviceOption, Subscriber subscriber, SubscriberDetail subscriberDetail, boolean isNewTransaction)
            throws SystemException, NumberFormatException, PortalException, AlepoRollBackException
    {
        boolean identifierChanged = false;
        Map<String, ServiceParameters> serviceParamMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOption);
        if (serviceParamMap != null)
        {
            if (inputDataParam == null)
            {
                inputDataParam = java.util.Collections.emptyMap();
            }
            for (Map.Entry<String, ServiceParameters> entry : serviceParamMap.entrySet())
            {
                if (inputDataParam.containsKey(entry.getKey()))
                {
                    ServiceParameters serviceParameter = entry.getValue();
                    if (serviceParameter.isServiceIdentifier())
                    {
                        return true;
                    }
                    String inputData = "";
                    inputData = inputDataParam.get(entry.getKey());
                    processServiceParameter(servicesTransaction, inputDataParam, subscriber, subscriberDetail, isNewTransaction, inputData,
                            serviceParameter, false, null);
                }
            }
        }
        return identifierChanged;
    }


    /**
     * Processes service parameters for a given transaction, updating or creating new
     * parameters as needed. This method handles the logic of processing service
     * parameters based on the input data, subscriber details, and the nature of the
     * transaction (new or existing). It also manages dependent requests and maintains a
     * transaction index.
     *
     * @param servicesTransaction The current services transaction being processed.
     * @param inputDataParam A map of input data parameters for the service.
     * @param subscriber The subscriber associated with the service transaction.
     * @param subscriberDetail Additional subscriber details.
     * @param isNewTransaction Flag indicating whether this is a new transaction.
     * @param inputData The input data for service processing.
     * @param serviceParameter The service parameter to be processed.
     * @param isDependentRequest Flag indicating whether this is a dependent request.
     * @param servicesTransactionIndex A StringJoiner to keep track of service transaction
     *            indices.
     * @return true if the service parameter was processed successfully, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean processServiceParameter(ServicesTransactions servicesTransaction, Map<String, String> inputDataParam, Subscriber subscriber,
            SubscriberDetail subscriberDetail, boolean isNewTransaction, String inputData, ServiceParameters serviceParameter,
            boolean isDependentRequest, StringJoiner servicesTransactionIndex)
            throws NoSuchInventoryTypeException, SystemException, PortalException, AlepoRollBackException
    {
        boolean shouldCreateMultipleDependentTransactions = false;
        String defaultValue = serviceParameter.getDefaultValue();
        if (StringUtils.isEmpty(inputData) && defaultValue != null && defaultValue.startsWith("<INV"))
        {
            logger.info("processing boundel Inventory" + inputData);
            String boundelInventory = InventoryRepositoryLocalServiceUtil.procesBoundelInventory(defaultValue, subscriber.getSubscriberIndex());
            // Skip if boundelInventory is null or blank
            if (StringUtils.isBlank(boundelInventory))
            {
                logger.debug("Skipping parameter as boundelInventory is null or blank for defaultValue: " + defaultValue);
                return shouldCreateMultipleDependentTransactions;
            }
            inputData = boundelInventory;
            // Handle dependent inventory allocation for bundled items when the main
            // inventory is not yet allocated
            if (StringUtils.isEmpty(inputData))
            {
                String[] bundledInventory = defaultValue.replace("<", "").replace(">", "").split(":");
                if (bundledInventory.length > 2 && inputDataParam.containsKey(bundledInventory[1]))
                {
                    InventoryRepository inventoryRepository = InventoryRepositoryLocalServiceUtil
                            .getInventoryRepository(inputDataParam.get(bundledInventory[1]));
                    inputData = (String) UIHelper.getValue(inventoryRepository, bundledInventory[2]);
                }
            }
        }
        if (StringUtils.isEmpty(inputData) && StringUtils.isNotEmpty(defaultValue) && !defaultValue.startsWith("<INV"))
        {
            inputData = serviceParameter.getDefaultValue();
            logger.info("setting default value ::" + inputData);
        }
        String extranalProcessing = serviceParameter.getExternalProcessor();
        if (StringUtils.isNotBlank(extranalProcessing) && "CUGLIst".equalsIgnoreCase(extranalProcessing))
        {
            processTokenParameter(servicesTransaction, serviceParameter, extranalProcessing, inputData);
        }
        // SER-3902:It is observer if inventory parameters are not passed, CRM is
        // releasing them.
        if (!StringUtils.isEmpty(inputData) || isNewTransaction)
        {
            if ("inventorylist".equalsIgnoreCase(serviceParameter.getExternalProcessor()) && serviceParameter.getInventoryTypeIndex() != 0)
            {
                processInventory(serviceParameter, servicesTransaction, subscriber, subscriberDetail, inputData);
            }
            String storeValueIn = serviceParameter.getStoreValueIn();
            if (!StringUtils.isEmpty(storeValueIn) && !StringUtils.isEmpty(inputData)
                    && "PackageList".equalsIgnoreCase(serviceParameter.getExternalProcessor()))
            {
                shouldCreateMultipleDependentTransactions = true;
                inputData = Arrays.asList(inputData.split(",")).get(0);
            }
            else if (!StringUtils.isEmpty(storeValueIn) && !StringUtils.isEmpty(inputData))
            {
                setParameterValueInColumn(inputData, storeValueIn, servicesTransaction);
            }
            if (serviceParameter.isServiceIdentifier())
            {
                inputData = StringUtils.isEmpty(inputData)
                        ? getInputDataForSubscriptionIdentifier(storeValueIn, servicesTransaction, subscriber, subscriberDetail)
                        : inputData;
                // creating/updating subscription Identifier for this services Transaction
                logger.info("Is request to modify dependent services" + isDependentRequest);
                SubscriptionIdentifierLocalServiceUtil.manageSubscriptionIdentifierEntity(serviceParameter, inputData, servicesTransaction,
                        isDependentRequest);
            }
            else
            {
                // linking subscription Identifier for this services Transaction
                SubscriptionIdentifierLocalServiceUtil.manageSubscriptionIdentifierForAddon(serviceParameter, inputData, servicesTransaction);
            }
        }
        return shouldCreateMultipleDependentTransactions;
    }


    /**
     * Retrieves input data for a subscription identifier based on the provided
     * transaction and subscriber details. This method is used to fetch and process the
     * input data required for identifying a subscription in the system. It may involve
     * retrieving data from various service-related transactions and subscriber-specific
     * details.
     *
     * @param storeValueIn The key under which the input data should be stored.
     * @param servicesTransaction The transaction from which to retrieve the input data.
     * @param subscriber The subscriber associated with the transaction.
     * @param subscriberDetail Additional details of the subscriber.
     * @return A string representing the input data for the subscription identifier.
     * @throws PortalException If a portal-specific exception occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    private String getInputDataForSubscriptionIdentifier(String storeValueIn, ServicesTransactions servicesTransaction, Subscriber subscriber,
            SubscriberDetail subscriberDetail) throws PortalException, SystemException
    {
        String[] values = storeValueIn.split("\\.");
        String tableName = values[0];
        String columnName = values[1];
        logger.info("tableName:" + tableName + ",columnName:" + columnName);
        try
        {
            if (tableName.equalsIgnoreCase("SUBSCRIBER"))
            {
                Method pkMethod = subscriberImplGetMethodMap.get(columnName);
                Object value = pkMethod.invoke(subscriber);
                return String.valueOf(value);
            }
            else if (tableName.equalsIgnoreCase("SUBSCRIBERDETAIL"))
            {
                Method pkMethod = subscriberDetailsImplGetMethodMap.get(columnName);
                Object value = pkMethod.invoke(subscriberDetail);
                return String.valueOf(value);
            }
        }
        catch (Exception e)
        {
            logger.debug(e.getMessage());
        }
        return StringPool.BLANK;
    }


    /**
     * Creates multiple service transactions based on the input data, existing service
     * transaction, and service parameters. This method is used when a single operation
     * may result in the creation of multiple related service transactions, such as batch
     * processing or grouped services.
     *
     * @param inputData The input data used to create the service transactions.
     * @param serviceTransaction The existing service transaction that the new
     *            transactions will be related to.
     * @param servicesTransactionIndex A StringJoiner to accumulate the indices of the
     *            newly created service transactions.
     * @param serviceParameter The parameters that define how the service transactions
     *            should be created.
     * @return A string representing the indices of the created service transactions.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-related error occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    private String createMultipleServiceTransaction(String inputData, ServicesTransactions serviceTransaction, StringJoiner servicesTransactionIndex,
            ServiceParameters serviceParameter) throws SystemException, PortalException, AlepoRollBackException
    {
        String tokens = TagsAndTokensLocalServiceUtil.getTag(serviceParameter.getServiceIndex(), Services.class);
        if (tokens != null && tokens.toLowerCase().contains("alacarte"))
        {
            List<String> configuredChannels = Arrays.asList(inputData.split(","));
            if (configuredChannels.size() > 1)
            {
                if (servicesTransactionIndex == null)
                    servicesTransactionIndex = new StringJoiner(",");
                String firstChannel = configuredChannels.get(0);
                for (int i = 1; i < configuredChannels.size(); i++)
                {
                    ServicesTransactions servicesTransactionsClone = serviceTransaction.deepClone();
                    servicesTransactionsClone.setServiceTransactionIndex(CounterLocalServiceUtil.increment(ServicesTransactions.class.getName(), 1));
                    servicesTransactionsClone.setItem(configuredChannels.get(i));
                    if (serviceParameter.isServiceIdentifier())
                    {
                        // subscriptionIdentifier is being created/updated for all items
                        SubscriptionIdentifierLocalServiceUtil.manageSubscriptionIdentifierEntity(serviceParameter, configuredChannels.get(i),
                                servicesTransactionsClone, true);
                    }
                    servicesTransactionsClone = ServicesTransactionsLocalServiceUtil.addServicesTransactions(servicesTransactionsClone);
                    servicesTransactionIndex.add(String.valueOf(servicesTransactionsClone.getServiceTransactionIndex()));
                }
                inputData = firstChannel;
            }
        }
        serviceTransaction.setItem(inputData);
        return inputData;
    }


    /**
     * Processes a token parameter within a service transaction, potentially involving
     * external processing steps. This method is responsible for handling token-related
     * parameters that may require additional processing logic, such as external system
     * interactions.
     *
     * @param servicesTransaction The service transaction to which the token parameter
     *            belongs.
     * @param serviceParameter The specific service parameter that requires processing.
     * @param extranalProcessing A flag or identifier for any external processing that may
     *            be required.
     * @param inputData The input data associated with the token parameter.
     * @throws PortalException If a portal-related error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    private void processTokenParameter(ServicesTransactions servicesTransaction, ServiceParameters serviceParameter, String extranalProcessing,
            String inputData) throws PortalException, SystemException, AlepoRollBackException
    {
        String parameterTokenId = serviceParameter.getDefaultValue();
        if (StringUtils.isNotEmpty(inputData))
        {
            parameterTokenId = inputData;
        }
        if (StringUtils.isNotEmpty(parameterTokenId))
        {
            String serviceTokens = servicesTransaction.fetchServiceOption()
                    .calculateServiceTokensForCUGService(servicesTransaction.getServiceTokens(), parameterTokenId);
            logger.info("service token for cug " + serviceTokens);
            servicesTransaction.setServiceTokens(serviceTokens);
            String ratingtoken = servicesTransaction.fetchServiceOption().calculateRatingTokensForCUGService(servicesTransaction.getRatingTokens(),
                    parameterTokenId);
            logger.info("rating tokenfor cug " + ratingtoken);
            servicesTransaction.setRatingTokens(ratingtoken);
        }
    }


    /**
     * Processes inventory based on service parameters, service transaction details,
     * subscriber information, and input data. This method handles the logic for updating
     * or allocating inventory as part of a service transaction, ensuring consistency and
     * correctness of inventory records.
     *
     * @param parameter The service parameters that dictate how inventory should be
     *            processed.
     * @param servicesTransaction The current service transaction that requires inventory
     *            processing.
     * @param subscriber The subscriber associated with the inventory.
     * @param subscriberDetail Detailed information about the subscriber.
     * @param inputData Additional data required for processing the inventory.
     *
     * @AIGeneratedComment.
     */
    private void processInventory(ServiceParameters parameter, ServicesTransactions servicesTransaction, Subscriber subscriber,
            SubscriberDetail subscriberDetail, String inputData)
            throws NumberFormatException, SystemException, PortalException, AlepoRollBackException
    {
        if (inputData == null)
        {
            if (GetterUtil.getString(parameter.getValidation()).equalsIgnoreCase("required"))
            {
                throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, parameter.getParameterName());
            }
            logger.info("Skipping inventory allocation as inputData is null");
            return;
        }
        try
        {
            logger.info("Allocating Inventory : " + inputData + " , to subscriber : " + subscriber.getSubscriberId());
            logger.info("CanceledInventoriesThreadLocal operation Name:" + CanceledInventoriesThreadLocal.getOperationName());
            DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
            if (((ctx != null && ctx.getOperationCode().equalsIgnoreCase(CanceledInventoriesThreadLocal.getOperationName())) || ctx == null)
                    && (CanceledInventoriesThreadLocal.getOperationName().equalsIgnoreCase("switchProductEOP")
                            || CanceledInventoriesThreadLocal.getOperationName().equalsIgnoreCase("SwitchProduct")))
            {
                InventoryRepositoryLocalServiceUtil.allocateInventory(subscriber.getSubscriberIndex(), inputData, true);
                return;
            }
            verifyInventoryOwnedByAffiliate(subscriberDetail, inputData);
            int inventoryTypeIndex = parameter.getInventoryTypeIndex();
            logger.debug("Inventory Type Index : " + inventoryTypeIndex);
            InventoryRepository alreadyAllocateinventoryRepository = getExistingInventory(String.valueOf(inventoryTypeIndex), servicesTransaction);
            if (alreadyAllocateinventoryRepository != null)
            {
                String userInventoryItemName = alreadyAllocateinventoryRepository.getInventoryItem();
                InventoryRepositoryLocalServiceUtil.releaseInventory(userInventoryItemName);
            }
            if (!StringUtils.isEmpty(inputData))
            {
                if (subscriberDetail.isAffiliateSubscriber())
                {
                    logger.info("Allocatiing inventory for affiliate's (" + subscriberDetail.getAffiliateName() + ") subscriber "
                            + subscriber.getSubscriberId());
                    InventoryRepositoryLocalServiceUtil.allocateInventory(subscriber.getSubscriberIndex(), inputData,
                            subscriberDetail.getAffiliateIndex());
                }
                else
                {
                    InventoryRepositoryLocalServiceUtil.allocateInventory(subscriber.getSubscriberIndex(), inputData);
                }
            }
            else
            {
                if (GetterUtil.getString(parameter.getValidation()).equalsIgnoreCase("required"))
                {
                    throw new AlepoRollBackException(BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, parameter.getParameterName());
                }
            }
            logger.info("Allocated Inventory : " + inputData);
        }
        catch (NoSuchInventoryRepositoryException nex)
        {
            throw new AlepoRollBackException(InventoryErrorKeys.KEY_INVENTORY_NOT_AVAILABLE, inputData);
        }
        catch (SystemException nex)
        {
            throw new AlepoRollBackException(InventoryErrorKeys.KEY_INVENTORY_NOT_AVAILABLE, inputData);
        }
    }


    /**
     * Verifies whether the inventory item is owned by the affiliate associated with the
     * subscriber detail. This method is used to ensure that the inventory being processed
     * is valid and owned by the correct entity before proceeding with further operations.
     *
     * @param subscriberDetail Detailed information about the subscriber which includes
     *            affiliate data.
     * @param inventoryItem The inventory item to be verified.
     *
     * @AIGeneratedComment.
     */
    private void verifyInventoryOwnedByAffiliate(SubscriberDetail subscriberDetail, String inventoryItem)
            throws NoSuchInventoryRepositoryException, SystemException, AlepoRollBackException
    {
        DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
        // SER-12524 added check to skip in case of inventoryItem is blank
        if (ctx != null && PipelineOperationsConstants.ADDSUBSCRIBER.equalsIgnoreCase(ctx.getOperationCode())
                && StringUtils.isNotBlank(inventoryItem))
        {
            if (subscriberDetail.getAffiliateIndex() == 0)
            {
                return;
            }
            final InventoryRepository inventoryRepository = InventoryRepositoryLocalServiceUtil.findByInventoryItem(inventoryItem);
            if (inventoryRepository == null || !subscriberDetail.getAffiliateName().equals(inventoryRepository.getLocation()))
            {
                logger.debug("The entered inventory " + inventoryItem + " does not owned by affiliate " + subscriberDetail.getAffiliateName()
                        + " Cannot Proceed with adding subscriber");
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_INVENTORY_NOT_OWNED_BY_AFFILIATE);
            }
            logger.debug("The entered inventory " + inventoryItem + " belongs to " + subscriberDetail.getAffiliateName());
        }
    }


    /**
     * Sets a parameter value in a specified column for a given service transaction. This
     * method is used to update a specific column in a database table with the value
     * provided in the input data for the associated service transaction.
     *
     * @param inputData The data to be set as a parameter value.
     * @param storeValueIn The name of the column where the input data will be set.
     * @param servicesTransaction The service transaction associated with this parameter
     *            value.
     *
     * @AIGeneratedComment.
     */
    public void setParameterValueInColumn(String inputData, String storeValueIn, ServicesTransactions servicesTransaction)
            throws AlepoRollBackException
    {
        String[] values = storeValueIn.split("\\.");
        String tableName = values[0];
        String columnName = values[1];
        Set<String> columnNames = new HashSet<>(Arrays.asList("TAXEXEMPTIONCODE", "TAXSITUSRULE", "REGULATORYCODE"));
        if (columnName != null && (columnName.toUpperCase().startsWith("INPUTDATA") || columnNames.contains(columnName.toUpperCase())))
        {
            logger.info("service parameter value :" + inputData + " mapped with : " + storeValueIn);
            storeParameterValue(inputData, columnName, tableName, servicesTransaction);
        }
    }


    /**
     * Stores the input data as a parameter value in the specified column and table,
     * associated with a service transaction. This method is typically used to persist
     * transaction-specific parameters to the database for record-keeping and further
     * processing.
     *
     * @param inputData The data to be stored as a parameter value.
     * @param columnName The name of the column where the input data will be stored.
     * @param tableName The name of the table where the column resides.
     * @param servicesTransaction The service transaction associated with this parameter
     *            value.
     *
     * @AIGeneratedComment.
     */
    public void storeParameterValue(String inputData, String columnName, String tableName, ServicesTransactions servicesTransaction)
            throws AlepoRollBackException
    {
        try
        {
            logger.trace("Column : " + columnName);
            Object returnValue = MetaDataUtils.convertToColumnType(inputData, columnName, tableName);
            logger.trace("returnValue from " + tableName + "  : " + returnValue);
            Object object = servicesTransaction;
            Method pkMethod = servicesTransactionsImplMethodMap.get(columnName);
            pkMethod.invoke(object, returnValue);
        }
        catch (Exception e)
        {
            logger.error(e);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_FAIL_TO_STORE_VALUE);
        }
    }


    /**
     * Retrieves the existing inventory repository based on the inventory type and
     * associated service transactions. This method is used to fetch the inventory records
     * that match the given criteria for further processing or validation.
     *
     * @param inventoryTypeIndex The index representing the type of inventory to retrieve.
     * @param subscriberTransactions The service transactions associated with the
     *            subscriber.
     * @return The InventoryRepository instance containing the matched inventory records.
     *
     * @AIGeneratedComment.
     */
    public InventoryRepository getExistingInventory(String inventoryTypeIndex, ServicesTransactions subscriberTransactions)
            throws NumberFormatException, SystemException
    {
        logger.debug("Checking if the inventory index : " + inventoryTypeIndex + " is already associated with service transaction index :"
                + subscriberTransactions.getServiceTransactionIndex());
        List<InventoryRepository> inventoryRepositories = InventoryRepositoryLocalServiceUtil
                .getSubscriberInventoryByType(subscriberTransactions.getUserIndex(), Integer.parseInt(inventoryTypeIndex));
        if (inventoryRepositories.size() != 0)
        {
            for (InventoryRepository inventoryRepository : inventoryRepositories)
            {
                int getServiceIndex = getServiceIndexForSelectInv(inventoryRepository.getInventoryItem(), subscriberTransactions);
                if (getServiceIndex == subscriberTransactions.getServiceIndex())
                {
                    return inventoryRepository;
                }
            }
        }
        logger.debug("Inventory with inventoryTypeIndex : " + inventoryTypeIndex + " is not associated with subscriber.");
        return null;
    }


    /**
     * Updates a service transaction with the provided input parameters and subscriber
     * details. This method is used to modify the existing records of a service
     * transaction to reflect changes in subscriber details or other transaction-related
     * parameters.
     *
     * @param serviceTransactionIndex The index of the service transaction to update.
     * @param inputDataParam A map containing input parameters for the update.
     * @param subscriber The subscriber associated with the transaction.
     * @param subscriberDetail Detailed information about the subscriber.
     * @throws PortalException If a portal-related error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public void updateServiceTransaction(long serviceTransactionIndex, Map<String, String> inputDataParam, Subscriber subscriber,
            SubscriberDetail subscriberDetail) throws PortalException, SystemException, AlepoRollBackException
    {
        updateServiceTransaction(serviceTransactionIndex, inputDataParam, subscriber, subscriberDetail, true);
    }


    /**
     * Updates a service transaction with additional input parameters and subscriber
     * details, taking into account if the request is a dependent one. This method is
     * responsible for updating the records of a service transaction that might be
     * affected by other transactions or dependencies.
     *
     * @param serviceTransactionIndex The index of the service transaction to update.
     * @param inputDataParam A map containing input parameters for the update.
     * @param subscriber The subscriber associated with the transaction.
     * @param subscriberDetail Detailed information about the subscriber.
     * @param isDependentRequest A flag indicating if the request is dependent on other
     *            transactions.
     * @throws PortalException If a portal-related error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public void updateServiceTransaction(long serviceTransactionIndex, Map<String, String> inputDataParam, Subscriber subscriber,
            SubscriberDetail subscriberDetail, boolean isDependentRequest) throws PortalException, SystemException, AlepoRollBackException
    {
        ServicesTransactions serviceTransaction = getServicesTransactions(serviceTransactionIndex);
        ServiceOptions serviceOptions = serviceTransaction.fetchServiceOption();
        if (!serviceOptions.getUpdateAllowed())
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_SERVICE_UPDATE_NOT_ALLOWED);
        }
        serviceTransaction = ServicesTransactionsUpdateHistoryLocalServiceUtil.createServicesTransactionsUpdateHistory(serviceTransaction);
        serviceTransaction.reSetTokens();
        ServicesTransactions clonedTransaction = serviceTransaction.deepClone();
        logger.debug("Old SubscribptionIdentifierIndex" + clonedTransaction.getSubscriptionIdentifierIndex() + " , New SubscribptionIdentifierIndex"
                + serviceTransaction.getSubscriptionIdentifierIndex());
        mapServiceParameter(serviceTransaction, inputDataParam, serviceTransaction.fetchServiceOption(), subscriber, subscriberDetail, false,
                isDependentRequest, null);
        updateBankSubscriptionIdentifier(clonedTransaction, serviceTransaction);
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
    }


    /**
     * Processes the shared inventory for a given subscriber based on the transaction
     * index and input parameters. This method is used to handle inventory that is shared
     * across multiple subscribers or services. It updates the inventory records and
     * subscriber details accordingly.
     *
     * @param serviceTransactionIndex The index of the service transaction.
     * @param inputDataParam A map containing input parameters required for processing.
     * @param subscriber The subscriber associated with the transaction.
     * @param subscriberDetail Detailed information about the subscriber.
     * @throws PortalException If a portal-related error occurs.
     * @throws SystemException If a system-level error occurs.
     * @throws AlepoRollBackException If an error occurs that requires transaction
     *             rollback.
     *
     * @AIGeneratedComment.
     */
    public void processSharedInventory(long serviceTransactionIndex, Map<String, String> inputDataParam, Subscriber subscriber,
            SubscriberDetail subscriberDetail) throws PortalException, SystemException, AlepoRollBackException
    {
        ServicesTransactions serviceTransaction = getServicesTransactions(serviceTransactionIndex);
        serviceTransaction = ServicesTransactionsUpdateHistoryLocalServiceUtil.createServicesTransactionsUpdateHistory(serviceTransaction);
        serviceTransaction.reSetTokens();
        ServicesTransactions clonedTransaction = serviceTransaction.deepClone();
        logger.debug("Old SubscribptionIdentifierIndex" + clonedTransaction.getSubscriptionIdentifierIndex() + " , New SubscribptionIdentifierIndex"
                + serviceTransaction.getSubscriptionIdentifierIndex());
        if (processPairedServiceParameter(serviceTransaction, inputDataParam, serviceTransaction.fetchServiceOption(), subscriber, subscriberDetail,
                false))
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_ONLY_SHARED_INVENTORY_MODIFICATION_ALLOWED);
        }
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
    }


    /**
     * Updates the bank subscription identifier of a cloned transaction to match the
     * original transaction. This method is a utility used during the cloning process of
     * service transactions to ensure consistency in identifiers.
     *
     * @param clonedTransaction the cloned ServicesTransactions object
     * @param transaction the original ServicesTransactions object whose identifier is to
     *            be copied
     *
     * @AIGeneratedComment.
     */
    private void updateBankSubscriptionIdentifier(ServicesTransactions clonedTransaction, ServicesTransactions transaction)
            throws PortalException, SystemException
    {
        List<BankInstances> bankInstanceList = BankInstancesLocalServiceUtil.getSubscriberBankWithServiceTransactionIndex(
                clonedTransaction.getUserIndex(), clonedTransaction.getServiceTransactionIndex(), clonedTransaction.getSubscriptionIdentifierIndex());
        for (BankInstances instance : bankInstanceList)
        {
            instance.setSubscriptionIdentifierIndex(transaction.getSubscriptionIdentifierIndex());
            BankInstancesLocalServiceUtil.updateBankInstances(instance);
        }
    }


    /**
     * Reverts changes made by a service transaction. This method is used to undo a
     * transaction, typically in the event of a failure or cancellation.
     *
     * @param servicesTransactions the ServicesTransactions object to be rolled back
     * @return the rolled-back ServicesTransactions object
     * @throws SystemException if a system-level error occurs during the rollback
     *
     * @AIGeneratedComment.
     */
    public ServicesTransactions rollBackServicesTransactions(ServicesTransactions servicesTransactions) throws SystemException
    {
        return super.updateServicesTransactions(servicesTransactions);
    }


    /**
     * Retrieves all service transactions associated with a subscriber and product. This
     * method includes all states of transactions, whether active, pending, expired, or
     * otherwise.
     *
     * @param subscriberIndex the index identifying the subscriber
     * @param productIndex the index identifying the product
     * @return a comprehensive list of ServicesTransactions for the subscriber and product
     * @throws PortalException if a portal-specific error occurs
     * @throws SystemException if a system-level error occurs
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<ServicesTransactions> getServicesOfSubscriber(Long subscriberIndex, long productIndex) throws PortalException, SystemException
    {
        DynamicQuery queryForRefreshTransaction = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("planIndex").eq(productIndex));
        List activeServiceTxnList = dynamicQuery(queryForRefreshTransaction);
        return (List<ServicesTransactions>) activeServiceTxnList;
    }


    /**
     * Fetches a list of active service transactions for a given subscriber and product.
     * This method is used to retrieve all transactions that are currently in effect and
     * have not expired or been terminated.
     *
     * @param subscriberIndex the index identifying the subscriber
     * @param productIndex the index identifying the product
     * @return a list of ServicesTransactions that are currently active
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<ServicesTransactions> getActiveServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        Date currentDate = AjaxHelper.convertDateIntoAlepoDateFormat(new Date());
        DynamicQuery queryForRefreshTransaction = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("planIndex").eq(productIndex))
                .add(PropertyFactoryUtil.forName("state").eq(ServiceState.ACTIVE.getIntValue())).add(RestrictionsFactoryUtil
                        .or(PropertyFactoryUtil.forName("endDate").ge(currentDate), PropertyFactoryUtil.forName("endDate").isNull()));
        List activeServiceTxnList = ServicesTransactionsLocalServiceUtil.dynamicQuery(queryForRefreshTransaction);
        return (List<ServicesTransactions>) activeServiceTxnList;
    }


    /**
     * Determines if it is appropriate to drive the account validity for operations like
     * canceling, blocking, or freezing service transactions of a subscriber. This method
     * checks certain conditions based on the provided identifiers to make such a
     * decision.
     *
     * @param subscriberIndex the index identifying the subscriber
     * @param identifierKey the key used to identify the specific condition or rule
     * @param identifierValue the value associated with the identifierKey
     * @return true if the account validity should be driven, false otherwise
     * @throws PortalException if a portal-specific error occurs
     * @throws SystemException if a system-level error occurs
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public boolean isDriveAccountValidityForCancelBlockedFreezeServiceTransactionsOfSubscriber(Long subscriberIndex, String identifierKey,
            String identifierValue) throws PortalException, SystemException
    {
        Date currentDate = AjaxHelper.convertDateIntoAlepoDateFormat(new Date());
        Set<Integer> stateCollection = Sets.newHashSet(ServiceState.CANCELLED.getIntValue(), ServiceState.FREEZE.getIntValue(),
                ServiceState.BLOCKED.getIntValue());
        SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                .getSubscriptionIdentifierByIdentifierKeyAndValue(identifierKey, identifierValue);
        DynamicQuery queryForRefreshTransaction = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex))
                .add(PropertyFactoryUtil.forName("subscriptionIdentifierIndex").eq(subscriptionIdentifier.getSubscriptionIdentifierIndex()))
                .add(PropertyFactoryUtil.forName("state").in(stateCollection)).add(RestrictionsFactoryUtil
                        .or(PropertyFactoryUtil.forName("endDate").ge(currentDate), PropertyFactoryUtil.forName("endDate").isNull()));
        List<ServicesTransactions> serviceTransctionList = (List) ServicesTransactionsLocalServiceUtil.dynamicQuery(queryForRefreshTransaction);
        logger.debug("Service Transaction List : " + serviceTransctionList.isEmpty());
        serviceTransctionList = serviceTransctionList.parallelStream().filter(txn -> {
            try
            {
                return txn.fetchServiceOption().isDriveAccountValidity();
            }
            catch (PortalException | SystemException e)
            {
                return false;
            }
        }).collect(Collectors.toList());
        if (serviceTransctionList.isEmpty())
        {
            return false;
        }
        else
        {
            return true;
        }
    }


    /**
     * Obtains a list of active service transactions for a subscriber and product that do
     * not have a fixed validity period. This method is used for services that are ongoing
     * without a predetermined end date.
     *
     * @param subscriberIndex the index identifying the subscriber
     * @param productIndex the index identifying the product
     * @return a list of active ServicesTransactions without a fixed validity
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<ServicesTransactions> getActiveServiceTxnsOfSubscriberNotFixedValidity(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        Date currentDate = AjaxHelper.convertDateIntoAlepoDateFormat(new Date());
        DynamicQuery queryForRefreshTransaction = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("planIndex").eq(productIndex))
                .add(PropertyFactoryUtil.forName("state").eq(ServiceState.ACTIVE.getIntValue()))
                .add(PropertyFactoryUtil.forName("renewalOptions").ne(Integer.parseInt("4"))).add(RestrictionsFactoryUtil
                        .or(PropertyFactoryUtil.forName("endDate").ge(currentDate), PropertyFactoryUtil.forName("endDate").isNull()));
        List activeServiceTxnList = ServicesTransactionsLocalServiceUtil.dynamicQuery(queryForRefreshTransaction);
        return (List<ServicesTransactions>) activeServiceTxnList;
    }


    /**
     * Retrieves a list of blocked service transactions for a subscriber and product. This
     * method is used to list transactions that have been blocked due to various reasons
     * such as non-payment or fraud.
     *
     * @param subscriberIndex the index identifying the subscriber
     * @param productIndex the index identifying the product
     * @return a list of ServicesTransactions that are currently blocked
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<ServicesTransactions> getBlockServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        DynamicQuery queryForRefreshTransaction = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("planIndex").eq(productIndex))
                .add(PropertyFactoryUtil.forName("state").eq(ServiceState.BLOCKED.getIntValue()));
        List activeServiceTxnList = ServicesTransactionsLocalServiceUtil.dynamicQuery(queryForRefreshTransaction);
        return (List<ServicesTransactions>) activeServiceTxnList;
    }


    /**
     * Fetches a list of pending service transactions for a subscriber and product. This
     * method is used to retrieve transactions that have been initiated but not yet
     * completed or confirmed.
     *
     * @param subscriberIndex the index identifying the subscriber
     * @param productIndex the index identifying the product
     * @return a list of ServicesTransactions that are in a pending state
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<ServicesTransactions> getPendingServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        Date currentDate = AjaxHelper.convertDateIntoAlepoDateFormat(new Date());
        DynamicQuery queryForRefreshTransaction = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("planIndex").eq(productIndex))
                .add(PropertyFactoryUtil.forName("state").eq(ServiceState.PENDING.getIntValue())).add(RestrictionsFactoryUtil
                        .or(PropertyFactoryUtil.forName("endDate").ge(currentDate), PropertyFactoryUtil.forName("endDate").isNull()));
        List activeServiceTxnList = ServicesTransactionsLocalServiceUtil.dynamicQuery(queryForRefreshTransaction);
        return (List<ServicesTransactions>) activeServiceTxnList;
    }


    /**
     * Obtains service transactions associated with a particular subscriber and product
     * that are linked to a specific token. This method is typically used to identify
     * transactions that are part of a session or temporary operation.
     *
     * @param subscriberIndex the index identifying the subscriber
     * @param productIndex the index identifying the product
     * @return a list of ServicesTransactions associated with the specified token
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<ServicesTransactions> getSubscriberServiceTransactionsForToken(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        Date currentDate = AjaxHelper.convertDateIntoAlepoDateFormat(new Date());
        Set<Integer> stateCollection = Sets.newHashSet(ServiceState.ACTIVE.getIntValue(), ServiceState.PENDING.getIntValue(),
                ServiceState.SUSPENDED.getIntValue());
        DynamicQuery queryForRefreshTransaction = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("planIndex").eq(productIndex))
                .add(RestrictionsFactoryUtil.in("state", stateCollection)).add(RestrictionsFactoryUtil
                        .or(PropertyFactoryUtil.forName("endDate").ge(currentDate), PropertyFactoryUtil.forName("endDate").isNull()));
        List activeOrPendingServiceTxnList = ServicesTransactionsLocalServiceUtil.dynamicQuery(queryForRefreshTransaction);
        return (List<ServicesTransactions>) activeOrPendingServiceTxnList;
    }


    /**
     * Retrieves a list of expired service transactions for a given subscriber and
     * product. This method is used to fetch all transactions that have passed their
     * validity date and are no longer active.
     *
     * @param subscriberIndex the index identifying the subscriber
     * @param productIndex the index identifying the product
     * @return a list of ServicesTransactions that have expired
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getExpiredServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        List<ServicesTransactions> servicesTransactionList = this.servicesTransactionsPersistence.findByExpierServicesTransactions(subscriberIndex,
                productIndex, new Date(), CompanyThreadLocal.getCompanyId());
        return servicesTransactionList;
    }


    /**
     * Retrieves service transactions for a subscriber that are in a specific state. This
     * private method is used to filter transactions based on their state, allowing for
     * targeted retrieval of transactions for status-specific operations.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param productIndex The index of the product associated with the transactions.
     * @param state The specific state of transactions to retrieve.
     * @return A list of ServicesTransactions in the specified state.
     *
     * @AIGeneratedComment.
     */
    private List<ServicesTransactions> getServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex, int state)
            throws PortalException, SystemException
    {
        List<ServicesTransactions> servicesTransactionList = this.servicesTransactionsPersistence.findByServicesTransactions(subscriberIndex,
                productIndex, state, CompanyThreadLocal.getCompanyId());
        return servicesTransactionList;
    }


    /**
     * Retrieves all service transactions for a subscriber related to a particular product
     * index. This method is used to gather a comprehensive list of transactions for a
     * subscriber, which can then be used for analysis, reporting, or further processing.
     *
     * @param subscriberIndex The index of the subscriber whose transactions are to be
     *            retrieved.
     * @param productIndex The product index for which transactions are being sought.
     * @return A list of all ServicesTransactions associated with the specified product
     *         index.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<ServicesTransactions> getServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        DynamicQuery queryForRefreshTransaction = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex))
                .add(PropertyFactoryUtil.forName("state").ne(ServiceState.CANCELLED.getIntValue()))
                // .add(PropertyFactoryUtil.forName("state").ne(ServiceState.EXPIRED.getIntValue()))
                .add(PropertyFactoryUtil.forName("planIndex").eq(productIndex));
        List transactionsOfAssociatedService = ServicesTransactionsLocalServiceUtil.dynamicQuery(queryForRefreshTransaction);
        return ((List<ServicesTransactions>) transactionsOfAssociatedService);
    }


    /**
     * Obtains a list of service transactions for a subscriber that are not in a specific
     * state. This private method is used internally to filter out transactions based on
     * their state, typically as part of a larger transaction processing or status update
     * routine.
     *
     * @param subscriberIndex The subscriber's index.
     * @param productIndex The product index related to the transactions.
     * @param state The state to exclude from the results.
     * @return A list of ServicesTransactions that are not in the given state.
     *
     * @AIGeneratedComment.
     */
    private List<ServicesTransactions> getServiceTransactionsOfSubscriberNotequal(Long subscriberIndex, long productIndex, int state)
            throws PortalException, SystemException
    {
        List<ServicesTransactions> servicesTransactionList = this.servicesTransactionsPersistence
                .findByServicesTransactionsStateNotEqual(subscriberIndex, productIndex, state, CompanyThreadLocal.getCompanyId());
        return servicesTransactionList;
    }


    /**
     * Fetches all active service transactions for a subscriber based on a specific
     * service index. This method is useful for identifying all currently active
     * transactions associated with a given service, typically for management or reporting
     * purposes.
     *
     * @param subscriberIndex The index of the subscriber.
     * @param planIndex The index of the plan under which the service falls.
     * @param serviceIndex The index of the service in question.
     * @return A list of active ServicesTransactions for the specified service index.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getActiveServiceTansactionsByServiceIndex(Long subscriberIndex, long planIndex, int serviceIndex)
            throws SystemException
    {
        return this.servicesTransactionsPersistence.findByServiceIndexAndUserIndexAndState(subscriberIndex, serviceIndex, planIndex,
                ServiceState.CANCELLED.getIntValue(), CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of service transactions for a subscriber that do not match a
     * specific state. This method is used to filter transactions based on their current
     * state, excluding those that are in the specified 'notEqualState'.
     *
     * @param subscriberIndex The index of the subscriber whose transactions are to be
     *            retrieved.
     * @param serviceOptionIndex The index of the service option applied to the
     *            transactions.
     * @param notEqualState The state that the transactions should not be in.
     * @return A list of ServicesTransactions that meet the specified criteria.
     * @throws SystemException If a system-level error occurs during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getServicesTransactions(Long subscriberIndex, int serviceOptionIndex, int notEqualState) throws SystemException
    {
        return this.servicesTransactionsPersistence.findByByServiceOptionIndex(subscriberIndex, serviceOptionIndex, notEqualState,
                CompanyThreadLocal.getCompanyId());
    }


    /**
     * Cancels a service transaction, allowing for any necessary cleanup or rollback
     * procedures. This method is invoked to safely terminate a service transaction,
     * ensuring that any related resources are released and system state remains
     * consistent.
     *
     * @param serviceTransactionObj The service transaction to cancel.
     * @param subscriber The subscriber associated with the transaction.
     * @param option The service options that were in effect for the transaction.
     * @param requestDateTime The date and time at which the cancellation request was
     *            made.
     * @throws SystemException If a system-level error is encountered during cancellation.
     * @throws PortalException If an error related to the portal occurs during
     *             cancellation.
     * @throws AlepoRollBackException If an error occurs during the rollback phase of the
     *             cancellation.
     *
     * @AIGeneratedComment.
     */
    public void cancelServiceTransaction(ServicesTransactions serviceTransactionObj, Subscriber subscriber, ServiceOptions option,
            Date requestDateTime) throws SystemException, PortalException, AlepoRollBackException
    {
        logger.info("Cancelling serviceTransactions " + serviceTransactionObj.getServiceTransactionIndex() + " of subscriber "
                + subscriber.getSubscriberId());
        ServicesTransactions serviceTransaction = ServicesTransactionsUpdateHistoryLocalServiceUtil
                .createServicesTransactionsUpdateHistory(serviceTransactionObj);
        checkAndReleaseInventories(serviceTransaction);
        // remove subscription and rating tokes
        serviceTransaction.setRatingTokens(StringPool.BLANK);
        serviceTransaction.setServiceTokens(StringPool.BLANK);
        serviceTransaction.setPriorityTokens(StringPool.BLANK);
        // reset input parameters
        resetParameters(serviceTransaction, option, subscriber);
        if (subscriber.isPrepaid() && !serviceTransaction.fetchServiceOption().isPerpetual())
        {
            logger.info("Prepaid subscriber , so setting enddate of the service : " + serviceTransaction.getServiceTransactionIndex());
            serviceTransaction.setEndDate(requestDateTime);
        }
        serviceTransaction.setState(ServiceState.CANCELLED.getIntValue());
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
    }


    /**
     * Immediately cancels a service transaction and reverts any changes made by it. This
     * method is used for immediate rollback of a service transaction in case of errors or
     * user-initiated cancellations.
     *
     * @param serviceTransactionObj The service transaction to cancel.
     * @param subscriber The subscriber who owns the service transaction.
     * @param option The service options that were applied to the transaction.
     * @param requestDateTime The date and time when the cancellation was requested.
     * @throws SystemException If a system-level error occurs during the cancellation
     *             process.
     * @throws PortalException If there is an issue with portal integration during the
     *             cancellation.
     * @throws AlepoRollBackException If there is an error during the rollback of the
     *             transaction.
     *
     * @AIGeneratedComment.
     */
    public void cancelServiceTransactionSwitchNow(ServicesTransactions serviceTransactionObj, Subscriber subscriber, ServiceOptions option,
            Date requestDateTime) throws SystemException, PortalException, AlepoRollBackException
    {
        logger.info("Caneling serviceTransactions " + serviceTransactionObj.getServiceTransactionIndex() + " of subscriber "
                + subscriber.getSubscriberId());
        ServicesTransactions serviceTransaction = ServicesTransactionsUpdateHistoryLocalServiceUtil
                .createServicesTransactionsUpdateHistory(serviceTransactionObj);
        checkAndReleaseInventories(serviceTransaction);
        // remove subscription and rating tokes
        serviceTransaction.setRatingTokens(StringPool.BLANK);
        serviceTransaction.setServiceTokens(StringPool.BLANK);
        serviceTransaction.setPriorityTokens(StringPool.BLANK);
        // reset input parameters
        resetParameters(serviceTransaction, option, subscriber);
        // serviceTransaction.setEndDate(requestDateTime);
        serviceTransaction.setSubscriptionIdentifierIndex(0);
        serviceTransaction.setState(ServiceState.CANCELLED.getIntValue());
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
    }


    /**
     * Resets the parameters associated with a service transaction. This method is
     * typically called when a transaction needs to be re-initialized or updated with new
     * information.
     *
     * @param serviceTransaction The service transaction to reset parameters for.
     * @param serviceOption The new service options to apply to the transaction.
     * @param subscriber The subscriber associated with the transaction.
     *
     * @AIGeneratedComment.
     */
    private void resetParameters(ServicesTransactions serviceTransaction, ServiceOptions serviceOption, Subscriber subscriber)
            throws SystemException, AlepoRollBackException, PortalException
    {
        if (CheckForPLPServiceType(serviceOption))
        {
            return;
        }
        DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
        Map<String, ServiceParameters> serviceParamMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOption);
        if (serviceParamMap != null)
        {
            for (Entry<String, ServiceParameters> entry : serviceParamMap.entrySet())
            {
                ServiceParameters serviceParameter = entry.getValue();
                if (!serviceParameter.isServiceIdentifier())
                {
                    String storeValueIn = serviceParameter.getStoreValueIn();
                    if (StringUtils.isNotBlank(storeValueIn) && storeValueIn.toUpperCase().startsWith("SERVICESTRANSACTIONS"))
                    {
                        logger.trace("service parameter mappgin with : " + storeValueIn);
                        setParameterValueInColumn(StringPool.BLANK, storeValueIn, serviceTransaction);
                    }
                }
                // Code to reset subscription identifier for main service
                if (serviceParameter.isServiceIdentifier() && !"SwitchProduct".equalsIgnoreCase(ctx.getOperationCode()))
                {
                    if (!PipelineOperationsConstants.SWITCHPRODUCTENDOFPERIOD.equalsIgnoreCase(ctx.getOperationCode())
                            && !ctx.containsKey("skipResettingIdentifier"))
                    {
                        SubscriptionIdentifierLocalServiceUtil.resetSubscriptionIdentifier(serviceTransaction);
                    }
                }
            }
        }
    }


    /**
     * Checks if the provided service option corresponds to a 'Pay Later Plan' (PLP) type
     * of service. This method is used internally to determine the type of service for
     * further processing.
     *
     * @param serviceOption The service options to check for PLP type.
     * @return true if the service option is of PLP type; false otherwise.
     * @throws PortalException If there is an issue with the portal's configuration or
     *             state.
     * @throws SystemException If there is a system-level error encountered while
     *             performing the check.
     *
     * @AIGeneratedComment.
     */
    private boolean CheckForPLPServiceType(ServiceOptions serviceOption) throws PortalException, SystemException
    {
        Services service = ServicesLocalServiceUtil.getServices((long) serviceOption.getServiceIndex());
        if (service.getServiceType() == 1)
        {
            return true;
        }
        return false;
    }


    /**
     * Executes the purchase of a service for a given subscriber. This method handles the
     * entire process of service acquisition including validation of subscriber details,
     * application of service options, and updating the system with the transaction data.
     *
     * @param subscriber The subscriber who is purchasing the service.
     * @param subscriberDetail Detailed information about the subscriber.
     * @param serviceOption The service options to apply to the purchase.
     * @param inputDataParam Additional input parameters required for processing the
     *            service purchase.
     * @return A ServicesTransactions object representing the completed transaction.
     * @throws Exception If there is a failure during the service purchase process.
     *
     * @AIGeneratedComment.
     */
    public ServicesTransactions purchaseService(Subscriber subscriber, SubscriberDetail subscriberDetail, ServiceOptions serviceOption,
            Map<String, String> inputDataParam) throws Exception
    {
        // ServiceOptionsLocalServiceUtil.validateServices(serviceOption, subscriber);
        return addServicesTransactions(subscriber, subscriberDetail, serviceOption, inputDataParam, null);
    }


    /**
     * Verifies and releases any inventories associated with a given service transaction.
     * This method is part of the cleanup process where resources are freed once a service
     * transaction is completed or cancelled.
     *
     * @param serviceTransaction The service transaction whose associated inventories need
     *            to be released.
     * @throws PortalException If there is a portal-level issue during the inventory
     *             release.
     * @throws SystemException If there is a system-level issue during the inventory
     *             release.
     * @throws AlepoRollBackException If there is an error that requires reversing the
     *             inventory release.
     *
     * @AIGeneratedComment.
     */
    public void checkAndReleaseInventories(ServicesTransactions serviceTransaction) throws PortalException, SystemException, AlepoRollBackException
    {
        ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil.getServiceOptions((long) serviceTransaction.getServiceOptionIndex());
        Map<String, ServiceParameters> serviceParamMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOption);
        for (Entry<String, ServiceParameters> serviceParamEntry : serviceParamMap.entrySet())
        {
            ServiceParameters serviceParameter = serviceParamEntry.getValue();
            if ("inventorylist".equalsIgnoreCase(serviceParameter.getExternalProcessor()) && serviceParameter.getInventoryTypeIndex() != 0
                    && StringUtils.isNotEmpty(serviceParameter.getServiceTransactionColumn()))
            {
                String paramValue = UIHelper.invokeMethod(serviceTransaction, serviceParameter.getServiceTransactionColumn());
                if (StringUtils.isNotEmpty(paramValue))
                {
                    logger.info("relaseing inventory item " + paramValue + " from serviceTransactionsIndex "
                            + serviceTransaction.getServiceTransactionIndex());
                    // Added Shared Inventory Release Logic
                    releaseInventory(paramValue, serviceTransaction.getUserIndex());
                    if (CanceledInventoriesThreadLocal.getOperationName().equalsIgnoreCase("switchProductEOP"))
                    {
                        InventoryRepository inventoryRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(paramValue);
                        CanceledInventoriesThreadLocal.addInventoryItem(inventoryRepository);
                    }
                }
            }
        }
    }


    /**
     * Releases an inventory item associated with a subscriber back into the available
     * inventory pool. This method is typically called when a service transaction is
     * cancelled or a service option is no longer needed by the subscriber.
     *
     * @param inventoryItem The inventory item to be released.
     * @param subscriberIndex The unique identifier for the subscriber associated with the
     *            inventory item.
     * @throws SystemException If there is a system-level error during the release
     *             process.
     * @throws PortalException If there is a portal-level error during the release
     *             process.
     * @throws AlepoRollBackException If there is an error that necessitates a rollback of
     *             the transaction.
     *
     * @AIGeneratedComment.
     */
    private void releaseInventory(String inventoryItem, Long subscriberIndex) throws SystemException, PortalException, AlepoRollBackException
    {
        InventoryRepository inventoryRepositoryTemp = InventoryRepositoryLocalServiceUtil.getInventoryRepository(inventoryItem);
        if (inventoryRepositoryTemp.getTotalCapacity() > 1)
        {
            logger.info("Checking for shared inventory item " + inventoryItem + " if it is associated with another service transaction.");
            List<ServiceParameters> serviceParameterByInventoryType = ServiceParametersLocalServiceUtil
                    .getServiceParameterByInventoryType(inventoryRepositoryTemp.getInventoryTypeIndex());
            logger.info("Number of service parameters with this inventory type " + serviceParameterByInventoryType.size());
            StringBuffer queryString = new StringBuffer(
                    " SELECT SERVICETRANSACTIONINDEX,USERINDEX FROM SERVICESTRANSACTIONS WHERE companyId=${CompanyId} and USERINDEX = "
                            + subscriberIndex + " AND (");
            for (ServiceParameters serviceParameters : serviceParameterByInventoryType)
            {
                logger.info("Iterating through service parameters by invnetory type");
                queryString.append(serviceParameters.getStoreValueIn() + "=" + "'" + inventoryItem + "' OR ");
            }
            queryString.append(")");
            if (queryString.toString().contains("OR"))
            {
                queryString.delete(queryString.length() - 4, queryString.length() - 1);
            }
            logger.info(" CustomQueryLocalServiceUtil result " + queryString.toString());
            List<Object> queryResultSet = CustomQueryLocalServiceUtil.queryResultSet(queryString.toString(), 1000);
            if (queryResultSet.size() > 0)
            {
                InventoryRepositoryLocalServiceUtil.releaseInventory(inventoryItem);
            }
        }
        else
        {
            InventoryRepositoryLocalServiceUtil.releaseInventory(inventoryItem);
        }
    }


    /**
     * Retrieves a service transaction record from the database based on the provided
     * ServicesTransactions object. This method is used for fetching the persisted state
     * of a service transaction, often for verification or update purposes.
     *
     * @param servicesTransactionsObj The ServicesTransactions object containing the
     *            identifiers used to locate the transaction in the database.
     * @return The retrieved ServicesTransactions record from the database.
     *
     * @AIGeneratedComment.
     */
    public ServicesTransactions getServiceTransactionFromDB(ServicesTransactions servicesTransactionsObj)
            throws SystemException, NoSuchServicesTransactionsException, NoSuchServiceOptionsException, PortalException
    {
        DynamicQuery queryForRefreshTransaction = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("userIndex").eq(servicesTransactionsObj.getUserIndex()))
                .add(PropertyFactoryUtil.forName("serviceIndex").eq(servicesTransactionsObj.getServiceIndex()))
                .add(PropertyFactoryUtil.forName("serviceOptionIndex").eq(servicesTransactionsObj.getServiceOptionIndex()))
                .add(PropertyFactoryUtil.forName("state").eq(servicesTransactionsObj.getState()))
                .add(PropertyFactoryUtil.forName("planIndex").eq(servicesTransactionsObj.getPlanIndex()));
        Date serviceStartDate = servicesTransactionsObj.getStartDate();
        Date serviceEndDate = servicesTransactionsObj.getEndDate();
        if (serviceEndDate == null)
        {
            queryForRefreshTransaction.add(PropertyFactoryUtil.forName("endDate").isNull());
        }
        else
        {
            queryForRefreshTransaction.add(PropertyFactoryUtil.forName("endDate").ge(DateUtils.addSeconds(serviceEndDate, -1)));
            queryForRefreshTransaction.add(PropertyFactoryUtil.forName("endDate").le(DateUtils.addSeconds(serviceEndDate, 1)));
        }
        if (serviceStartDate == null)
        {
            queryForRefreshTransaction.add(PropertyFactoryUtil.forName("startDate").isNull());
        }
        else
        {
            queryForRefreshTransaction.add(PropertyFactoryUtil.forName("startDate").ge(DateUtils.addSeconds(serviceStartDate, -1)));
            queryForRefreshTransaction.add(PropertyFactoryUtil.forName("startDate").le(DateUtils.addSeconds(serviceStartDate, 1)));
        }
        List<Object> listOfServiceTransactions = ServicesTransactionsLocalServiceUtil.dynamicQuery(queryForRefreshTransaction);
        if (listOfServiceTransactions.size() > 0)
        {
            return (ServicesTransactions) listOfServiceTransactions.get(0);
        }
        throw new NoSuchServicesTransactionsException();
    }


    /**
     * Retrieves a list of service transactions for a specific subscriber, service, and
     * service option combination. This method is commonly used to audit or manage a
     * subscriber's service transactions.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @param serviceIndex The index representing the service.
     * @param serviceOptionIndex The index representing the service option.
     * @return A list of matching service transactions.
     * @throws SystemException If there is a system-level exception encountered while
     *             processing.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getServiceTransactions(long subscriberIndex, int serviceIndex, int serviceOptionIndex) throws SystemException
    {
        return this.servicesTransactionsPersistence.findByServiceAndServiceOption(subscriberIndex, serviceIndex, serviceOptionIndex,
                CompanyThreadLocal.getCompanyId());
    }


    /**
     * Checks if the specified subscriber currently has the given service option. This
     * method is used to verify whether a service option is already associated with a
     * subscriber, typically before attempting to add or renew the service option.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @param serviceOption The service option to check against the subscriber's services.
     * @return True if the subscriber has the service option, false otherwise.
     * @throws SystemException If there is a system-level exception encountered while
     *             processing.
     *
     * @AIGeneratedComment.
     */
    public boolean isSubscriberHaveThisServiceOption(long subscriberIndex, ServiceOptions serviceOption) throws SystemException
    {
        List<ServicesTransactions> serviceTransactions = getServiceTransactions(subscriberIndex, serviceOption.getServiceIndex(),
                (int) serviceOption.getServiceOptionIndex());
        for (ServicesTransactions ServiceTransaction : serviceTransactions)
        {
            if (ServiceTransaction.getState() == ServiceState.ACTIVE.getIntValue()
                    || ServiceTransaction.getState() == ServiceState.PENDING.getIntValue())
            {
                return true;
            }
        }
        return false;
    }


    /**
     * Identifies service transactions for cancellation based on the provided subscriber
     * index, product index, and service options. This method filters the transactions
     * that match the given criteria and prepares them for cancellation.
     *
     * @param subscriberIndex The unique identifier of the subscriber.
     * @param productIndex The unique identifier of the product.
     * @param serviceOptions A list of service options that may be associated with the
     *            transactions to cancel.
     * @return A list of service transactions that are eligible for cancellation.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getServiceToCancel(long subscriberIndex, long productIndex, List<ServiceOptions> serviceOptions)
            throws PortalException, SystemException
    {
        List<ServicesTransactions> services = getServiceTransactionsOfSubscriberNotequal(subscriberIndex, (int) productIndex,
                ServiceState.CANCELLED.getIntValue());
        List<ServicesTransactions> commonServices = new ArrayList<ServicesTransactions>();
        for (ServicesTransactions service : services)
        {
            for (ServiceOptions serviceOption : serviceOptions)
            {
                if (serviceOption.getServiceOptionIndex() == service.getServiceOptionIndex())
                {
                    commonServices.add(service);
                }
            }
        }
        services.removeAll(commonServices);
        return services;
    }


    /**
     * Fetches a list of service transactions that are candidates for cancellation for a
     * specific subscriber and product. This method is typically used to identify services
     * that a subscriber no longer wishes to maintain or that are no longer valid.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @param productIndex The unique identifier for the product.
     * @return A list of service transactions that can be cancelled.
     * @throws PortalException If there is a portal-level exception encountered while
     *             processing.
     * @throws SystemException If there is a system-level exception encountered while
     *             processing.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getServicesToCancel(long subscriberIndex, long productIndex) throws PortalException, SystemException
    {
        List<ServicesTransactions> services = getServiceTransactionsOfSubscriberNotequal(subscriberIndex, (int) productIndex,
                ServiceState.CANCELLED.getIntValue());
        return services;
    }


    /**
     * Obtains a list of service options that a subscriber can purchase for a given
     * product. This method determines which service options are available for purchase by
     * comparing the provided options with the subscriber's existing services.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @param productIndex The unique identifier for the product.
     * @param serviceOptions A list of potential service options to be considered for
     *            purchase.
     * @return A list of service options that the subscriber can purchase.
     *
     * @AIGeneratedComment.
     */
    public List<ServiceOptions> getServiceToPurchase(long subscriberIndex, long productIndex, List<ServiceOptions> serviceOptions)
            throws PortalException, SystemException
    {
        List<ServicesTransactions> services = getServiceTransactionsOfSubscriberNotequal(subscriberIndex, (int) productIndex,
                ServiceState.CANCELLED.getIntValue());
        List<ServiceOptions> commonServices = new ArrayList<ServiceOptions>();
        for (ServicesTransactions service : services)
        {
            for (ServiceOptions serviceOption : serviceOptions)
            {
                if (serviceOption.getServiceOptionIndex() == service.getServiceOptionIndex()
                        && serviceOption.getServiceOptionType() != ServiceOptionType.FIXEDVALIDITY)
                {
                    commonServices.add(serviceOption);
                }
            }
        }
        serviceOptions.removeAll(commonServices);
        return serviceOptions;
    }


    /**
     * Retrieves a list of service options available for renewal for a given subscriber
     * and product. This method filters through all service options and identifies which
     * ones are eligible for renewal based on the subscriber's current subscriptions.
     *
     * @param subscriberIndex The unique identifier for the subscriber.
     * @param productIndex The unique identifier for the product.
     * @param serviceOptions A list of potential service options to be considered for
     *            renewal.
     * @return A list of service options that are eligible for renewal.
     *
     * @AIGeneratedComment.
     */
    public List<ServiceOptions> getServiceToRenew(long subscriberIndex, long productIndex, List<ServiceOptions> serviceOptions)
            throws PortalException, SystemException
    {
        List<ServicesTransactions> services = getServiceTransactionsOfSubscriberNotequal(subscriberIndex, (int) productIndex,
                ServiceState.CANCELLED.getIntValue());
        List<ServiceOptions> commonServices = new ArrayList<ServiceOptions>();
        for (ServicesTransactions service : services)
        {
            for (ServiceOptions serviceOption : serviceOptions)
            {
                if (serviceOption.getServiceOptionIndex() == service.getServiceOptionIndex()
                        && serviceOption.getServiceOptionType() != ServiceOptionType.FIXEDVALIDITY)
                {
                    commonServices.add(serviceOption);
                }
            }
        }
        serviceOptions.removeAll(commonServices);
        return serviceOptions;
    }


    /**
     * Renews an existing service transaction for a subscriber using the specified service
     * options. This method updates the service transaction to reflect the new state after
     * renewal. It is typically called when a subscription service period has ended, and
     * the subscriber wishes to continue the service.
     *
     * @param serviceTransaction The current service transaction that needs to be renewed.
     * @param serviceOption The service options to apply to the renewal transaction.
     * @param subscriber The subscriber who owns the service transaction.
     * @return The updated service transaction post renewal.
     *
     * @AIGeneratedComment.
     */
    public ServicesTransactions renewServiceTransaction(ServicesTransactions serviceTransaction, ServiceOptions serviceOption, Subscriber subscriber)
            throws SystemException, PortalException, AlepoRollBackException
    {
        logger.info("before:" + serviceTransaction.getState());
        if (serviceTransaction.getState() != ServiceState.BLOCKED.getIntValue() && serviceTransaction.getState() != ServiceState.FREEZE.getIntValue())
        {
            serviceTransaction.setState(0);
            serviceTransaction.setBarringStatus(UNBARRED);
        }
        logger.info("after set state:" + serviceTransaction.getState());
        serviceTransaction.setStartDate(ContextHelperUtil.getContextDate());
        serviceTransaction.reSetTokens();
        serviceTransaction.setPlanIndex(subscriber.getProductIndex());
        if (subscriber.getType() == SubscriberType.NON_CYCLIC)
        {
            serviceTransaction = setEndDate(serviceTransaction, serviceOption, subscriber);
        }
        else
        {
            serviceTransaction = setEndDateWithTimeTruncate(serviceTransaction);
        }
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
        return serviceTransaction;
    }


    /**
     * Set the end date of a service transaction and truncate the time to the start of the
     * day. This private method is used internally to standardize the end time of service
     * transactions to simplify calculations and comparisons.
     *
     * @param serviceTransaction The service transaction whose end date is to be set.
     * @return The service transaction with the modified end date.
     *
     * @AIGeneratedComment.
     */
    private ServicesTransactions setEndDateWithTimeTruncate(ServicesTransactions serviceTransaction)
    {
        if (serviceTransaction.getEndDate() != null)
        {
            serviceTransaction.setEndDate(DateUtils.truncate(serviceTransaction.getEndDate(), Calendar.DATE));
            return serviceTransaction;
        }
        else
        {
            return serviceTransaction;
        }
    }


    /**
     * Adjust the validity period of services based on various parameters such as service
     * identifier, transaction type, and duration. This method is used to modify the
     * validity of service transactions, which can be useful in scenarios like promotional
     * offers or penalties.
     *
     * @param serviceIdentifierName The name of the service identifier to match.
     * @param serviceIdentifierValue The value of the service identifier to match.
     * @param transactionType The type of transaction to filter by.
     * @param durationOption The option indicating how to apply the duration change.
     * @param duration The duration to apply to the service's validity.
     * @param maxValidity The maximum allowed validity to enforce.
     * @return A list of transaction IDs that have been adjusted.
     * @throws PortalException If the adjustment process encounters any portal-specific
     *             issues.
     * @throws SystemException If there is a system-level failure during the adjustment
     *             process.
     * @throws AlepoRollBackException If there is an issue that requires rolling back the
     *             transaction.
     *
     * @AIGeneratedComment.
     */
    public List<Long> adjustServiceValidity(String serviceIdentifierName, String serviceIdentifierValue, String transactionType,
            String durationOption, String duration, String maxValidity) throws PortalException, SystemException, AlepoRollBackException
    {
        List<Long> adjustServices = new ArrayList<Long>();
        ServicesTransactions serviceTransaction = fetchTxnForExtendValidity(serviceIdentifierName, serviceIdentifierValue);
        if (serviceTransaction != null)
        {
            List<ServicesTransactions> txnList = new ArrayList<>();
            boolean allowExtendValidityForMandatoryServices = GetterUtil
                    .getBoolean(ConfUtil.getInstance().getKeyValue("Misc", "allowExtendValidityForMandatoryServices", ""), false);
            if (allowExtendValidityForMandatoryServices)
            {
                txnList = fetchAllTxnForExtendValidity(serviceIdentifierName, serviceIdentifierValue);
                if (!txnList.contains(serviceTransaction))
                {
                    txnList.add(serviceTransaction);
                }
            }
            else
            {
                txnList.add(serviceTransaction);
            }
            Date currertDate = serviceTransaction.getEndDate();
            Date newEndDate;
            if ("true".equalsIgnoreCase(maxValidity))
            {
                newEndDate = DateUtil.calculateValidityDate(ContextHelperUtil.getContextDate(), transactionType, durationOption, duration);
                if (currertDate.after(newEndDate))
                {
                    newEndDate = currertDate;
                }
            }
            else
            {
                newEndDate = DateUtil.calculateValidityDate(currertDate, transactionType, durationOption, duration);
            }
            logger.info("calculate end date " + newEndDate);
            logger.info(" txnList : " + txnList);
            for (ServicesTransactions txn : txnList)
            {
                setEndDate(newEndDate, txn);
                adjustServices.add(txn.getServiceTransactionIndex());
            }
        }
        return adjustServices;
    }


    /**
     * Retrieve all service transactions that match a given service identifier name and
     * value, for the purpose of extending their validity. This private method is used
     * internally to fetch multiple transaction records that need their validity periods
     * extended.
     *
     * @param serviceIdentifierName The name of the service identifier to match.
     * @param serviceIdentifierValue The value of the service identifier to match.
     * @return A list of ServicesTransactions objects that match the criteria.
     *
     * @AIGeneratedComment.
     */
    private List<ServicesTransactions> fetchAllTxnForExtendValidity(String serviceIdentifierName, String serviceIdentifierValue)
            throws SystemException
    {
        List<ServicesTransactions> serviceTransactionsForGivenIdentifier = fetchAllServiceTrasnactionUsingServiceIdentifier(serviceIdentifierName,
                serviceIdentifierValue);
        return serviceTransactionsForGivenIdentifier.stream().filter(txn -> {
            try
            {
                return txn.fetchServiceOption() != null && txn.fetchServiceOption().getPurchaseOption() == 0;
            }
            catch (Exception e)
            {
                return false;
            }
        }).collect(Collectors.toList());
    }


    /**
     * Retrieve a service transaction that matches a given service identifier name and
     * value, for the purpose of extending its validity. This private method is used
     * internally to fetch a specific transaction record that needs its validity period
     * extended.
     *
     * @param serviceIdentifierName The name of the service identifier to match.
     * @param serviceIdentifierValue The value of the service identifier to match.
     * @return The matching ServicesTransactions object, or null if no match is found.
     * @throws SystemException If there is a system-level failure during the retrieval
     *             process.
     *
     * @AIGeneratedComment.
     */
    private ServicesTransactions fetchTxnForExtendValidity(String serviceIdentifierName, String serviceIdentifierValue) throws SystemException
    {
        // Following method changed for getting all services
        List<ServicesTransactions> serviceTransactionsActiveAndExpire = fetchServiceTrasnactionUsingServiceIdentifier(serviceIdentifierName,
                serviceIdentifierValue);
        Comparator<ServicesTransactions> dateComparator = Comparator.comparing(ServicesTransactions::getEndDate);
        ServicesTransactions srTxn = null;
        try
        {
            srTxn = serviceTransactionsActiveAndExpire.stream().filter(serviceTxn -> {
                try
                {
                    return (serviceTxn.getEndDate() != null && serviceTxn.fetchServiceOption().isDriveAccountValidity());
                }
                catch (PortalException | SystemException e)
                {
                    return false;
                }
            }).max(dateComparator).get();
        }
        catch (Exception e)
        {
            logger.debug(e.getMessage());
        }
        if (srTxn == null)
        {
            logger.info("No services found with drive Account Validity as true, so check for service having max validity");
            // Skipping perpetual services in filter
            return serviceTransactionsActiveAndExpire.stream().filter(serviceTxn -> serviceTxn.getEndDate() != null).max(dateComparator).get();
        }
        return srTxn;
    }


    /**
     * Calculate the latest date until which services are valid for a given subscriber and
     * product, considering a list of service indexes. This method is typically used to
     * determine the end date of a service bundle or package for a subscriber.
     *
     * @param subscriberIndex The index of the subscriber in question.
     * @param productIndex The index of the product associated with the subscriber.
     * @param serviceIndexes A list of indexes representing the services for which the
     *            maximum date is to be calculated.
     * @return The latest valid date for the services.
     * @throws SystemException If there is a system-level failure during the calculation
     *             process.
     * @throws ParseException If there is an error parsing the date during the
     *             calculation.
     *
     * @AIGeneratedComment.
     */
    public Date getMaxServiceDate(long subscriberIndex, long productIndex, List<Long> serviceIndexes) throws SystemException, ParseException
    {
        Long[] longObjects = serviceIndexes.toArray(new Long[serviceIndexes.size()]);
        DynamicQuery maxEndDateQuery = ServicesTransactionsLocalServiceUtil.dynamicQuery();
        maxEndDateQuery.add(RestrictionsFactoryUtil.eq("userIndex", subscriberIndex));
        maxEndDateQuery.add(RestrictionsFactoryUtil.in("serviceTransactionIndex", Arrays.asList(longObjects)));
        maxEndDateQuery.add(RestrictionsFactoryUtil.eq("planIndex", productIndex));
        maxEndDateQuery.setProjection(ProjectionFactoryUtil.max("endDate"));
        List<Object> maxEndDate = ServicesTransactionsLocalServiceUtil.dynamicQuery(maxEndDateQuery);
        Object objects = (Object) maxEndDate.get(0);
        DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date endDate = formatter.parse(objects.toString());
        return endDate;
    }


    /**
     * Re-activate all services for a given subscriber. This method is used to remove the
     * suspension from all services of a subscriber, typically after the subscriber has
     * addressed the reasons for the original suspension, such as settling an overdue
     * bill.
     *
     * @param subscriber The subscriber whose service suspensions are to be lifted.
     * @throws PortalException If the unsuspension process encounters any portal-specific
     *             issues.
     * @throws SystemException If there is a system-level failure during the unsuspension
     *             process.
     * @throws AlepoRollBackException If there is an issue that requires rolling back the
     *             transaction.
     *
     * @AIGeneratedComment.
     */
    public void unSuspendSubscriberServices(Subscriber subscriber) throws PortalException, SystemException, AlepoRollBackException
    {
        List<ServicesTransactions> serviceTransactions = getServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(),
                subscriber.getProductIndex(), ServiceState.SUSPENDED.getIntValue());
        for (ServicesTransactions serviceTransaction : serviceTransactions)
        {
            unSuspendService(serviceTransaction);
        }
    }


    /**
     * Lift the suspension on specific services for a subscriber based on a dunning
     * action. This method reverses the suspension applied by the
     * suspendSubscriberActionServices method, typically after the subscriber has taken
     * corrective action.
     *
     * @param subscriber The subscriber whose service suspensions are to be lifted.
     * @param dunningAction The dunning action associated with the services to be
     *            unsuspended.
     *
     * @AIGeneratedComment.
     */
    public void unSuspendSubscriberActionServices(Subscriber subscriber, String dunningAction)
            throws PortalException, SystemException, AlepoRollBackException
    {
        List<ServicesTransactions> serviceTransactions = getServiceTransactionsOfSubscriberNotequal(subscriber.getSubscriberIndex(),
                subscriber.getProductIndex(), ServiceState.CANCELLED.getIntValue());
        for (ServicesTransactions serviceTransaction : serviceTransactions)
        {
            if (dunningAction.equalsIgnoreCase("Incoming Barred"))
            {
                logger.debug("serviceTransactionIndex: " + serviceTransaction.getServiceTransactionIndex());
                serviceTransaction.setState(ServiceState.ACTIVE.getIntValue());
                serviceTransaction.setInputData20("");
                ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
            }
            else if (dunningAction.equalsIgnoreCase("Outgoing Barred"))
            {
                logger.debug("serviceTransactionIndex: " + serviceTransaction.getServiceTransactionIndex());
                serviceTransaction.setState(ServiceState.ACTIVE.getIntValue()); // serviceTransaction.setSuspendDate(suspendDate);
                serviceTransaction.setInputData21("");
                ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
            }
            else
            {
                serviceTransaction.setInputData20("");
                serviceTransaction.setInputData21("");
                unSuspendService(serviceTransaction);
            }
        }
    }


    /**
     * Re-activate a previously suspended service transaction. This method is used to lift
     * the suspension on a service, allowing the subscriber to use it again. It is
     * typically called after a subscriber has resolved the issues that led to the
     * suspension.
     *
     * @param serviceTransaction The service transaction that is to be unsuspended.
     * @throws PortalException If the unsuspension process encounters any portal-specific
     *             issues.
     * @throws SystemException If there is a system-level failure during the unsuspension
     *             process.
     * @throws AlepoRollBackException If there is an issue that requires rolling back the
     *             transaction.
     *
     * @AIGeneratedComment.
     */
    public void unSuspendService(ServicesTransactions serviceTransaction) throws PortalException, SystemException, AlepoRollBackException
    {
        serviceTransaction.setSuspendDate(null);
        if (serviceTransaction.getEndDate() == null || serviceTransaction.getEndDate().after(new Date()))
        {
            serviceTransaction.setState(ServiceState.ACTIVE.getIntValue());
            serviceTransaction.setBarringStatus(UNBARRED);
        }
        else
        {
            serviceTransaction.setState(ServiceState.EXPIRED.getIntValue());
            serviceTransaction.setBarringStatus(BARRED);
        }
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
    }


    /**
     * Suspend all services for a given subscriber as of a specified date. This method is
     * used to temporarily disable access to all services for a subscriber, typically in
     * the case of overdue payments or other compliance issues.
     *
     * @param subscriber The subscriber whose services are to be suspended.
     * @param suspendDate The date when the suspension should take effect.
     * @throws PortalException If the suspension process encounters any portal-specific
     *             issues.
     * @throws SystemException If there is a system-level failure during the suspension
     *             process.
     *
     * @AIGeneratedComment.
     */
    public void suspendSubscriberServices(Subscriber subscriber, Date suspendDate) throws PortalException, SystemException
    {
        List<ServicesTransactions> serviceTransactions = getServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(),
                subscriber.getProductIndex(), ServiceState.ACTIVE.getIntValue());
        for (ServicesTransactions serviceTransaction : serviceTransactions)
        {
            suspendService(serviceTransaction, suspendDate);
        }
    }


    /**
     * Suspend specific services and service options for a subscriber based on a dunning
     * action. This method allows for targeted suspension of services by specifying names
     * and options of the services to be suspended. It is typically used in response to
     * non-compliance with billing or service policies.
     *
     * @param subscriber The subscriber whose services are to be suspended.
     * @param dunningAction The dunning action that triggered the suspension.
     * @param suspendDate The date when the suspension should take effect.
     * @param serviceName A StringJoiner containing the names of the services to suspend.
     * @param serviceOptionName A StringJoiner containing the names of the service options
     *            to suspend.
     * @throws PortalException If the suspension process encounters any portal-specific
     *             issues.
     * @throws SystemException If there is a system-level failure during the suspension
     *             process.
     *
     * @AIGeneratedComment.
     */
    public void suspendSubscriberActionServices(Subscriber subscriber, String dunningAction, Date suspendDate, StringJoiner serviceName,
            StringJoiner serviceOptionName) throws PortalException, SystemException
    {
        List<ServicesTransactions> serviceTransactions = ServicesTransactionsLocalServiceUtil
                .getSubscriberNonCancelServices(subscriber.getSubscriberIndex(), subscriber.getProductIndex());
        for (ServicesTransactions serviceTransaction : serviceTransactions)
        {
            if (dunningAction.equalsIgnoreCase("Incoming Barred"))
            {
                serviceTransaction.setInputData20("IncomingBarred");
                logger.debug("serviceTransactionIndex: " + serviceTransaction.getServiceTransactionIndex());
                serviceTransaction.setState(ServiceState.PARTIAL_SUSPEND.getIntValue());
                ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
            }
            else if (dunningAction.equalsIgnoreCase("Outgoing Barred"))
            {
                logger.debug("serviceTransactionIndex: " + serviceTransaction.getServiceTransactionIndex());
                serviceTransaction.setState(ServiceState.PARTIAL_SUSPEND.getIntValue());
                serviceTransaction.setInputData21("OutgoingBarred");
                ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
            }
            else
            {
                suspendService(serviceTransaction, suspendDate);
            }
            long ServiceIndex = serviceTransaction.getServiceIndex();
            Services services = ServicesLocalServiceUtil.getServices(ServiceIndex);
            serviceName.add(String.valueOf(services.getServiceName()));
            long ServiceOptionIndex = serviceTransaction.getServiceOptionIndex();
            ServiceOptions ServiceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(ServiceOptionIndex);
            serviceOptionName.add(String.valueOf(ServiceOptions.getServiceOptionName()));
        }
    }


    /**
     * Suspends a service transaction as of the specified suspend date. This method
     * updates the transaction's status to suspended and records the date of suspension,
     * which can be used for billing or service resumption purposes.
     *
     * @param serviceTransaction The service transaction to suspend.
     * @param suspendDate The date on which the service is to be suspended.
     * @throws PortalException if there are issues with the portal's operations during
     *             suspension.
     * @throws SystemException if there is a system-level error preventing the suspension.
     *
     * @AIGeneratedComment.
     */
    public void suspendService(ServicesTransactions serviceTransaction, Date suspendDate) throws PortalException, SystemException
    {
        serviceTransaction.setState(ServiceState.SUSPENDED.getIntValue());
        serviceTransaction.setSuspendDate(suspendDate);
        serviceTransaction.setBarringStatus(BARRED);
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
    }


    /**
     * Retrieves a list of service transactions for a particular service index. This
     * method simplifies the process of obtaining all transactions associated with a
     * specific service identified by the service index.
     *
     * @param serviceIndex The index of the service for which transactions are to be
     *            retrieved.
     * @return A list of service transactions associated with the specified service index.
     * @throws SystemException if there is an issue accessing the transactions.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getServiceTransactions(long serviceIndex) throws SystemException
    {
        return this.servicesTransactionsPersistence.findByServiceTransactionFromServiceIndex((int) serviceIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Fetches a list of service transactions based on a given service index and service
     * option index. This method is used to retrieve specific transactions that match the
     * provided indices, which represent particular service configurations.
     *
     * @param serviceIndex The index representing a specific service.
     * @param serviceOptionIndex The index representing a specific option within the
     *            service.
     * @return A list of service transactions that match the given indices.
     * @throws SystemException if there is an issue retrieving the transactions from the
     *             system.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getServiceTransactions(long serviceIndex, long serviceOptionIndex) throws SystemException
    {
        return this.servicesTransactionsPersistence.findByServiceTransactionFromServiceOptionIndex((int) serviceIndex, (int) serviceOptionIndex,
                CompanyThreadLocal.getCompanyId());
    }


    /**
     * Determines the service index for a selected inventory item in relation to a
     * subscriber's transaction. This method is used to map an inventory item to a service
     * index that is relevant to a particular service transaction.
     *
     * @param inventoryItem The inventory item to find the service index for.
     * @param subscriberTransaction The subscriber's service transaction that is
     *            associated with the inventory item.
     * @return The service index that corresponds to the selected inventory item, or null
     *         if not found.
     *
     * @AIGeneratedComment.
     */
    public Integer getServiceIndexForSelectInv(String inventoryItem, ServicesTransactions subscriberTransaction)
    {
        int serviceIndex = 0;
        for (int i = 1; i <= 30; i++)
        {
            String methodName = "getInputData" + i;
            try
            {
                Method method = subscriberTransaction.getClass().getMethod(methodName);
                String trnasactionInv = (String) method.invoke(subscriberTransaction);
                if (inventoryItem.equals(trnasactionInv))
                {
                    serviceIndex = subscriberTransaction.getServiceIndex();
                    return serviceIndex;
                }
            }
            catch (Exception e)
            {
                logger.debug("error in inkoing method::" + e);
            }
        }
        return serviceIndex;
    }


    /**
     * Obtains a set of service options associated with a given subscriber. This method is
     * used to identify all the possible service options a subscriber is entitled to or is
     * currently using.
     *
     * @param users The subscriber whose service options are to be retrieved.
     * @return A set of strings representing the service options of the subscriber.
     *
     * @AIGeneratedComment.
     */
    public Set<String> getServiceOptions(Subscriber users)
    {
        Set<String> serviceOptionsSet = new HashSet<String>();
        try
        {
            List<ServicesTransactions> list = ServicesTransactionsLocalServiceUtil
                    .getActiveServiceTransactionsOfSubscriber(users.getSubscriberIndex(), users.getProductIndex());
            for (ServicesTransactions st : list)
            {
                serviceOptionsSet.add("" + st.getServiceOptionIndex());
            }
        }
        catch (Exception e)
        {
            logger.error(e);
        }
        logger.debug("serviceOptionSet: " + serviceOptionsSet);
        return serviceOptionsSet;
    }


    /**
     * Retrieves a map of service transactions that are ready for provisioning based on
     * the current transaction. This method filters and organizes transactions that need
     * to be provisioned next based on business logic.
     *
     * @param currentTransaction The current service transaction used as a basis for
     *            determining which transactions are ready for provisioning.
     * @return A map of service transactions keyed by a unique identifier, ready for
     *         provisioning.
     *
     * @AIGeneratedComment.
     */
    public Map<String, ServicesTransactions> getTransactionsForProvisioning(ServicesTransactions currentTransaction)
            throws PortalException, SystemException
    {
        Map<String, ServicesTransactions> txnMap = new HashMap<>();
        try
        {
            List<ServicesTransactions> serviceTransactionsList = getTransactionsWithIdentifierAndNotEqualStates(currentTransaction,
                    ServiceState.CANCELLED.getIntValue() + "," + ServiceState.EXPIRED.getIntValue());
            return getServiceTxnOfDifferentsrcOptns(serviceTransactionsList);
        }
        catch (NoSuchServicesTransactionsException e)
        {
            logger.warn("No service found with given index SubscriptionIdentifierIndex" + currentTransaction.getSubscriptionIdentifierIndex());
            return txnMap;
        }
    }


    /**
     * Creates a map of service transactions grouped by different source options from the
     * provided list. This method is typically used to organize transactions for further
     * processing or analysis.
     *
     * @param serviceTransactionsList The list of service transactions to be grouped.
     * @return A map with the source option as a key and the corresponding service
     *         transaction as the value.
     *
     * @AIGeneratedComment.
     */
    private Map<String, ServicesTransactions> getServiceTxnOfDifferentsrcOptns(List<ServicesTransactions> serviceTransactionsList)
    {
        Map<String, ServicesTransactions> txnMap = new HashMap<>();
        serviceTransactionsList.forEach(txnToPrcs -> {
            String key = txnToPrcs.getServiceIndex() + "_" + txnToPrcs.getServiceOptionIndex();
            boolean isAdd = true;
            if (txnMap.containsKey(key))
            {
                ServicesTransactions oldTxn = (ServicesTransactions) txnMap.get(key);
                if ((txnToPrcs.getEndDate() != null && oldTxn.getEndDate() != null
                        && txnToPrcs.getEndDate().getTime() < oldTxn.getEndDate().getTime())
                        || (txnToPrcs.getEndDate() == null && oldTxn.getEndDate() == null
                                && txnToPrcs.getServiceTransactionIndex() < oldTxn.getServiceTransactionIndex()))
                    isAdd = false;
            }
            if (isAdd)
                txnMap.put(key, txnToPrcs);
        });
        return txnMap;
    }


    /**
     * Retrieves a list of service transactions that have the same identifier as the
     * current transaction but are not in the specified states. This method is useful for
     * identifying related transactions that are in different stages of processing.
     *
     * @param currentTransaction The current service transaction to use as a reference for
     *            the identifier.
     * @param states A string representing the states that the retrieved transactions
     *            should not be in.
     * @return A list of service transactions matching the criteria.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getTransactionsWithIdentifierAndNotEqualStates(ServicesTransactions currentTransaction, String states)
            throws PortalException, SystemException
    {
        Date currentDate = AjaxHelper.convertDateIntoAlepoDateFormat(new Date());
        DynamicQuery serviceTransactionQuery = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(RestrictionsFactoryUtil.eq("userIndex", Long.valueOf(currentTransaction.getUserIndex())))
                .add(RestrictionsFactoryUtil.eq("planIndex", Long.valueOf(currentTransaction.getPlanIndex())))
                .add(RestrictionsFactoryUtil.eq("subscriptionIdentifierIndex", Long.valueOf(currentTransaction.getSubscriptionIdentifierIndex())))
                .add(RestrictionsFactoryUtil.or(PropertyFactoryUtil.forName("endDate").ge(currentDate),
                        PropertyFactoryUtil.forName("endDate").isNull()));
        for (String state : states.split(","))
            serviceTransactionQuery.add(RestrictionsFactoryUtil.ne("state", Integer.valueOf(Integer.parseInt(state))));
        List<ServicesTransactions> serviceTransctionList = (List) ServicesTransactionsLocalServiceUtil.dynamicQuery(serviceTransactionQuery);
        return serviceTransctionList;
    }


    /**
     * Checks if a service transaction is eligible for cancellation as of the provided
     * current date. This method may involve checking the service's status, duration, and
     * other conditions that affect its eligibility for cancellation.
     *
     * @param servicesTransactions The service transactions to evaluate for cancellation
     *            eligibility.
     * @param currentDate The date against which the eligibility is to be checked.
     *
     * @AIGeneratedComment.
     */
    public void validateIfServiceEligibleToCancel(ServicesTransactions servicesTransactions, Date currentDate)
            throws AlepoRollBackException, PortalException, SystemException
    {
        ServiceOptions serviceOptions = servicesTransactions.fetchServiceOption();
        validateIfCompulsoryService(serviceOptions);
        validateIfAllowedToCancel(serviceOptions, servicesTransactions.getStartDate(), currentDate);
    }


    /**
     * Validates whether a service can be cancelled based on its options, start date, and
     * the current date. This method checks if the service is within the allowed time
     * frame for cancellation and throws an exception if the cancellation is not
     * permitted.
     *
     * @param serviceOptions The service options that contain cancellation policies.
     * @param startDate The start date of the service.
     * @param currentDate The current date to compare against the start date.
     * @throws AlepoRollBackException if the service is not allowed to be cancelled based
     *             on the conditions.
     *
     * @AIGeneratedComment.
     */
    private void validateIfAllowedToCancel(ServiceOptions serviceOptions, Date startDate, Date currentDate) throws AlepoRollBackException
    {
        if (!serviceOptions.getCancelAllowed())
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_SERVICE_NOT_ALLOWED_TO_CANCEL, serviceOptions.getServiceOptionName());
        }
        // SER-4890:SE - cancelNotActivatedService Services are getting billed
        if (startDate != null)
        {
            int daysPassed = com.liferay.portal.kernel.util.DateUtil.getDaysBetween(startDate, currentDate, TimeZone.getDefault());
            if (daysPassed < serviceOptions.getCancelAllowedAfterDays())
            {
                throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_SERVICE_NOT_ALLOWED_TO_CANCEL_WITHIN_DAYS,
                        String.valueOf((serviceOptions.getCancelAllowedAfterDays()) - daysPassed), serviceOptions.getServiceOptionName());
            }
        }
    }


    /**
     * Validates whether the provided service options correspond to a compulsory service.
     * This method is critical for ensuring that mandatory services are not inadvertently
     * removed or modified, which could lead to a breach of service contracts or
     * regulatory requirements.
     *
     * @param serviceOptions The service options to be validated for compulsory status.
     * @throws AlepoRollBackException If the service options are not valid and a rollback
     *             is required.
     *
     * @AIGeneratedComment.
     */
    private void validateIfCompulsoryService(ServiceOptions serviceOptions) throws AlepoRollBackException
    {
        if (serviceOptions.getPurchaseOption() == 0)
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_COMPULSARY_SERVICE_CANNOT_CANCELED,
                    serviceOptions.getServiceOptionName());
        }
    }


    /**
     * Marks a service transaction as expired, effectively ending the service's active
     * status. This method is used to manage the lifecycle of services, ensuring that
     * services that have reached their end-of-life or are no longer valid are properly
     * transitioned to an expired state.
     *
     * @param serviceTransactionObj The ServicesTransactions object representing the
     *            service to be expired.
     * @throws SystemException If there is an issue accessing the system's data.
     * @throws PortalException If there is a portal-related exception.
     * @throws AlepoRollBackException If there is an exception that necessitates a
     *             rollback of the transaction.
     *
     * @AIGeneratedComment.
     */
    public void expireService(ServicesTransactions serviceTransactionObj) throws SystemException, PortalException, AlepoRollBackException
    {
        ServicesTransactions serviceTransaction = ServicesTransactionsUpdateHistoryLocalServiceUtil
                .createServicesTransactionsUpdateHistory(serviceTransactionObj);
        // remove subscription and rating tokes
        serviceTransaction.setState(ServiceState.EXPIRED.getIntValue());
        serviceTransaction.setBarringStatus(BARRED);
        serviceTransaction.setServiceTokens(StringPool.BLANK);
        serviceTransaction.setRatingTokens(StringPool.BLANK);
        serviceTransaction.setPriorityTokens(StringPool.BLANK);
        serviceTransaction.setSuspendDate(null);
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
    }


    /**
     * Retrieves a list of service transactions for services that have not been cancelled
     * for a subscriber. This method is important for understanding the active service
     * portfolio of a subscriber and ensuring that only active services are considered for
     * billing and service delivery.
     *
     * @param subscriberIndex The index of the subscriber to retrieve non-cancelled
     *            services for.
     * @param planIndex The index of the plan to filter the non-cancelled services.
     * @return A list of ServicesTransactions for non-cancelled services.
     * @throws PortalException If there is a portal-related exception.
     * @throws SystemException If there is an issue accessing the system's data.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getSubscriberNonCancelServices(long subscriberIndex, long planIndex) throws PortalException, SystemException
    {
        return getServiceTransactionsOfSubscriberNotequal(subscriberIndex, planIndex, ServiceState.CANCELLED.getIntValue());
    }


    /**
     * Retrieves a list of service transactions for services that are currently suspended
     * for a subscriber. This method is vital for managing subscriber services that may be
     * temporarily inactive due to various reasons, such as non-payment or service
     * migration.
     *
     * @param subscriberIndex The index of the subscriber to retrieve suspended services
     *            for.
     * @param planIndex The index of the plan to filter the suspended services.
     * @return A list of ServicesTransactions for suspended services.
     * @throws PortalException If there is a portal-related exception.
     * @throws SystemException If there is an issue accessing the system's data.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getSubscriberSuspendedServices(long subscriberIndex, long planIndex) throws PortalException, SystemException
    {
        return getServiceTransactionsOfSubscriber(subscriberIndex, planIndex, ServiceState.SUSPENDED.getIntValue());
    }


    /**
     * Retrieves a list of service transactions representing services that have been
     * cancelled for a given subscriber. This method is used to audit and manage service
     * cancellations, ensuring that subscribers are not billed for services they have
     * elected to discontinue.
     *
     * @param subscriberIndex The index of the subscriber to retrieve cancelled services
     *            for.
     * @param planIndex The index of the plan to filter the cancelled services.
     * @return A list of ServicesTransactions corresponding to cancelled services.
     * @throws PortalException If there is a portal-related exception.
     * @throws SystemException If there is an issue accessing the system's data.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getSubscriberCancelServices(long subscriberIndex, long planIndex) throws PortalException, SystemException
    {
        return getServiceTransactionsOfSubscriber(subscriberIndex, planIndex, ServiceState.CANCELLED.getIntValue());
    }


    /**
     * Checks whether a subscriber has a specific service with a particular service
     * option. This method is useful for validating a subscriber's service enrollment and
     * eligibility for certain operations or promotions based on their service portfolio.
     *
     * @param subscriber The subscriber to check for service enrollment.
     * @param serviceIndex The index of the service to check against.
     * @param serviceOptionIndex The index of the service option to check against.
     * @param dateStamp The date stamp to consider for the service enrollment check.
     * @return true if the subscriber has the service and service option; false otherwise.
     * @throws SystemException If there is an issue accessing the system's data.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public boolean isSubscriberHaveThisService(Subscriber subscriber, int serviceIndex, int serviceOptionIndex, Date dateStamp) throws SystemException
    {
        DynamicQuery serviceTransactionQuery = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(RestrictionsFactoryUtil.eq("serviceIndex", serviceIndex))
                .add(RestrictionsFactoryUtil.eq("userIndex", subscriber.getSubscriberIndex())).add(RestrictionsFactoryUtil.gt("endDate", dateStamp))
                .add(RestrictionsFactoryUtil.ne("state", ServiceState.CANCELLED.getIntValue()))
                .add(RestrictionsFactoryUtil.eq("planIndex", subscriber.getProductIndex()));
        List<ServicesTransactions> serviceTransctionList = (List) ServicesTransactionsLocalServiceUtil.dynamicQuery(serviceTransactionQuery);
        logger.debug("Service Transaction List : " + serviceTransctionList.isEmpty());
        if (serviceTransctionList.isEmpty())
        {
            return false;
        }
        else
        {
            return true;
        }
    }


    /**
     * Retrieves transactions for a subscriber that have the same service but different
     * service options. This method is used to identify transactions within the same
     * service category but with variations in the options they include, which may affect
     * billing or service delivery.
     *
     * @param subscriber The subscriber for whom the transactions are to be retrieved.
     * @param serviceIndex The index of the service to match transactions against.
     * @param serviceOptionIndex The index of the service option to differentiate
     *            transactions.
     * @param dateStamp The date stamp to filter transactions that occurred on or after
     *            this date.
     * @param subscriptionIdentifierIndex The index of the subscription identifier to
     *            narrow down the search.
     * @return A list of ServicesTransactions that meet the criteria.
     * @throws SystemException If there is an issue accessing the system's data.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<ServicesTransactions> getTransactionWithSameServiceAndDifferentServiceOption(Subscriber subscriber, int serviceIndex,
            int serviceOptionIndex, Date dateStamp, long subscriptionIdentifierIndex) throws SystemException
    {
        DynamicQuery serviceTransactionQuery = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(RestrictionsFactoryUtil.eq("serviceIndex", serviceIndex))
                .add(RestrictionsFactoryUtil.eq("userIndex", subscriber.getSubscriberIndex())).add(RestrictionsFactoryUtil.gt("endDate", dateStamp))
                .add(RestrictionsFactoryUtil.ne("state", ServiceState.CANCELLED.getIntValue()))
                .add(RestrictionsFactoryUtil.ne("serviceOptionIndex", serviceOptionIndex))
                .add(RestrictionsFactoryUtil.eq("subscriptionIdentifierIndex", subscriptionIdentifierIndex))
                .add(RestrictionsFactoryUtil.eq("planIndex", subscriber.getProductIndex()));
        List<ServicesTransactions> serviceTransctionList = (List) ServicesTransactionsLocalServiceUtil.dynamicQuery(serviceTransactionQuery);
        logger.debug("Service Transaction List : " + serviceTransctionList.isEmpty());
        return serviceTransctionList;
    }


    /**
     * Obtains a set of allowed service identifier names that can be used to filter
     * service transactions. This method provides a way to retrieve all valid identifiers
     * which can be used in various transaction-related operations and validations.
     *
     * @return A Set of strings containing the names of allowed service identifiers.
     *
     * @AIGeneratedComment.
     */
    public Set<String> getAllowedServiceIdentifiers()
    {
        return ServiceParametersLocalServiceUtil.getSubscriptionIdentifierParameterNameSet();
    }


    /**
     * Fetches a list of service transactions based on a specific service identifier name
     * and value. This method is typically used for targeted retrieval of transaction
     * records associated with a particular service attribute, such as a subscription ID
     * or user identifier.
     *
     * @param serviceIdentifierName The name of the service identifier to filter
     *            transactions.
     * @param serviceIdentifierValue The corresponding value of the service identifier for
     *            filtering.
     * @return A list of ServicesTransactions filtered by the given service identifier.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> fetchServiceTrasnactionUsingServiceIdentifier(String serviceIdentifierName, String serviceIdentifierValue)
            throws SystemException
    {
        SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                .getSubscriptionIdentifierByIdentifierKeyAndValue(serviceIdentifierName, serviceIdentifierValue);
        Integer[] txnStates = {0, 5, 3, 6};
        DynamicQuery queryForTransaction = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("subscriptionIdentifierIndex").eq(subscriptionIdentifier.getSubscriptionIdentifierIndex()))
                .add(PropertyFactoryUtil.forName("state").in(txnStates));
        List ServiceTxnList = ServicesTransactionsLocalServiceUtil.dynamicQuery(queryForTransaction);
        //
        return ServiceTxnList;
    }


    /**
     * Retrieves a list of all service transactions that match the given service
     * identifier name and value. This method is useful for obtaining a comprehensive list
     * of transactions across all services that share a common identifier, such as a
     * customer ID or account number.
     *
     * @param serviceIdentifierName The name of the service identifier to match against.
     * @param serviceIdentifierValue The value of the service identifier to match against.
     * @return A list of ServicesTransactions that match the specified service identifier
     *         criteria.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> fetchAllServiceTrasnactionUsingServiceIdentifier(String serviceIdentifierName, String serviceIdentifierValue)
            throws SystemException
    {
        DynamicQuery queryForsubscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("identifierKey").eq(serviceIdentifierName))
                .add(PropertyFactoryUtil.forName("identifierValue").eq(serviceIdentifierValue));
        List<SubscriptionIdentifier> subscriptionIdentifierServiceTxnList = (List) SubscriptionIdentifierLocalServiceUtil
                .dynamicQuery(queryForsubscriptionIdentifier);
        Integer[] txnStates = {0, 5, 3, 6};
        DynamicQuery queryForTransaction = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("subscriptionIdentifierIndex")
                        .in(subscriptionIdentifierServiceTxnList.stream().map(p -> p.getSubscriptionIdentifierIndex()).collect(Collectors.toList())))
                .add(PropertyFactoryUtil.forName("state").in(txnStates));
        return (List) ServicesTransactionsLocalServiceUtil.dynamicQuery(queryForTransaction);
    }


    /**
     * Fetches service transactions that are compulsory based on a specific service
     * identifier. This method is used to enforce mandatory services by identifying them
     * through unique service identifiers.
     *
     * @param serviceIdentifierName The name of the service identifier to use for fetching
     *            transactions.
     * @param serviceIdentifierValue The value of the service identifier to match against
     *            service transactions.
     * @return A list of compulsory ServicesTransactions that match the given identifier
     *         name and value.
     * @throws SystemException If a system error occurs during the fetch process.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> fetchCompulsoryServiceTrasnactionUsingServiceIdentifier(String serviceIdentifierName,
            String serviceIdentifierValue) throws SystemException
    {
        List<ServicesTransactions> retunCompulsoryService = new ArrayList<ServicesTransactions>();
        //
        List<ServicesTransactions> serviceTransactionList = fetchServiceTrasnactionUsingServiceIdentifier(serviceIdentifierName,
                serviceIdentifierValue);
        for (ServicesTransactions servicesTransactions : serviceTransactionList)
        {
            try
            {
                ServiceOptions fetchServiceOption = servicesTransactions.fetchServiceOption();
                if (fetchServiceOption.getPurchaseOption() == 0)
                {
                    retunCompulsoryService.add(servicesTransactions);
                }
            }
            catch (PortalException e)
            {
                throw new SystemException(e.getMessage());
            }
        }
        return retunCompulsoryService;
    }


    /**
     * Retrieves a map of service identifiers for a given subscriber. This method is used
     * to obtain service-related identifiers that are unique to the subscriber, which may
     * be required for processing.
     *
     * @param subscriber The subscriber whose service identifiers are to be retrieved.
     * @return A map where keys are identifier names and values are the corresponding
     *         identifier values for the subscriber.
     * @throws PortalException If an issue occurs within the portal framework.
     * @throws SystemException If a system error occurs during retrieval.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getServiceIdentifiers(Subscriber subscriber) throws PortalException, SystemException
    {
        Map<String, String> serviceIdentifiers = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
        Map<String, String> subscriptionIdentifierKeyValueMap = SubscriptionIdentifierLocalServiceUtil
                .fetchUnqiueSubscriptionIdentifierKeyValueMap(subscriber.getSubscriberIndex());
        for (String parameterIdentifier : getAllowedServiceIdentifiers())
        {
            Set<String> transactionValues = new HashSet<String>();
            Set<Entry<String, String>> entrySet = subscriptionIdentifierKeyValueMap.entrySet();
            for (Entry<String, String> entry : entrySet)
            {
                if (entry.getKey().toLowerCase().contains(parameterIdentifier))
                {
                    transactionValues.add(entry.getValue());
                }
            }
            if (!transactionValues.isEmpty())
            {
                serviceIdentifiers.put(parameterIdentifier, StringUtils.join(transactionValues, StringPool.COMMA));
            }
        }
        return serviceIdentifiers;
    }


    /**
     * Validates the provisioning of a service based on predefined loyalty program
     * parameters. This method checks the eligibility of the subscriber for a particular
     * service option according to the input parameters.
     *
     * @param subscriber The subscriber whose service is being validated.
     * @param serviceOption The service option to be validated against the subscriber's
     *            eligibility.
     * @param inputParameters A map containing key-value pairs of parameters required for
     *            validation.
     *
     * @AIGeneratedComment.
     */
    public void validatePLPService(Subscriber subscriber, ServiceOptions serviceOption, Map<String, String> inputParameters)
            throws PortalException, SystemException, AlepoRollBackException
    {
        if (serviceOption.fetchService().getServiceType() == 1)
        {
            String PLPMEMBER = inputParameters.get("PLPMEMBER");
            if (inputParameters.containsKey("PLPMEMBER") && StringUtils.isNotEmpty(PLPMEMBER))
            {
                String plpDuplicateQuery = SqlQueriesUtil.getInstance().getQuery("SUBSCRIBER.PLP_MEMBERS.CHECK_DUPLICATE");
                plpDuplicateQuery = plpDuplicateQuery.replace("${USER_ID}", "'" + subscriber.getSubscriberId() + "'");
                plpDuplicateQuery = plpDuplicateQuery.replace("${PLP_MEMBER}", "'" + PLPMEMBER + "'");
                List<Object> queryResultSet = CustomQueryLocalServiceUtil.queryResultSet(plpDuplicateQuery, 1);
                logger.debug("PlpDuplicateQuery ResultSet :" + queryResultSet.size());
                if (!queryResultSet.isEmpty())
                {
                    throw new AlepoRollBackException("DUPLICATE_PLP_FOR_SUBSCRIBER", PLPMEMBER);
                }
            }
        }
    }


    /**
     * Retrieves a specific service transaction for a subscriber based on the subscriber
     * index and service index. This method is used to fetch a particular service
     * transaction in scenarios where the exact service is known.
     *
     * @param subscriberIndex The index of the subscriber whose service transaction is to
     *            be retrieved.
     * @param serviceIndex The index of the service associated with the transaction.
     * @return The ServicesTransactions object corresponding to the specified indices.
     *
     * @AIGeneratedComment.
     */
    public ServicesTransactions getServiceTransactionsBySubscriberAndService(long subscriberIndex, int serviceIndex)
            throws SystemException, NoSuchServicesTransactionsException
    {
        return servicesTransactionsPersistence.findBySubscriberIndexAndServiceIndex(subscriberIndex, serviceIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Processes the deposit amount for a service transaction, applying any deposit
     * waivers. Throws exceptions if the processing fails due to system issues or rollback
     * conditions.
     *
     * @param serviceTransaction The service transaction for which the deposit amount is
     *            to be processed.
     * @param serviceOptions The service options that may influence the deposit
     *            processing.
     * @param depositWaiverAmount The amount of deposit to be waived, if applicable.
     * @param contractIndex The index of the contract under which the service transaction
     *            falls.
     * @throws SystemException If a system error occurs during processing.
     * @throws AlepoRollBackException If conditions require the transaction to be rolled
     *             back.
     *
     * @AIGeneratedComment.
     */
    public void processServiceDepositAmount(ServicesTransactions serviceTransaction, ServiceOptions serviceOptions, String depositWaiverAmount,
            long contractIndex) throws SystemException, AlepoRollBackException
    {
        try
        {
            // Check if deposit waiver amount is empty or blank
            if (StringUtils.isEmpty(depositWaiverAmount) || StringUtils.isBlank(depositWaiverAmount))
            {
                logger.debug("Deposit waiver amount is empty or blank.");
                return;
            }
            JSONArray depositWaiverFeeArray = new JSONArray(depositWaiverAmount);
            logger.info("Processing deposit waiver amount: " + depositWaiverFeeArray.toString());
            // Iterate through each waiver fee in the array
            for (int waiverFeeIndex = 0; waiverFeeIndex < depositWaiverFeeArray.length(); waiverFeeIndex++)
            {
                JSONObject waiverFee = depositWaiverFeeArray.getJSONObject(waiverFeeIndex);
                float depositFee = 0f;
                float waiverAmount = GetterUtil.getFloat(currencyFormat.format(waiverFee.getDouble("feeAmount")));
                if (contractIndex == 0)
                {
                    // Fetch the deposit fees mentioned in the service option
                    ServiceOptionsFees serviceOptionDepositFee = ServiceOptionsFeesLocalServiceUtil
                            .findByServiceOptionAndFeeType(serviceOptions.getServiceOptionIndex(), waiverFee.getLong("feeTypeIndex"));
                    if (serviceOptionDepositFee != null)
                    {
                        logger.debug("Processing Service Deposit Amount: " + serviceOptionDepositFee.getFeeAmount());
                        logger.debug("Processing Service Waiver Deposit Amount: " + waiverAmount);
                        depositFee = GetterUtil.getFloat(currencyFormat.format(serviceOptionDepositFee.getFeeAmount()));
                    }
                }
                else
                {
                    // Fetch contract-specific deposit fees
                    ServiceOptionContractFees contractDepositFee = ServiceOptionContractFeesLocalServiceUtil.findByContractSpecificFee(
                            serviceOptions.getServiceOptionIndex(),
                            FeesTypeLocalServiceUtil.getFeesType(waiverFee.getLong("feeTypeIndex")).getGlCode(), contractIndex);
                    if (contractDepositFee != null)
                    {
                        logger.debug("Processing Service contract Deposit Amount: " + contractDepositFee.getFeeAmount());
                        logger.debug("Processing Service contract Waiver Deposit Amount: " + waiverAmount);
                        depositFee = GetterUtil.getFloat(currencyFormat.format(contractDepositFee.getFeeAmount()));
                    }
                }
                // Check if waiver fee exceeds the actual deposit fee
                if (waiverAmount > depositFee)
                {
                    logger.error("Fee amount exceeds the actual deposit fee for waiver: " + waiverFee);
                    throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_AMOUNT_CANNOT_EXCEED_THE_ACTUAL_DEPOSIT_FEE);
                }
            }
            // Set deposit waiver amount in the service transaction
            serviceTransaction.setDepositWaiverAmount(depositWaiverAmount);
        }
        catch (JSONException | PortalException e)
        {
            logger.error("Exception occurred during processing waiver for deposit: " + e.getMessage());
        }
    }


    /**
     * Processes the setup fee for a service transaction, applying any applicable waivers.
     * Throws exceptions if the processing fails due to system issues or rollback
     * conditions.
     *
     * @param serviceTransaction The service transaction for which the setup fee is to be
     *            processed.
     * @param serviceOptions The service options that may influence the setup fee
     *            processing.
     * @param setUpFeeWaiverAmount The amount of setup fee to be waived, if applicable.
     * @param contractIndex The index of the contract under which the service transaction
     *            falls.
     * @throws SystemException If a system error occurs during processing.
     * @throws AlepoRollBackException If conditions require the transaction to be rolled
     *             back.
     *
     * @AIGeneratedComment.
     */
    public void processServiceSetupFeeAmount(ServicesTransactions serviceTransaction, ServiceOptions serviceOptions, String setUpFeeWaiverAmount,
            long contractIndex) throws SystemException, AlepoRollBackException
    {
        try
        {
            // Check if setup fee waiver amount is empty or blank
            if (StringUtils.isEmpty(setUpFeeWaiverAmount) || StringUtils.isBlank(setUpFeeWaiverAmount))
            {
                logger.debug("SetUp waiver amount is empty or blank.");
                return;
            }
            JSONArray setUpWaiverFeeArray = new JSONArray(setUpFeeWaiverAmount);
            logger.info("Processing setUp waiver amount: " + setUpWaiverFeeArray.toString());
            // Iterate through each waiver fee in the array
            for (int waiverFeeIndex = 0; waiverFeeIndex < setUpWaiverFeeArray.length(); waiverFeeIndex++)
            {
                JSONObject waiverFee = setUpWaiverFeeArray.getJSONObject(waiverFeeIndex);
                float setupFee = 0f;
                float waiverAmount = GetterUtil.getFloat(currencyFormat.format(waiverFee.getDouble("feeAmount")));
                if (contractIndex == 0)
                {
                    // Fetch the setup fees mentioned in the service option
                    ServiceOptionsFees serviceOptionSetupFee = ServiceOptionsFeesLocalServiceUtil
                            .findByServiceOptionAndFeeType(serviceOptions.getServiceOptionIndex(), waiverFee.getLong("feeTypeIndex"));
                    if (serviceOptionSetupFee != null)
                    {
                        logger.debug("Processing Service Setup Fee Amount :" + serviceOptionSetupFee.getFeeAmount());
                        logger.debug("Processing Service Waiver Setup Fee Amount :" + waiverAmount);
                        setupFee = new Double(serviceOptionSetupFee.getFeeAmount()).floatValue();
                    }
                }
                else
                {
                    // Fetch contract-specific setup fees
                    ServiceOptionContractFees contractSetupFee = ServiceOptionContractFeesLocalServiceUtil.findByContractSpecificFee(
                            serviceOptions.getServiceOptionIndex(),
                            FeesTypeLocalServiceUtil.getFeesType(waiverFee.getLong("feeTypeIndex")).getGlCode(), contractIndex);
                    if (contractSetupFee != null)
                    {
                        logger.debug("Processing Service contract Setup Fee Amount :" + contractSetupFee.getFeeAmount());
                        logger.debug("Processing Service contract Waiver Setup Fee Amount :" + waiverAmount);
                        setupFee = GetterUtil.getFloat(currencyFormat.format(contractSetupFee.getFeeAmount()));
                    }
                }
                // Check if waiver fee exceeds the actual setup fee
                if (waiverAmount > setupFee)
                {
                    logger.error("Fee amount exceeds the actual setup fee for waiver: " + waiverFee);
                    throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_AMOUNT_CANNOT_EXCEED_THE_ACTUAL_SETUP_FEE);
                }
            }
            // Set setup fee waiver amount in the service transaction
            serviceTransaction.setSetupFeeWaiverAmount(setUpFeeWaiverAmount);
        }
        catch (JSONException | PortalException e)
        {
            logger.error("Exception occurred during processing waiver for setup fee: " + e.getMessage());
        }
    }


    /**
     * Retrieves all service transactions associated with a given subscriber index. This
     * method is useful for obtaining the full list of services that a subscriber is
     * using.
     *
     * @param subscriberIndex The index of the subscriber whose service transactions are
     *            to be fetched.
     * @return A list of ServicesTransactions associated with the specified subscriber
     *         index.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getServiceTransactionsBySubscriberIndex(long subscriberIndex)
            throws SystemException, NoSuchServicesTransactionsException
    {
        return servicesTransactionsPersistence.findBySubscriberIndex(subscriberIndex, CompanyThreadLocal.getCompanyId());
    }


    /**
     * Activates a specific service transaction for a given subscriber. This method is
     * typically used to enable services that have been previously set up or resumed from
     * a frozen state.
     *
     * @param serviceTransaction The service transaction to be activated.
     * @param subscriber The subscriber for whom the service transaction is to be
     *            activated.
     *
     * @AIGeneratedComment.
     */
    public void activatServiceTransaction(ServicesTransactions serviceTransaction, Subscriber subscriber)
            throws PortalException, SystemException, AlepoRollBackException
    {
        ServicesTransactions oldServiceTransaction = (ServicesTransactions) serviceTransaction.clone();
        serviceTransaction = ServicesTransactionsUpdateHistoryLocalServiceUtil.createServicesTransactionsUpdateHistory(oldServiceTransaction);
        // TODO - In Case of handling of start on first connect policy from OMS
        if (!subscriber.fetchBillingPolicy().isStartOnFirstConnect())
        {
            serviceTransaction.setState(ServiceState.ACTIVE.getIntValue());
        }
        logger.info("service state changed to active");
        serviceTransaction.setStartDate(ContextHelperUtil.getContextDate());
        serviceTransaction.reSetTokens();
        if (subscriber.getType() == SubscriberType.NON_CYCLIC)
        {
            serviceTransaction = setEndDate(serviceTransaction, serviceTransaction.fetchServiceOption(), subscriber);
        }
        else
        {
            serviceTransaction = setEndDateWithTimeTruncate(serviceTransaction);
        }
        serviceTransaction.setServiceActivationDate(ContextHelperUtil.getContextDate());
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
        logger.info("updated serviceTransactions:: " + serviceTransaction.toString());
    }


    /**
     * Retrieves a list of frozen service transactions for a specific subscriber and
     * product.
     *
     * @param subscriberIndex The index of the subscriber whose frozen service
     *            transactions are to be retrieved.
     * @param productIndex The index of the product associated with the service
     *            transactions.
     * @return A list of ServicesTransactions that are currently frozen for the given
     *         subscriber and product.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public List<ServicesTransactions> getFreezeServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        DynamicQuery queryForRefreshTransaction = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("planIndex").eq(productIndex))
                .add(PropertyFactoryUtil.forName("state").eq(ServiceState.FREEZE.getIntValue()));
        List freezeServiceTxnList = ServicesTransactionsLocalServiceUtil.dynamicQuery(queryForRefreshTransaction);
        return (List<ServicesTransactions>) freezeServiceTxnList;
    }


    /**
     * Temporarily suspends a service transaction for a specified interval period. If the
     * extendValidity flag is set to true, the service validity is extended by the
     * interval period.
     *
     * @param serviceTransactionObj The service transaction object to be frozen.
     * @param intervalPeriod The period in milliseconds for which the service is to be
     *            suspended.
     * @param extendValidity A boolean flag indicating whether to extend the service's
     *            validity period.
     *
     * @AIGeneratedComment.
     */
    public void freezeService(ServicesTransactions serviceTransactionObj, long intervalPeriod, boolean extendValidity)
            throws SystemException, PortalException, AlepoRollBackException
    {
        ServicesTransactions serviceTransaction = ServicesTransactionsUpdateHistoryLocalServiceUtil
                .createServicesTransactionsUpdateHistory(serviceTransactionObj);
        serviceTransaction.setState(ServiceState.FREEZE.getIntValue());
        serviceTransaction.setBarringStatus(BARRED);
        if (extendValidity)
        {
            logger.info("Service transaction index " + serviceTransaction.getServiceTransactionIndex() + " has been Freeze for " + intervalPeriod
                    + " days");
            setEndDateWithInterval(serviceTransaction, intervalPeriod, "Credit", "Days");
        }
        else
        {
            ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
            logger.info(serviceTransaction.getServiceTransactionIndex() + " this service transaction has been Freeze state and barred.");
        }
    }


    /**
     * Unfreezes a service transaction and optionally extends its validity period. This
     * method is used to reactivate a previously frozen service, with the option to extend
     * the service's validity based on the interval period provided.
     *
     * @param serviceTransactionObj The ServicesTransactions object representing the
     *            service to unfreeze.
     * @param intervalPeriod The period in milliseconds by which to extend the service's
     *            validity, if applicable.
     * @param extendValidity A boolean indicating whether to extend the service's validity
     *            period.
     *
     * @AIGeneratedComment.
     */
    public void unFreezeService(ServicesTransactions serviceTransactionObj, long intervalPeriod, boolean extendValidity)
            throws SystemException, PortalException, AlepoRollBackException
    {
        ServicesTransactions serviceTransaction = ServicesTransactionsUpdateHistoryLocalServiceUtil
                .createServicesTransactionsUpdateHistory(serviceTransactionObj);
        serviceTransaction.setState(ServiceState.ACTIVE.getIntValue());
        serviceTransaction.setBarringStatus(UNBARRED);
        if (extendValidity)
        {
            logger.info("Service transaction index " + serviceTransaction.getServiceTransactionIndex() + " is in Active state with " + intervalPeriod
                    + " interval days");
            setEndDateWithInterval(serviceTransactionObj, intervalPeriod, "Debit", "Days");
        }
        else
        {
            ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
            logger.info(serviceTransaction.getServiceTransactionIndex() + " this service transaction is in Active state.");
        }
    }


    /**
     * Retrieves a list of service transactions associated with a specific subscription
     * identifier index. This method is used to gather all service transactions linked to
     * a particular subscription identifier, regardless of their state.
     *
     * @param subscriptionIdentifierIndex The index of the subscription identifier for
     *            which to retrieve transactions.
     * @return A list of ServicesTransactions associated with the given subscription
     *         identifier index.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getServiceTransactionsBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex)
            throws SystemException, NoSuchServicesTransactionsException
    {
        return servicesTransactionsPersistence.findBySubscriptionIdentifierIndex(subscriptionIdentifierIndex, ServiceState.CANCELLED.getIntValue(),
                CompanyThreadLocal.getCompanyId());
    }


    /**
     * Retrieves a list of service transactions for a given subscription identifier index
     * and transaction state. This method filters service transactions based on the
     * subscription identifier and a specific state (e.g., active, suspended).
     *
     * @param subscriptionIdentifierIndex The index of the subscription identifier to
     *            filter by.
     * @param state The state of the service transactions to retrieve.
     * @return A list of ServicesTransactions matching the specified criteria.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getServiceTransactionsBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state)
            throws SystemException
    {
        return servicesTransactionsPersistence.findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state,
                CompanyThreadLocal.getCompanyId());
    }


    /**
     * Fetches the inventory type parameters in JSON format for a given service
     * transaction index. This method is used to serialize the parameters associated with
     * a specific inventory type into a JSON string.
     *
     * @param serviceTransactionIndex The index of the service transaction for which to
     *            fetch parameters.
     * @return A JSON string representing the inventory type parameters.
     *
     * @AIGeneratedComment.
     */
    public String fetchParameterInventoryTypeJSON(long serviceTransactionIndex)
    {
        try
        {
            ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
            ServiceOptions serviceOption = serviceTransaction.fetchServiceOption();
            Map<String, ServiceParameters> allServiceParameter = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOption);
            StringBuffer inventoryTypeJSONBuffer = new StringBuffer();
            for (Map.Entry<String, ServiceParameters> param : allServiceParameter.entrySet())
            {
                ServiceParameters serviceParameter = param.getValue();
                if (serviceParameter.getInventoryTypeIndex() != 0 || serviceParameter.isServiceIdentifier())
                {
                    String inventoryTypeName = StringPool.BLANK;
                    if (serviceParameter.getInventoryTypeIndex() != 0)
                    {
                        InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType((long) serviceParameter.getInventoryTypeIndex());
                        inventoryTypeName = inventoryType.getInventoryTypeName();
                    }
                    inventoryTypeJSONBuffer.append(StringPool.COMMA);
                    inventoryTypeJSONBuffer.append(StringPool.OPEN_CURLY_BRACE);
                    //
                    inventoryTypeJSONBuffer.append(StringPool.APOSTROPHE + "InventoryType" + StringPool.APOSTROPHE);
                    inventoryTypeJSONBuffer.append(StringPool.COLON);
                    inventoryTypeJSONBuffer.append(StringPool.APOSTROPHE + inventoryTypeName + StringPool.APOSTROPHE);
                    inventoryTypeJSONBuffer.append(StringPool.COMMA);
                    //
                    inventoryTypeJSONBuffer.append(StringPool.APOSTROPHE + "ParameterName" + StringPool.APOSTROPHE);
                    inventoryTypeJSONBuffer.append(StringPool.COLON);
                    inventoryTypeJSONBuffer.append(StringPool.APOSTROPHE + serviceParameter.getParameterName() + StringPool.APOSTROPHE);
                    inventoryTypeJSONBuffer.append(StringPool.COMMA);
                    //
                    inventoryTypeJSONBuffer.append(StringPool.APOSTROPHE + "IsServiceIdentifier" + StringPool.APOSTROPHE);
                    inventoryTypeJSONBuffer.append(StringPool.COLON);
                    inventoryTypeJSONBuffer.append(StringPool.APOSTROPHE + serviceParameter.isServiceIdentifier() + StringPool.APOSTROPHE);
                    //
                    inventoryTypeJSONBuffer.append(StringPool.CLOSE_CURLY_BRACE);
                }
            }
            if (inventoryTypeJSONBuffer.length() > 0)
            {
                inventoryTypeJSONBuffer.deleteCharAt(0);
            }
            String inventoryTypeJSON = String.valueOf(StringPool.OPEN_BRACKET + inventoryTypeJSONBuffer.toString() + StringPool.CLOSE_BRACKET);
            logger.debug("inventoryTypeJSONBuffer for serviceTransactionIndex " + serviceTransactionIndex + " is " + inventoryTypeJSON);
            return inventoryTypeJSON;
        }
        catch (PortalException | SystemException e)
        {
            return StringPool.BLANK;
        }
    }


    /**
     * Retrieves a set of subscription tokens associated with a given subscriber. This
     * method is used to obtain all tokens that represent the subscriber's current
     * subscriptions.
     *
     * @param subscriber The Subscriber object for whom to retrieve subscription tokens.
     * @return A set of strings representing the subscriber's subscription tokens.
     *
     * @AIGeneratedComment.
     */
    public Set<String> getSubscriptionToken(Subscriber subscriber)
    {
        Set<String> stringJoiner = new HashSet<String>();
        List<ServicesTransactions> serviceTransactions;
        try
        {
            serviceTransactions = ServicesTransactionsLocalServiceUtil.getSubscriberNonCancelServices(subscriber.getSubscriberIndex(),
                    subscriber.getProductIndex());
            for (ServicesTransactions serviceTransaction : serviceTransactions)
            {
                Services services = ServicesLocalServiceUtil.getServices((long) serviceTransaction.getServiceIndex());
                if (StringUtils.isNotBlank(services.getSubscriptionType()))
                {
                    stringJoiner.add(services.getSubscriptionType());
                }
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.error(e.getMessage());
        }
        return stringJoiner;
    }


    /**
     * Approves a service transaction and applies the service options to the subscriber's
     * account. This method is used to finalize the approval process for a service
     * transaction, updating the subscriber's services as specified by the service
     * options.
     *
     * @param serviceTransaction The ServicesTransactions object to approve.
     * @param serviceOption The ServiceOptions to apply to the transaction.
     * @param subscriber The Subscriber associated with the transaction.
     * @throws SystemException If a system-level error occurs.
     * @throws PortalException If a portal-related error occurs.
     * @throws AlepoRollBackException If the transaction needs to be rolled back due to an
     *             error.
     * @return The updated ServicesTransactions object after approval.
     *
     * @AIGeneratedComment.
     */
    public ServicesTransactions approveServiceTransaction(ServicesTransactions serviceTransaction, ServiceOptions serviceOption,
            Subscriber subscriber) throws SystemException, PortalException, AlepoRollBackException
    {
        logger.info("before:" + serviceTransaction.getState());
        if (serviceTransaction.getState() != ServiceState.BLOCKED.getIntValue() && serviceTransaction.getState() != ServiceState.FREEZE.getIntValue())
        {
            serviceTransaction.setState(ServiceState.ACTIVE.getIntValue());
            serviceTransaction.setBarringStatus(UNBARRED);
        }
        if (serviceTransaction.fetchService().isExternalActivationRequired() || subscriber.fetchBillingPolicy().isStartOnFirstConnect())
        {
            serviceTransaction.setState(ServiceState.PENDING.getIntValue());
        }
        // SER-4890:SE - cancelNotActivatedService Services are getting billed
        if (!serviceTransaction.fetchService().isExternalActivationRequired())
        {
            serviceTransaction.setServiceActivationDate(ContextHelperUtil.getContextDate());
            serviceTransaction.setStartDate(ContextHelperUtil.getContextDate());
        }
        logger.info("after set state:" + serviceTransaction.getState());
        serviceTransaction.reSetTokens();
        serviceTransaction.setPlanIndex(subscriber.getProductIndex());
        serviceTransaction = setEndDate(serviceTransaction, serviceOption, subscriber);
        if (subscriber.getType() != SubscriberType.NON_CYCLIC)
        {
            serviceTransaction = setEndDateWithTimeTruncate(serviceTransaction);
        }
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
        return serviceTransaction;
    }


    /**
     * Initiates the services associated with a transaction when a subscriber connects for
     * the first time. This method is typically called to activate services when a new
     * subscriber initially connects to the network.
     *
     * @param serviceTransaction The ServicesTransactions object representing the services
     *            to start.
     * @param subscriber The Subscriber object representing the subscriber initiating the
     *            connection.
     *
     * @AIGeneratedComment.
     */
    public void startOnFirstConnect(ServicesTransactions serviceTransaction, Subscriber subscriber)
            throws PortalException, SystemException, AlepoRollBackException
    {
        ServicesTransactions oldServiceTransaction = (ServicesTransactions) serviceTransaction.clone();
        ServicesTransactionsUpdateHistoryLocalServiceUtil.createServicesTransactionsUpdateHistory(oldServiceTransaction);
        serviceTransaction.setState(ServiceState.ACTIVE.getIntValue());
        logger.info("service state changed to active");
        serviceTransaction.setServiceActivationDate(ContextHelperUtil.getContextDate());
        serviceTransaction.setStartDate(ContextHelperUtil.getContextDate());
        serviceTransaction.reSetTokens();
        serviceTransaction = setEndDate(serviceTransaction, serviceTransaction.fetchServiceOption(), subscriber);
        if (subscriber.getType() != SubscriberType.NON_CYCLIC)
        {
            serviceTransaction = setEndDateWithTimeTruncate(serviceTransaction);
        }
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
        logger.info("updated serviceTransactions:: " + serviceTransaction.toString());
    }


    /**
     * Updates the end date in priority tokens associated with a given
     * ServicesTransactions object. This method ensures that the priority tokens reflect
     * the correct end date as per the latest updates in the service transaction.
     *
     * @param serviceTxn The ServicesTransactions object containing the priority tokens to
     *            update.
     * @throws PortalException If there is an issue with the portal's internal operations.
     * @throws SystemException If there is a system-level error preventing the update.
     *
     * @AIGeneratedComment.
     */
    public void updateEndateInPriorityTokens(ServicesTransactions serviceTxn) throws PortalException, SystemException
    {
        if (StringUtils.isBlank(serviceTxn.getPriorityTokens()))
        {
            return;
        }
        String serviceName = serviceTxn.fetchService().getServiceName();
        BigInteger endDate = new BigInteger(String.valueOf(serviceTxn.getEndDate().getTime() / 1000));
        logger.info("updating enddate in prioritytokens JSON :" + endDate);
        try
        {
            JSONObject prTokenJson = new JSONObject(serviceTxn.getPriorityTokens());
            Iterator<String> chargeLableKeys = prTokenJson.keys();
            while (chargeLableKeys.hasNext())
            {
                JSONObject servicesJSONobj = prTokenJson.getJSONObject(chargeLableKeys.next()).getJSONObject(serviceName);
                servicesJSONobj.put("Validity", endDate);
            }
            serviceTxn.setPriorityTokens(prTokenJson.toString());
        }
        catch (JSONException e)
        {
            logger.debug(e.getMessage());
        }
    }


    /**
     * Retrieves a list of active and expired service transactions for a given subscriber
     * and product. This method is used to obtain a comprehensive list of all service
     * transactions, including those that are currently active and those that have
     * expired.
     *
     * @param subscriberIndex The index of the subscriber for whom to retrieve
     *            transactions.
     * @param productIndex The index of the product associated with the transactions.
     * @return A list of ServicesTransactions representing active and expired transactions
     *         for the specified subscriber and product.
     *
     * @AIGeneratedComment.
     */
    public List<ServicesTransactions> getActiveAndExpiredServiceTransactions(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        Date currentDate = AjaxHelper.convertDateIntoAlepoDateFormat(new Date());
        DynamicQuery activeTransaction = ServicesTransactionsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("planIndex").eq(productIndex))
                .add(RestrictionsFactoryUtil.or(PropertyFactoryUtil.forName("state").eq(ServiceState.ACTIVE.getIntValue()),
                        PropertyFactoryUtil.forName("state").eq(ServiceState.EXPIRED.getIntValue())));
        //
        List activeServiceTxnList = ServicesTransactionsLocalServiceUtil.dynamicQuery(activeTransaction);
        return (List<ServicesTransactions>) activeServiceTxnList;
    }


    /**
     * Compares the given ServicesTransactions object with the original transaction data.
     * This method is used to identify differences between the current state of a
     * transaction and its original state. It returns a map where each key represents a
     * field name and the associated value is the Result of comparison.
     *
     * @param servicesTransactions The ServicesTransactions object to compare with the
     *            original.
     * @return A map of field names to Result objects, indicating the differences.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Result> compareWithOriginal(ServicesTransactions servicesTransactions)
    {
        Map<String, Result> compareResult = new TreeMap<String, Result>();
        Session session = null;
        try
        {
            session = subscriberPersistence.openSession();
            BaseModelComparator<ServicesTransactions> comparator = new BaseModelComparator<>();
            compareResult = comparator.compareWithOriginal(session, servicesTransactions);
        }
        catch (Exception e)
        {
            logger.error("Error occurred  !" + e.getMessage());
        }
        finally
        {
            subscriberPersistence.closeSession(session);
        }
        return compareResult;
    }


    /**
     * Retrieves the value of a specific service parameter for a subscriber by searching
     * their active services.
     *
     * This method iterates through the subscriber's active service transactions, checks
     * for a parameter with the given name, and returns the value from the first
     * transaction where it is found.
     *
     * @param subscriber The subscriber object.
     * @param parameterName The name of the parameter to retrieve (e.g., "MSISDN").
     * @return The parameter value as a String, or null if not found.
     */
    public String getServiceParameterValue(Subscriber subscriber, String parameterName)
    {
        try
        {
            List<ServicesTransactions> activeTransactions = getActiveServiceTransactionsOfSubscriber(subscriber.getSubscriberIndex(),
                    subscriber.getProductIndex());
            for (ServicesTransactions transaction : activeTransactions)
            {
                ServiceParameters serviceParameter = ServiceParametersLocalServiceUtil.findParameterServiceAndServiceOptions(
                        parameterName, transaction.getServiceIndex(), transaction.getServiceOptionIndex());

                if (serviceParameter != null && StringUtils.isNotEmpty(serviceParameter.getServiceTransactionColumn()))
                {
                    String parameterColumnName = serviceParameter.getServiceTransactionColumn();
                    Object value = UIHelper.getValue(transaction, parameterColumnName);

                    if (value instanceof String && StringUtils.isNotEmpty((String) value))
                    {
                        logger.info("Found value for parameter '" + parameterName + "': " + value);
                        return (String) value; // Return the first one found
                    }
                }
            }
        } catch (PortalException | SystemException e)
        {
            logger.error("Error fetching service parameter '" + parameterName + "' for subscriber "
                    + subscriber.getSubscriberId() + ": " + e.getMessage());
        }

        logger.warn("Service parameter '" + parameterName + "' not found for subscriber " + subscriber.getSubscriberId());
        return null; // Parameter not found
    }
}
