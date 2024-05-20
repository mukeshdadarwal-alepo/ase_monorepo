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
 * The implementation of the services transactions local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see ServicesTransactionsLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.ServicesTransactions", service = AopService.class)
public class ServicesTransactionsLocalServiceImpl extends ServicesTransactionsLocalServiceBaseImpl
{

    /** The logger. */
    private static final Log logger = LogFactoryUtil.getLog(ServicesTransactionsLocalServiceImpl.class);
    /** The Constant BARRED. */
    private static final int BARRED = 1;
    /** The Constant UNBARRED. */
    private static final int UNBARRED = 0;
    private static boolean isDeriveFlagChecked = false;
    private static Map<String, Method> servicesTransactionsImplMethodMap = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
    private static Map<String, Method> subscriberImplGetMethodMap = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
    private static Map<String, Method> subscriberDetailsImplGetMethodMap = new TreeMap<String, Method>(String.CASE_INSENSITIVE_ORDER);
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
     * This method persist the service transaction to database.
     * 
     * @param subscriber the subscriber
     * @param serviceOption the service option
     * @param inputDataParam the input data param
     * @return the services transactions
     * @throws SystemException the system exception
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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


    private void setRenewalOptions(ServicesTransactions serviceTransaction, ServiceOptions serviceOption)
    {
        if (serviceOption.getExpiresAfterCycles() > 0)
        {
            serviceTransaction.setRenewalOptions(RenewalOptions.EXPIRES_AFTER_N_CYCLE.getIntValue());
        }
        else if (serviceOption.isPerpetual())
        {
            serviceTransaction.setRenewalOptions(RenewalOptions.PERPETUAL.getIntValue());
        }
        else if (serviceOption.getValidityDays() > 0 || serviceOption.getValidityHours() > 0)
        {
            serviceTransaction.setRenewalOptions(RenewalOptions.FIX_VALIDITY.getIntValue());
        }
        else if (serviceOption.isAutoRenew() && serviceOption.getRecurringFeeCycle() == 1)
        {
            serviceTransaction.setRenewalOptions(RenewalOptions.AUTO_RENEW_EVERY_CYCLE.getIntValue());
        }
        else if (serviceOption.isAutoRenew() && serviceOption.getRecurringFeeCycle() > 1)
        {
            serviceTransaction.setRenewalOptions(RenewalOptions.RENEW_FOR_RECURRING_CYCLE_MORE_THAN_ONE.getIntValue());
        }
        logger.info("RenewalOption set to :" + serviceTransaction.getRenewalOptions());
    }


    /**
     * validates required tokens of the service option with the service tokens of services
     * transactions
     * 
     * @param subscriber
     * @param serviceOption
     * @throws AlepoRollBackException
     * @throws SystemException
     * @throws PortalException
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
     * this fetches service tokens of subscriber from services transactions which are not
     * in pending state
     * 
     * @param subscriber
     * @param serviceOption
     * @return service tokens
     * @throws SystemException
     * @throws PortalException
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
     * Following are the criteria to Remove disallowed tokens from subscriber's token 1.
     * The fixed validity services which is active but its expiration date is reached 2.
     * service option which is about to purchase has disallowed tokens.3.services options
     * should not be auto renew
     * 
     * @param serviceOption
     * @param usertokens
     * @return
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
     * Remove expired service token and returns remaining tokens from subscribersToken
     * 
     * @param serviceOptionsDisallowedTokens
     * @param allExpiredDisallowedTokens
     * @param subscriberTokens
     * @return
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
     * Returns the token array.
     * 
     * @param tokens the tokens
     * @return the tokens array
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
     * Sets the service transaction end date.
     * 
     * @param servicesTransaction the services transaction
     * @param serviceOption the service option
     * @param subscriber the subscriber
     * @return the services transactions
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * @param subscriber
     * @param serviceOption
     * @param serviceEndDate
     * @param servicetxn
     * @throws SystemException
     * @throws PortalException
     * @throws AlepoRollBackException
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
     * @param subscriber
     * @return
     * @throws PortalException
     * @throws SystemException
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
     * @param endDate
     * @param servicesTransaction
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    private void setEndDate(Date endDate, ServicesTransactions servicesTransaction) throws PortalException, SystemException, AlepoRollBackException
    {
        servicesTransaction.setEndDate(endDate);
        // if service get expire in batch billing
        String operationCode = DelegateHandlerThreadLocal.getThreadObect().getContext().getOperationCode();
        boolean extendValidity = operationCode.equalsIgnoreCase(PipelineOperationsConstants.EXTENDVALIDITY) ? true : false;
        int state = servicesTransaction.getState();
        /*
         * On Recharge (Physical voucher / offer), Extend validity will be invoked for
         * 'Expired / Partial Suspend / Suspended' service.
         */
        if (state == 5 || (extendValidity && (state == 3 || state == 6)))
        {
            if (endDate.after(ContextHelperUtil.getContextDate()))
            {
                servicesTransaction.setBarringStatus(UNBARRED);
                servicesTransaction.setState(0);
                servicesTransaction.reSetTokens();
            }
        }
        /**
         * SER-6976 Prepaid service - Validity of rate-cutter (base) service in
         * priority-token column (under subscriptions table) is not updated, when refill
         * is performed.
         **/
        if (extendValidity && servicesTransaction.fetchService().getServiceType() == 3)
        {
            updateEndateInPriorityTokens(servicesTransaction);
        }
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(servicesTransaction);
    }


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
     * Sets the expiry date for the subscriber.
     * 
     * @param subscriber the subscriber
     * @param serviceOption the service option
     * @param serviceEndDate the service end date
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws NumberFormatException the number format exception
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
     * Maps the service parameters with service transaction column based on the values
     * stored in it.
     * 
     * @param servicesTransaction the services transaction
     * @param inputDataParam the input data param
     * @param serviceOption the service option
     * @param subscriber the subscriber
     * @throws SystemException the system exception
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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
                }
            }
        }
        return identifierChanged;
    }


    /**
     * Maps the service parameters with service transaction column based on the values
     * stored in it.
     * 
     * @param servicesTransaction the services transaction
     * @param inputDataParam the input data param
     * @param serviceOption the service option
     * @param subscriber the subscriber
     * @throws SystemException the system exception
     * @throws NumberFormatException the number format exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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
            inputData = InventoryRepositoryLocalServiceUtil.procesBoundelInventory(defaultValue, subscriber.getSubscriberIndex());
            // Handle dependent inventory allocation for bundled items when the main
            // inventory is not yet allocated
            if (StringUtils.isEmpty(inputData))
            {
                String[] boundledInventory = defaultValue.replace("<", "").replace(">", "").split(":");
                if (boundledInventory.length > 2 && inputDataParam.containsKey(boundledInventory[1]))
                {
                    InventoryRepository inventoryRepository = InventoryRepositoryLocalServiceUtil
                            .getInventoryRepository(inputDataParam.get(boundledInventory[1]));
                    inputData = (String) UIHelper.getValue(inventoryRepository, boundledInventory[2]);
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
     * Processes the token parameters.
     * 
     * @param servicesTransaction the services transaction
     * @param serviceParameter the service parameter
     * @param extranalProcessing the extranal processing
     * @param inputData the input data
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException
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
     * Processes the inventory.
     * 
     * @param inventoryTypeIndex the inventory type index
     * @param servicesTransaction the services transaction
     * @param subscriber the subscriber
     * @param inputData the input data
     * @throws NumberFormatException the number format exception
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
     */
    private void processInventory(ServiceParameters parameter, ServicesTransactions servicesTransaction, Subscriber subscriber,
            SubscriberDetail subscriberDetail, String inputData)
            throws NumberFormatException, SystemException, PortalException, AlepoRollBackException
    {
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
     * @param subscriberDetail
     * @param inventoryItem
     * @throws NoSuchInventoryRepositoryException
     * @throws SystemException
     * @throws AlepoRollBackException
     */
    private void verifyInventoryOwnedByAffiliate(SubscriberDetail subscriberDetail, String inventoryItem)
            throws NoSuchInventoryRepositoryException, SystemException, AlepoRollBackException
    {
        DelegateContext ctx = DelegateHandlerThreadLocal.getThreadObect().getContext();
        if (ctx != null && PipelineOperationsConstants.ADDSUBSCRIBER.equalsIgnoreCase(ctx.getOperationCode()))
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
     * Sets the parameter value in column.
     * 
     * @param inputData the input data
     * @param storeValueIn the store value in
     * @param subscriber the subscriber
     * @param servicesTransaction the services transaction
     * @param parameterName
     * @throws AlepoRollBackException the alepo roll back exception
     */
    public void setParameterValueInColumn(String inputData, String storeValueIn, ServicesTransactions servicesTransaction)
            throws AlepoRollBackException
    {
        String[] values = storeValueIn.split("\\.");
        String tableName = values[0];
        String columnName = values[1];
        if (columnName != null && columnName.toUpperCase().startsWith("INPUTDATA"))
        {
            logger.info("service parameter value :" + inputData + " mapped with : " + storeValueIn);
            storeParameterValue(inputData, columnName, tableName, servicesTransaction);
        }
    }


    /**
     * 
     * 
     * @param inputData
     * @param columnName
     * @param tableName
     * @param servicesTransaction
     * @throws AlepoRollBackException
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
     * Returns the existing inventory repository associated with the service transaction.
     * Returns null, if no inventory is associated with the service transaction.
     * 
     * @param inventoryTypeIndex the inventory type index
     * @param subscriberTransactions the subscriber transactions
     * @return the existing inventory
     * @throws NumberFormatException the number format exception
     * @throws SystemException the system exception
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ServicesTransactionsLocalService#
     * updateServiceTransaction (long, java.util.Map)
     */
    public void updateServiceTransaction(long serviceTransactionIndex, Map<String, String> inputDataParam, Subscriber subscriber,
            SubscriberDetail subscriberDetail) throws PortalException, SystemException, AlepoRollBackException
    {
        updateServiceTransaction(serviceTransactionIndex, inputDataParam, subscriber, subscriberDetail, true);
    }


    /**
     * @param serviceTransactionIndex
     * @param inputDataParam
     * @param subscriber
     * @param subscriberDetail
     * @throws PortalException
     * @throws SystemException
     * @throws AlepoRollBackException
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
     * Updates the old service transaction object to support roll back services.
     * 
     * @param servicesTransactions
     * @return
     * @throws SystemException
     */
    public ServicesTransactions rollBackServicesTransactions(ServicesTransactions servicesTransactions) throws SystemException
    {
        return super.updateServicesTransactions(servicesTransactions);
    }


    /**
     * Returns the list of service transactions of a Un approved subscriber.
     * 
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of active service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Returns the list of active service transactions of a subscriber.
     * 
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of active service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Returns drive account validity for blocked,freeze and cancel service transactions
     * of a subscriber.
     * 
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return is Exist drive Account validity of subscriber service
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Returns the list of active service transactions of a subscriber which are not fixed
     * validity services.
     * 
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of active service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Returns the list of block service transactions of a subscriber.
     * 
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of active service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Returns the list of expired service transactions of a subscriber.
     * 
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of expire service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public List<ServicesTransactions> getExpiredServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex)
            throws PortalException, SystemException
    {
        List<ServicesTransactions> servicesTransactionList = this.servicesTransactionsPersistence.findByExpierServicesTransactions(subscriberIndex,
                productIndex, new Date());
        return servicesTransactionList;
    }


    /**
     * Returns the list of service transactions for a subscriber based on the parameters
     * passed.
     * 
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @param state the state
     * @return list of suspended service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    private List<ServicesTransactions> getServiceTransactionsOfSubscriber(Long subscriberIndex, long productIndex, int state)
            throws PortalException, SystemException
    {
        List<ServicesTransactions> servicesTransactionList = this.servicesTransactionsPersistence.findByServicesTransactions(subscriberIndex,
                productIndex, state);
        return servicesTransactionList;
    }


    /**
     * Returns the list of service transactions for a subscriber based on the parameter
     * passed.
     * 
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @param state the state
     * @return list of suspended service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Returns the list of service transactions for a subscriber not equal to the
     * parameters passed.
     * 
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @param state the state
     * @return list of cancel service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    private List<ServicesTransactions> getServiceTransactionsOfSubscriberNotequal(Long subscriberIndex, long productIndex, int state)
            throws PortalException, SystemException
    {
        List<ServicesTransactions> servicesTransactionList = this.servicesTransactionsPersistence
                .findByServicesTransactionsStateNotEqual(subscriberIndex, productIndex, state);
        return servicesTransactionList;
    }


    /**
     * Returns the list of active service transactions of a subscriber via service index.
     * 
     * @param subscriberIndex the subscriber index
     * @param planIndex the plan index
     * @param serviceIndex the service index
     * @return Active service transactions
     * @throws SystemException the system exception
     */
    public List<ServicesTransactions> getActiveServiceTansactionsByServiceIndex(Long subscriberIndex, long planIndex, int serviceIndex)
            throws SystemException
    {
        return this.servicesTransactionsPersistence.findByServiceIndexAndUserIndexAndState(subscriberIndex, serviceIndex, planIndex,
                ServiceState.CANCELLED.getIntValue());
    }


    /**
     * Returns the list of service transactions based on service option index and
     * subscriber index.
     * 
     * @param subscriberIndex the subscriber index
     * @param serviceOptionIndex the service option index
     * @param notEqualState the not equal state
     * @return Active service transactions
     * @throws SystemException the system exception
     */
    public List<ServicesTransactions> getServicesTransactions(Long subscriberIndex, int serviceOptionIndex, int notEqualState) throws SystemException
    {
        return this.servicesTransactionsPersistence.findByByServiceOptionIndex(subscriberIndex, serviceOptionIndex, notEqualState);
    }


    /**
     * Cancels the service transactions of a subscriber.
     * 
     * @param serviceTransaction the service transaction
     * @param subscriber the subscriber
     * @param option the option
     * @param requestDateTime the request date time
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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
        /**
         * SER-2593 : Multicycle billing: In real time events, CRM setting up the end date
         * of multicycle services in ServicesTransactions.
         */
        if (subscriber.isPrepaid() && !serviceTransaction.fetchServiceOption().isPerpetual())
        {
            logger.info("Prepaid subscriber , so setting enddate of the service : " + serviceTransaction.getServiceTransactionIndex());
            serviceTransaction.setEndDate(requestDateTime);
        }
        serviceTransaction.setState(ServiceState.CANCELLED.getIntValue());
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
    }


    /**
     * cancelServiceTransaction method copied to skip setting endDate as billing will
     * handle it.
     * 
     * @param serviceTransactionObj
     * @param subscriber
     * @param option
     * @param requestDateTime
     * @throws SystemException
     * @throws PortalException
     * @throws AlepoRollBackException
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
     * Resets the service parameters.
     * 
     * @param serviceTransaction the service transaction
     * @param serviceOption the service option
     * @param subscriber the subscriber
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     * @throws PortalException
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


    private boolean CheckForPLPServiceType(ServiceOptions serviceOption) throws PortalException, SystemException
    {
        Services service = ServicesLocalServiceUtil.getServices((long) serviceOption.getServiceIndex());
        if (service.getServiceType() == 1)
        {
            return true;
        }
        return false;
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.ServicesTransactionsLocalService#purchaseService(
     * com.alepo.product.ase.model.Subscriber, com.alepo.product.ase.model.ServiceOptions,
     * java.util.Map)
     */
    public ServicesTransactions purchaseService(Subscriber subscriber, SubscriberDetail subscriberDetail, ServiceOptions serviceOption,
            Map<String, String> inputDataParam) throws Exception
    {
        // ServiceOptionsLocalServiceUtil.validateServices(serviceOption, subscriber);
        return addServicesTransactions(subscriber, subscriberDetail, serviceOption, inputDataParam, null);
    }


    /**
     * Checks and releases the inventory associated with the service transaction object.
     * 
     * @param serviceTransaction the service transaction
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
                    " SELECT SERVICETRANSACTIONINDEX,USERINDEX FROM SERVICESTRANSACTIONS WHERE USERINDEX = " + subscriberIndex + " AND (");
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ServicesTransactionsLocalService#
     * getServiceTransactionFromDB(com.alepo.product.ase.model.ServicesTransactions)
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
     * Returns the service transaction of a subscriber based on subscriber index, service
     * index and service option index.
     * 
     * @param subscriberIndex the subscriber index
     * @param serviceIndex the service index
     * @param serviceOptionIndex the service option index
     * @return the service transactions
     * @throws SystemException the system exception
     */
    public List<ServicesTransactions> getServiceTransactions(long subscriberIndex, int serviceIndex, int serviceOptionIndex) throws SystemException
    {
        return this.servicesTransactionsPersistence.findByServiceAndServiceOption(subscriberIndex, serviceIndex, serviceOptionIndex);
    }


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
     * Returns the list of services that belongs to a specific product and subscriber and
     * that are not in cancelled state. It also filters the list of service transactions
     * which belongs to a specific service option.
     * 
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @param serviceOptions the service options
     * @return the service to cancel
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Cancels the service and retrieves the list of services for a subscriber.
     * 
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return the services to cancel
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public List<ServicesTransactions> getServicesToCancel(long subscriberIndex, long productIndex) throws PortalException, SystemException
    {
        List<ServicesTransactions> services = getServiceTransactionsOfSubscriberNotequal(subscriberIndex, (int) productIndex,
                ServiceState.CANCELLED.getIntValue());
        return services;
    }


    /**
     * Allows the subscriber to purchase a service from the available services.
     * 
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @param serviceOptions the service options
     * @return the service to purchase
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.ServicesTransactionsLocalService#getServiceToRenew
     * (long, long, java.util.List)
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
     * Returns the renewed service transaction object.
     * 
     * @param serviceTransaction the service transaction
     * @param serviceOption the service option
     * @param subscriber the subscriber
     * @return the services transactions
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Service end date the time stamp in all operation should be set in consistent
     * format. Service end date Time is truncate i.e. time will be set as 00:00:00
     * 
     * @param serviceTransaction
     * @return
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
     * Adjusts the validity of a service.
     * 
     * @param subscriber the subscriber
     * @param transactionType the transaction type
     * @param durationOption the duration option
     * @param duration the duration
     * @return the list
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * @param serviceIdentifierName
     * @param serviceIdentifierValue
     * @return List of all service transaction with the given identifier
     * @throws SystemException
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
     * @param serviceIdentifierName
     * @param serviceIdentifierValue
     * @return
     * @throws SystemException
     */
    private ServicesTransactions fetchTxnForExtendValidity(String serviceIdentifierName, String serviceIdentifierValue) throws SystemException
    {
        // Following method changed for getting all services
        List<ServicesTransactions> serviceTransactionsActiveAndExpire = fetchServiceTrasnactionUsingServiceIdentifier(serviceIdentifierName,
                serviceIdentifierValue);
        /**
         * Getting service with max validity
         */
        Comparator<ServicesTransactions> dateComparator = Comparator.comparing(ServicesTransactions::getEndDate);
        /*
         * fetch txn with max enddate based on driveAccountValidity true
         *
         */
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
     * Returns the maximum service end date.
     * 
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @param serviceIndexes the service indexes
     * @return the max service date
     * @throws SystemException the system exception
     * @throws ParseException the parse exception
     * @throws java.text.ParseException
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ServicesTransactionsLocalService#
     * unSuspendSubscriberServices(com.alepo.product.ase.model.Subscriber)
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ServicesTransactionsLocalService#
     * unSuspendSubscriberServices(com.alepo.product.ase.model.Subscriber)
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
     * UnSuspend Individual Services.
     * 
     * @param serviceTransaction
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ServicesTransactionsLocalService#
     * suspendSubscriberService (com.alepo.product.ase.model.Subscriber)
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ServicesTransactionsLocalService#
     * suspendSubscriberService (com.alepo.product.ase.model.Subscriber)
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
     * Suspend individual services
     * 
     * @param serviceTransaction
     */
    public void suspendService(ServicesTransactions serviceTransaction, Date suspendDate) throws PortalException, SystemException
    {
        serviceTransaction.setState(ServiceState.SUSPENDED.getIntValue());
        serviceTransaction.setSuspendDate(suspendDate);
        serviceTransaction.setBarringStatus(BARRED);
        ServicesTransactionsLocalServiceUtil.updateServicesTransactions(serviceTransaction);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ServicesTransactionsLocalService#
     * getServiceTransactions (long)
     */
    public List<ServicesTransactions> getServiceTransactions(long serviceIndex) throws SystemException
    {
        return this.servicesTransactionsPersistence.findByServiceTransactionFromServiceIndex((int) serviceIndex);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ServicesTransactionsLocalService#
     * getServiceTransactions (long, long)
     */
    public List<ServicesTransactions> getServiceTransactions(long serviceIndex, long serviceOptionIndex) throws SystemException
    {
        return this.servicesTransactionsPersistence.findByServiceTransactionFromServiceOptionIndex((int) serviceIndex, (int) serviceOptionIndex);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ServicesTransactionsLocalService#
     * getServiceIndexForSelectInv(java.lang.String,
     * com.alepo.product.ase.model.ServicesTransactions)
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


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.product.ase.service.ServicesTransactionsLocalService#getServiceOptions
     * (com.alepo.product.ase.model.Subscriber)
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ServicesTransactionsLocalService#
     * validateIfServiceEligibleToCancel(com.alepo.product.ase.model.
     * ServicesTransactions, java.util.Date)
     */
    public void validateIfServiceEligibleToCancel(ServicesTransactions servicesTransactions, Date currentDate)
            throws AlepoRollBackException, PortalException, SystemException
    {
        ServiceOptions serviceOptions = servicesTransactions.fetchServiceOption();
        validateIfCompulsoryService(serviceOptions);
        validateIfAllowedToCancel(serviceOptions, servicesTransactions.getStartDate(), currentDate);
    }


    /**
     * Validates the service option and allows to cancel a service.
     * 
     * @param serviceOptions the service options
     * @param startDate the start date
     * @param currentDate the current date
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Validates the service option and restricts to cancel a compulsory service.
     * 
     * @param serviceOptions the service options
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Sets the service transaction to expire state and bar the services.
     * 
     * @param serviceTransaction the service transaction
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Returns the list of active services of a subscriber.
     * 
     * @param subscriberIndex the subscriber index
     * @param planIndex the plan index
     * @return the subscriber non cancel services
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public List<ServicesTransactions> getSubscriberNonCancelServices(long subscriberIndex, long planIndex) throws PortalException, SystemException
    {
        return getServiceTransactionsOfSubscriberNotequal(subscriberIndex, planIndex, ServiceState.CANCELLED.getIntValue());
    }


    /**
     * Returns the list of suspended services of a subscriber.
     * 
     * @param subscriberIndex the subscriber index
     * @param planIndex the plan index
     * @return the subscriber suspended services
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public List<ServicesTransactions> getSubscriberSuspendedServices(long subscriberIndex, long planIndex) throws PortalException, SystemException
    {
        return getServiceTransactionsOfSubscriber(subscriberIndex, planIndex, ServiceState.SUSPENDED.getIntValue());
    }


    /**
     * Returns the list of cancelled services of a subscriber.
     * 
     * @param subscriberIndex the subscriber index
     * @param planIndex the plan index
     * @return the subscriber cancel services
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    public List<ServicesTransactions> getSubscriberCancelServices(long subscriberIndex, long planIndex) throws PortalException, SystemException
    {
        return getServiceTransactionsOfSubscriber(subscriberIndex, planIndex, ServiceState.CANCELLED.getIntValue());
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ServicesTransactionsLocalService#
     * isSubscriberHaveThisService(com.alepo.product.ase.model.Subscriber, int, int,
     * java.util.Date)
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


    public Set<String> getAllowedServiceIdentifiers()
    {
        return ServiceParametersLocalServiceUtil.getSubscriptionIdentifierParameterNameSet();
    }


    /**
     * @param serviceIdentifierName
     * @param serviceIdentifierValue
     * @return
     * @throws SystemException
     * 
     *             This method is used to fetch 'Active / Expired / Partial Suspended /
     *             Suspended' services.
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
     * @param serviceIdentifierName
     * @param serviceIdentifierValue
     * @return
     * @throws SystemException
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
     * The method validate if the PLP
     */
    public void validatePLPService(Subscriber subscriber, ServiceOptions serviceOption, Map<String, String> inputParameters)
            throws PortalException, SystemException, AlepoRollBackException
    {
        if (serviceOption.fetchService().getServiceType() == 1)
        {
            String PLPMEMBER = inputParameters.get("PLPMEMBER");
            if (inputParameters.containsKey("PLPMEMBER") && StringUtils.isNotEmpty(PLPMEMBER))
            {
                String plpDuplicateQuery = "select p.* from users u,subscriptions sb,PLPMembers p where u.userIndex=sb.subscriberId "
                        + " and sb.SUBSCRIPTIONINDEX=p.SUBSCRIPTIONINDEX and u.userid='" + subscriber.getSubscriberId() + "' and p.PLPMEMBER='"
                        + PLPMEMBER + "'";
                List<Object> queryResultSet = CustomQueryLocalServiceUtil.queryResultSet(plpDuplicateQuery, 1);
                logger.debug("PlpDuplicateQuery ResultSet :" + queryResultSet.size());
                if (!queryResultSet.isEmpty())
                {
                    throw new AlepoRollBackException("DUPLICATE_PLP_FOR_SUBSCRIBER", PLPMEMBER);
                }
            }
        }
    }


    public ServicesTransactions getServiceTransactionsBySubscriberAndService(long subscriberIndex, int serviceIndex)
            throws SystemException, NoSuchServicesTransactionsException
    {
        return servicesTransactionsPersistence.findBySubscriberIndexAndServiceIndex(subscriberIndex, serviceIndex);
    }


    /**
     * Processes deposit waiver amount for service transactions.
     *
     * @param serviceTransaction The service transaction object to be processed.
     * @param serviceOptions The associated service options.
     * @param depositWaiverAmount The deposit waiver amount as a String.
     * @param contractIndex The contract index associated with the user.
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo roll back exception
     * 
     *             This method validates and compares the waiver amount against the actual
     *             deposit fees, setting the deposit waiver amount within the service
     *             transaction if valid.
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
     * Processes setup fee waiver amount for service transactions.
     *
     * @param serviceTransaction The service transaction object to be processed.
     * @param serviceOptions The associated service options.
     * @param setUpFeeWaiverAmount The setup fee waiver amount as a String.
     * @param contractIndex The contract index associated with the user.
     * @throws SystemException the system exception
     * @throws AlepoRollBackException the alepo rollback exception
     * 
     *             This method validates and compares the waiver amount against the actual
     *             setup fees, setting the setup fee waiver amount within the service
     *             transaction if valid.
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


    /*
     * It retrieves All Service Transaction by subscriber Index
     */
    public List<ServicesTransactions> getServiceTransactionsBySubscriberIndex(long subscriberIndex)
            throws SystemException, NoSuchServicesTransactionsException
    {
        return servicesTransactionsPersistence.findBySubscriberIndex(subscriberIndex);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.product.ase.service.ServicesTransactionsLocalService#
     * updateServiceTransaction (long, java.util.Map)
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
     * Returns the list of freeze service transactions of a subscriber.
     * 
     * @param subscriberIndex the subscriber index
     * @param productIndex the product index
     * @return list of active service transaction of subscriber
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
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
     * Sets the service transaction to freeze state and bar the services.
     * 
     * @param serviceTransaction the service transaction
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * Sets the service transaction to freeze state and bar the services.
     * 
     * @param serviceTransaction the service transaction
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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


    public List<ServicesTransactions> getServiceTransactionsBySubscriptionIdentifierIndex(long subscriptionIdentifierIndex)
            throws SystemException, NoSuchServicesTransactionsException
    {
        return servicesTransactionsPersistence.findBySubscriptionIdentifierIndex(subscriptionIdentifierIndex, ServiceState.CANCELLED.getIntValue());
    }


    public List<ServicesTransactions> getServiceTransactionsBySubscriptionIdentifierIndexAndState(long subscriptionIdentifierIndex, int state)
            throws SystemException
    {
        return servicesTransactionsPersistence.findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state);
    }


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
                    /**
                     * {
                     * {'InventoryType':'DNNumber','ParameterName':'DNNumber','IsServiceIdentifier':'true'},
                     * {'InventoryType':'','ParameterName':'DNNumber','IsServiceIdentifier':'true'},
                     * {'InventoryType':'LEN','ParameterName':'LEN','IsServiceIdentifier':'false'},
                     * {'InventoryType':'','ParameterName':'LEN','IsServiceIdentifier':'false'}
                     * }
                     */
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
     * Provide all the subscriptions of the provided subscribers.
     * 
     * @param subscriber
     * @return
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
     * Returns the renewed service transaction object.
     * 
     * @param serviceTransaction the service transaction
     * @param serviceOption the service option
     * @param subscriber the subscriber
     * @return the services transactions
     * @throws SystemException the system exception
     * @throws PortalException the portal exception
     * @throws AlepoRollBackException the alepo roll back exception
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
     * updates service validity in priorityTokens JSON of servicesTransactions
     * 
     * @param serviceTxn
     * @throws PortalException
     * @throws SystemException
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
}