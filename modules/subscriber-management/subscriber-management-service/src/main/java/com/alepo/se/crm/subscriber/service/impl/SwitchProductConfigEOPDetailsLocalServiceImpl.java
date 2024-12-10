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

import com.alepo.se.crm.subscriber.service.base.SwitchProductConfigEOPDetailsLocalServiceBaseImpl;
import com.liferay.portal.aop.AopService;
import org.json.JSONArray;
import org.json.JSONObject;
import org.osgi.service.component.annotations.Component;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.apache.commons.lang.StringUtils;
import com.alepo.se.crm.subscriber.utils.MetaDataUtils;
import com.alepo.se.crm.pc.constants.FeesTypeGLCodeConstant;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException;
import com.alepo.se.crm.subscriber.exception.NoSuchSwitchProductConfigEOPDetailsException;
import com.alepo.se.crm.pc.model.ServiceOptionContractFees;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceOptionsFees;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails;
import com.alepo.se.crm.subscriber.model.impl.SubscriberDetailImpl;
import com.alepo.se.crm.subscriber.model.impl.SubscriberImpl;
import com.alepo.se.crm.subscriber.model.impl.SwitchProductConfigEOPDetailsImpl;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPDetailsLocalServiceUtil;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.base.SwitchProductConfigEOPDetailsLocalServiceBaseImpl;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.petra.string.StringPool;


/**
 * The implementation of the switch product config eop details local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPDetailsLocalService</code>
 * interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see SwitchProductConfigEOPDetailsLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.subscriber.model.SwitchProductConfigEOPDetails", service = AopService.class)
public class SwitchProductConfigEOPDetailsLocalServiceImpl extends SwitchProductConfigEOPDetailsLocalServiceBaseImpl
{
    /*
     * NOTE FOR DEVELOPERS:
     *
     * Never reference this class directly. Use
     * <code>com.alepo.se.crm.subscriber.service.SwitchProductConfigEOPDetailsLocalService
     * </code> via injection or a <code>org.osgi.util.tracker.ServiceTracker</code> or use
     * <code>com.alepo.se.crm.subscriber.service.
     * SwitchProductConfigEOPDetailsLocalServiceUtil</code>.
     */

    private static final Log LOGGER = LogFactoryUtil.getLog(SwitchProductConfigEOPDetailsLocalServiceImpl.class);
    private static final Map<String, Method> SWITCH_PRODUCT_CONFIG_EOP_DETAILS_METHODS = initializeSetterMethods(
            SwitchProductConfigEOPDetailsImpl.class);
    private static final Map<String, Method> SUBSCRIBER_GET_METHODS = initializeGetterMethods(SubscriberImpl.class);
    private static final Map<String, Method> SUBSCRIBER_DETAILS_GET_METHODS = initializeGetterMethods(SubscriberDetailImpl.class);


    private static Map<String, Method> initializeSetterMethods(Class<?> clazz)
    {
        try
        {
            Map<String, Method> methods = AjaxHelper.getSetterMethods(clazz);
            return methods;
        }
        catch (Exception e)
        {
            LOGGER.error("Failed to get setter methods for " + clazz.getSimpleName(), e);
            return new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        }
    }


    private static Map<String, Method> initializeGetterMethods(Class<?> clazz)
    {
        try
        {
            Map<String, Method> methods = AjaxHelper.getGetterMethods(clazz);
            return methods;
        }
        catch (Exception e)
        {
            LOGGER.error("Failed to get getter methods for " + clazz.getSimpleName(), e);
            return new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        }
    }


    @Override
    public SwitchProductConfigEOPDetails createSwitchProductConfigEOPDetails(Subscriber subscriber, SubscriberDetail subscriberDetail,
            ServiceOptions serviceOption, Map<String, String> inputDataParam, long servicesTransactionIndex)
            throws SystemException, PortalException, AlepoRollBackException
    {
        LOGGER.debug("Creating SwitchProductConfigEOPDetails for subscriber: " + subscriber.getSubscriberIndex() + ", serviceOption: "
                + serviceOption.getServiceOptionIndex() + ", servicesTransactionIndex: " + servicesTransactionIndex);
        SwitchProductConfigEOPDetails switchProduct = createSwitchProductConfigEOPDetails(
                CounterLocalServiceUtil.increment(SwitchProductConfigEOPDetails.class.getName()));
        populateSwitchProductDetails(switchProduct, subscriber, serviceOption, servicesTransactionIndex);
        mapServiceParameter(switchProduct, inputDataParam, serviceOption, subscriber, subscriberDetail, true, true);
        return switchProduct;
    }


    @Override
    public SwitchProductConfigEOPDetails createSwitchProductConfigEOPDetails(Subscriber subscriber, SubscriberDetail subscriberDetail,
            ServiceOptions serviceOption, Map<String, String> inputDataParam) throws SystemException, PortalException, AlepoRollBackException
    {
        LOGGER.debug("Creating SwitchProductConfigEOPDetails without servicesTransactionIndex");
        return createSwitchProductConfigEOPDetails(subscriber, subscriberDetail, serviceOption, inputDataParam, 0);
    }


    private void populateSwitchProductDetails(SwitchProductConfigEOPDetails switchProduct, Subscriber subscriber, ServiceOptions serviceOption,
            long servicesTransactionIndex) throws SystemException, PortalException, AlepoRollBackException
    {
        switchProduct.setUserIndex(subscriber.getSubscriberIndex());
        switchProduct.setServiceIndex(serviceOption.getServiceIndex());
        switchProduct.setState(ServiceState.ACTIVE.getIntValue());
        switchProduct.setServiceTransactionIndex(servicesTransactionIndex);
        switchProduct.setServiceOptionIndex((int) serviceOption.getServiceOptionIndex());
        switchProduct.setRenewalOptions(ServicesTransactionsLocalServiceUtil.determineRenewalOptionValue(serviceOption));
        switchProduct.updateTokens(serviceOption);
        LOGGER.debug("Populated SwitchProductConfigEOPDetails: " + switchProduct);
    }


    public void storeParameterValue(String inputData, String columnName, String tableName, SwitchProductConfigEOPDetails switchProductConfig)
            throws AlepoRollBackException
    {
        try
        {
            Object convertedValue = MetaDataUtils.convertToColumnType(inputData, columnName, tableName);
            Method setterMethod = SWITCH_PRODUCT_CONFIG_EOP_DETAILS_METHODS.get(columnName);
            setterMethod.invoke(switchProductConfig, convertedValue);
        }
        catch (Exception e)
        {
            LOGGER.error("Exception occurred", e);
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_FAIL_TO_STORE_VALUE, e);
        }
    }


    public void setParameterValueInColumn(String inputData, String storeValueIn, SwitchProductConfigEOPDetails switchProductConfig)
            throws AlepoRollBackException
    {
        String[] values = storeValueIn.split("\\.");
        String tableName = values[0];
        String columnName = values[1];
        if (columnName != null && columnName.toUpperCase().startsWith("INPUTDATA"))
        {
            storeParameterValue(inputData, columnName, tableName, switchProductConfig);
        }
        LOGGER.debug("Parameter value set in column. SwitchProductConfig: " + switchProductConfig);
    }


    private void mapServiceParameter(SwitchProductConfigEOPDetails switchProductConfig, Map<String, String> inputDataParam,
            ServiceOptions serviceOption, Subscriber subscriber, SubscriberDetail subscriberDetail, boolean isNewTransaction,
            boolean isDependentRequest) throws SystemException, PortalException, AlepoRollBackException
    {
        LOGGER.debug("Mapping service parameters. ServiceOption: " + serviceOption.getServiceOptionIndex() + ", IsNewTransaction: " + isNewTransaction
                + ", IsDependentRequest: " + isDependentRequest);
        Map<String, ServiceParameters> serviceParamMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOption);
        if (serviceParamMap == null)
        {
            LOGGER.fatal("No service parameters found for ServiceOption: " + serviceOption.getServiceOptionIndex());
            return;
        }
        inputDataParam = inputDataParam != null ? inputDataParam : Collections.emptyMap();
        for (Map.Entry<String, ServiceParameters> entry : serviceParamMap.entrySet())
        {
            String inputData = inputDataParam.getOrDefault(entry.getKey(), "");
            processServiceParameter(switchProductConfig, inputDataParam, subscriber, subscriberDetail, isNewTransaction, inputData, entry.getValue(),
                    isDependentRequest);
        }
        LOGGER.debug("Finished mapping service parameters. SwitchProductConfig: " + switchProductConfig);
    }


    private void processServiceParameter(SwitchProductConfigEOPDetails switchProductConfig, Map<String, String> inputDataParam, Subscriber subscriber,
            SubscriberDetail subscriberDetail, boolean isNewTransaction, String inputData, ServiceParameters serviceParameter,
            boolean isDependentRequest) throws NoSuchInventoryTypeException, SystemException, PortalException, AlepoRollBackException
    {
        inputData = processDefaultAndInventoryValues(inputData, serviceParameter, subscriber);
        if (StringUtils.isNotBlank(serviceParameter.getExternalProcessor()) && "CUGLIst".equalsIgnoreCase(serviceParameter.getExternalProcessor()))
        {
            LOGGER.debug("Processing token parameter for CUGList");
            processTokenParameter(switchProductConfig, serviceParameter, serviceParameter.getExternalProcessor(), inputData);
        }
        if (StringUtils.isNotEmpty(inputData) || isNewTransaction)
        {
            LOGGER.debug("Processing inventory, store value, and service identifier");
            processInventoryIfNeeded(serviceParameter, switchProductConfig, subscriber, subscriberDetail, inputData);
            processStoreValueIn(inputData, serviceParameter, switchProductConfig);
            processServiceIdentifier(inputData, serviceParameter, switchProductConfig, subscriber, subscriberDetail, isDependentRequest);
        }
    }


    private String processDefaultAndInventoryValues(String inputData, ServiceParameters serviceParameter, Subscriber subscriber)
            throws SystemException, PortalException
    {
        LOGGER.debug(
                "Processing default and inventory values. InputData: " + inputData + ", ServiceParameter: " + serviceParameter.getParameterName());
        String defaultValue = serviceParameter.getDefaultValue();
        if (StringUtils.isEmpty(inputData) && StringUtils.isNotEmpty(defaultValue))
        {
            if (defaultValue.startsWith("<INV"))
            {
                inputData = InventoryRepositoryLocalServiceUtil.procesBoundelInventory(defaultValue, subscriber.getSubscriberIndex());
            }
            else
            {
                inputData = defaultValue;
            }
        }
        return inputData;
    }


    private void processInventoryIfNeeded(ServiceParameters serviceParameter, SwitchProductConfigEOPDetails switchProductConfig,
            Subscriber subscriber, SubscriberDetail subscriberDetail, String inputData)
            throws SystemException, PortalException, AlepoRollBackException
    {
        LOGGER.debug("Processing inventory if needed. ServiceParameter: " + serviceParameter.getParameterName() + ", InputData: " + inputData);
        if ("inventorylist".equalsIgnoreCase(serviceParameter.getExternalProcessor()) && serviceParameter.getInventoryTypeIndex() != 0)
        {
            InventoryRepositoryLocalServiceUtil.allocateInventory(subscriber.getSubscriberIndex(), inputData, true);
        }
    }


    private void processStoreValueIn(String inputData, ServiceParameters serviceParameter, SwitchProductConfigEOPDetails switchProductConfig)
            throws SystemException, PortalException, AlepoRollBackException
    {
        String storeValueIn = serviceParameter.getStoreValueIn();
        if (StringUtils.isNotEmpty(storeValueIn) && StringUtils.isNotEmpty(inputData))
        {
            if ("PackageList".equalsIgnoreCase(serviceParameter.getExternalProcessor()))
            {
                inputData = createMultipleServiceTransaction(inputData, switchProductConfig, serviceParameter);
            }
            else
            {
                setParameterValueInColumn(inputData, storeValueIn, switchProductConfig);
            }
        }
    }


    private void processServiceIdentifier(String inputData, ServiceParameters serviceParameter, SwitchProductConfigEOPDetails switchProductConfig,
            Subscriber subscriber, SubscriberDetail subscriberDetail, boolean isDependentRequest)
            throws SystemException, PortalException, AlepoRollBackException
    {
        LOGGER.debug("Processing service identifier. InputData: " + inputData + ", ServiceParameter: " + serviceParameter.getParameterName());
        if (serviceParameter.isServiceIdentifier())
        {
            String storeValueIn = serviceParameter.getStoreValueIn();
            inputData = StringUtils.isEmpty(inputData)
                    ? getInputDataForSubscriptionIdentifier(storeValueIn, switchProductConfig, subscriber, subscriberDetail)
                    : inputData;
            SubscriptionIdentifierLocalServiceUtil.manageSubscriptionIdentifierEntity(serviceParameter, inputData, switchProductConfig,
                    isDependentRequest);
        }
        else
        {
            SubscriptionIdentifierLocalServiceUtil.manageSubscriptionIdentifierForAddon(serviceParameter, inputData, switchProductConfig);
        }
    }


    private String createMultipleServiceTransaction(String inputData, SwitchProductConfigEOPDetails switchProductConfig,
            ServiceParameters serviceParameter) throws SystemException, PortalException, AlepoRollBackException
    {
        String tokens = TagsAndTokensLocalServiceUtil.getTag(serviceParameter.getServiceIndex(), Services.class);
        if (tokens != null && tokens.toLowerCase().contains("alacarte"))
        {
            List<String> configuredChannels = Arrays.asList(inputData.split(","));
            if (configuredChannels.size() > 1)
            {
                String firstChannel = configuredChannels.get(0);
                for (int i = 1; i < configuredChannels.size(); i++)
                {
                    SwitchProductConfigEOPDetails configClone = switchProductConfig.deepClone();
                    configClone.setServiceTransactionIndex(CounterLocalServiceUtil.increment(ServicesTransactions.class.getName(), 1));
                    configClone.setItem(configuredChannels.get(i));
                    if (serviceParameter.isServiceIdentifier())
                    {
                        SubscriptionIdentifierLocalServiceUtil.manageSubscriptionIdentifierEntity(serviceParameter, configuredChannels.get(i),
                                configClone, true);
                    }
                    configClone = SwitchProductConfigEOPDetailsLocalServiceUtil.addSwitchProductConfigEOPDetails(configClone);
                    LOGGER.debug("Added new SwitchProductConfigEOPDetails: " + configClone.getPlanChangeRequestIndex());
                }
                inputData = firstChannel;
            }
        }
        switchProductConfig.setItem(inputData);
        return inputData;
    }


    private String getInputDataForSubscriptionIdentifier(String storeValueIn, SwitchProductConfigEOPDetails switchProductConfig,
            Subscriber subscriber, SubscriberDetail subscriberDetail) throws PortalException, SystemException
    {
        String[] values = storeValueIn.split("\\.");
        String tableName = values[0];
        String columnName = values[1];
        try
        {
            if ("SUBSCRIBER".equalsIgnoreCase(tableName))
            {
                Method pkMethod = SUBSCRIBER_GET_METHODS.get(columnName);
                Object value = pkMethod.invoke(subscriber);
                return String.valueOf(value);
            }
            else if ("SUBSCRIBERDETAIL".equalsIgnoreCase(tableName))
            {
                Method pkMethod = SUBSCRIBER_DETAILS_GET_METHODS.get(columnName);
                Object value = pkMethod.invoke(subscriberDetail);
                return String.valueOf(value);
            }
        }
        catch (Exception e)
        {
            LOGGER.error("Error getting input data for subscription identifier", e);
        }
        return StringPool.BLANK;
    }


    private void processTokenParameter(SwitchProductConfigEOPDetails switchProductConfig, ServiceParameters serviceParameter,
            String externalProcessing, String inputData) throws PortalException, SystemException, AlepoRollBackException
    {
        LOGGER.debug("Processing token parameter. ExternalProcessing: " + externalProcessing + ", InputData: " + inputData);
        String parameterTokenId = StringUtils.isNotEmpty(inputData) ? inputData : serviceParameter.getDefaultValue();
        if (StringUtils.isNotEmpty(parameterTokenId))
        {
            ServiceOptions serviceOption = ServiceOptionsLocalServiceUtil
                    .getServiceOptions(Long.valueOf(switchProductConfig.getServiceOptionIndex()));
            String serviceTokens = serviceOption.calculateServiceTokensForCUGService(switchProductConfig.getServiceTokens(), parameterTokenId);
            switchProductConfig.setServiceTokens(serviceTokens);
            String ratingToken = serviceOption.calculateRatingTokensForCUGService(switchProductConfig.getRatingTokens(), parameterTokenId);
            switchProductConfig.setRatingTokens(ratingToken);
        }
    }


    public static JSONObject parseJsonString(String jsonString)
    {
        try
        {
            // Parse the string into a JSONArray
            JSONArray jsonArray = new JSONArray(jsonString);
            // Since the string contains a single object in an array, we get the first
            // element
            return jsonArray.getJSONObject(0);
        }
        catch (Exception e)
        {
            System.err.println("Error parsing JSON: " + e.getMessage());
            return null;
        }
    }


    public static String setFeeAmount(JSONObject jsonObject, String newFeeAmount)
    {
        if (jsonObject != null)
        {
            // Set the new fee amount
            jsonObject.put("feeAmount", newFeeAmount);
            // Create a new JSONArray with the modified object
            JSONArray jsonArray = new JSONArray();
            jsonArray.put(jsonObject);
            // Convert back to string
            return jsonArray.toString();
        }
        return null;
    }


    @SuppressWarnings("removal")
    public void processSwitchProductDepositAmount(SwitchProductConfigEOPDetails switchProductConfigEOPDetails, ServiceOptions serviceOptions,
            String waiverAmount, long contractIndex, String depositObjString) throws SystemException, AlepoRollBackException
    {
        String depositFee = "";
        // If no contract attached with Plan then fetch the deposit which is assigned in
        // service option
        if (waiverAmount.equalsIgnoreCase(""))
        {
            waiverAmount = waiverAmount.concat("0.0");
        }
        if (contractIndex == 0)
        {
            ServiceOptionsFees serviceOptionDepositFee = ServiceOptionsFeesLocalServiceUtil
                    .findByServiceOptionAndFeeTypeGLCode(serviceOptions.getServiceOptionIndex(), FeesTypeGLCodeConstant.DEPOSIT_FEE);
            // JSONObject depositFeeObj = parseJsonString();
            if (serviceOptionDepositFee != null)
            {
                LOGGER.debug("Process Service Deposit Amount :" + serviceOptionDepositFee.getFeeAmount());
                LOGGER.debug("Process Service Waiver Deposit Amount :" + waiverAmount);
                depositFee = String.valueOf(serviceOptionDepositFee.getFeeAmount());
            }
        }
        else
        {
            ServiceOptionContractFees contractDepositFee = ServiceOptionContractFeesLocalServiceUtil
                    .findByContractSpecificFee(serviceOptions.getServiceOptionIndex(), FeesTypeGLCodeConstant.DEPOSIT_FEE, contractIndex);
            if (contractDepositFee != null)
            {
                LOGGER.debug("Process Service contract Deposit Amount :" + contractDepositFee.getFeeAmount());
                LOGGER.debug("Process Service contract Waiver Deposit Amount :" + waiverAmount);
                depositFee = String.valueOf(contractDepositFee.getFeeAmount());
            }
        }
        if (Float.parseFloat(waiverAmount) > Float.parseFloat(depositFee))
        {
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.KEY_AMOUNT_CANNOT_EXCEED_THE_ACTUAL_DEPOSIT_FEE);
        }
        LOGGER.debug(parseJsonString(depositObjString));
        JSONObject parsedDepositObj = parseJsonString(depositObjString);
        float depositFeeAmount = 0;
        if (parsedDepositObj != null)
        {
            depositFeeAmount = Float.parseFloat(parsedDepositObj.getString("feeAmount"));
        }
        String updatedJsonString = setFeeAmount(parsedDepositObj, String.valueOf(depositFeeAmount));
        switchProductConfigEOPDetails.setDeposit(updatedJsonString);
        switchProductConfigEOPDetails.setDepositWaiverAmount(waiverAmount);
    }


    public List<SwitchProductConfigEOPDetails> getByPlanChangeRequest(long planChangeRequestIndex) throws SystemException
    {
        return switchProductConfigEOPDetailsPersistence.findByPlanChangeRequest(planChangeRequestIndex, CompanyThreadLocal.getCompanyId());
    }


    public SwitchProductConfigEOPDetails getByPlanChangeRequestIndexAndServiceTransactionIndex(long planChangeRequestIndex,
            long serviceTransactionIndex) throws SystemException, NoSuchSwitchProductConfigEOPDetailsException
    {
        return switchProductConfigEOPDetailsPersistence.findByPlanChangeRequestIndexAndServiceTransactionIndex(planChangeRequestIndex,
                serviceTransactionIndex, CompanyThreadLocal.getCompanyId());
    }


    public SwitchProductConfigEOPDetails getByServiceTransactionIndex(long serviceTransactionIndex)
            throws SystemException, NoSuchSwitchProductConfigEOPDetailsException
    {
        return switchProductConfigEOPDetailsPersistence.findByServiceTransactionIndex(serviceTransactionIndex, CompanyThreadLocal.getCompanyId());
    }


    public List<SwitchProductConfigEOPDetails> getByUserIndex(long userIndex) throws SystemException
    {
        return switchProductConfigEOPDetailsPersistence.findByUserIndex(userIndex, CompanyThreadLocal.getCompanyId());
    }


    public List<SwitchProductConfigEOPDetails> getByUserIndexAndCommandState(long userIndex, int commandState) throws SystemException
    {
        return switchProductConfigEOPDetailsPersistence.findByUserIndexAndCommandState(userIndex, commandState, CompanyThreadLocal.getCompanyId());
    }


    public List<SwitchProductConfigEOPDetails> getBySubscriptionIdAndState(long subscriptionIdentifierIndex, int state) throws SystemException
    {
        return switchProductConfigEOPDetailsPersistence.findBySubscriptionIdentifierIndexAndState(subscriptionIdentifierIndex, state,
                CompanyThreadLocal.getCompanyId());
    }


    public List<SwitchProductConfigEOPDetails> getByUserIndexAndServiceTransactionIndex(long userIndex, long serviceTransactionIndex)
            throws SystemException
    {
        return switchProductConfigEOPDetailsPersistence.findByUserIndexAndServiceTransactionIndex(userIndex, serviceTransactionIndex,
                CompanyThreadLocal.getCompanyId());
    }
}