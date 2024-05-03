/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.service.post;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.pc.constants.FeeCategoryConstants;
import com.alepo.se.crm.pc.model.FeesType;
import com.alepo.se.crm.pc.model.ServiceOptionContractFees;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceOptionsFees;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.FeesTypeLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang.StringUtils;


/**
 * The class ServiceConfigurationsFacade handles various operations related to service
 * configurations.
 */
public final class ServiceConfigurationsFacade
{

    /**
     * Logger for ServiceConfigurationsFacade class.
     */
    private final static Log logger = LogFactoryUtil.getLog(ServiceConfigurationsFacade.class);


    /**
     * Private constructor to prevent instantiation.
     */
    private ServiceConfigurationsFacade()
    {
        // Default constructor
    }


    /**
     * Returns an instance of ServiceConfigurationsFacade.
     *
     * @return ServiceConfigurationsFacade instance
     */
    public static ServiceConfigurationsFacade getInstance()
    {
        return new ServiceConfigurationsFacade();
    }


    /**
     * Gets fees name and GL code from fee index.
     *
     * @param index Fee index
     * @return Array containing fee name in the camel case and GL code
     * @throws PortalException If a portal-related exception occurs
     * @throws SystemException If a system-related exception occurs
     */
    String[] getFeesNameAndGlCodeFromFeeIndex(long index) throws PortalException, SystemException
    {
        String[] returnStr = new String[2];
        FeesType feesType = FeesTypeLocalServiceUtil.getFeesType(Long.valueOf(index));
        String feeName = feesType.getName();
        feeName = feeName.replaceAll("\\s", "");
        char c[] = feeName.toCharArray();
        c[0] = Character.toLowerCase(c[0]);
        String feesName = new String(c);
        returnStr[0] = feesName;
        returnStr[1] = String.valueOf(feesType.getGlCode());
        return returnStr;
    }


    /**
     * Adds values to a map if not present else appends them.
     *
     * @param map Map to be modified
     * @param key Key to be added/modified in the map
     * @param value Value to be added/concatenated
     */
    void addValuesIfNotPresentElseAppend(Map<String, String> map, String key, String value)
    {
        if (map.containsKey(key))
        {
            map.put(key, map.get(key) + "," + value);
        }
        else
        {
            map.put(key, value);
        }
    }


    /**
     * Adds a parameter based on service parameters and subscriber details.
     *
     * @param serviceParameters Service parameters object
     * @param users Subscriber details
     * @param optionName Service option name
     * @param bundledInventory Bundled inventory details
     * @param serviceIdentifiersMap Map containing service identifiers
     * @return StringBuilder with added parameter details
     * @throws Exception If an exception occurs during parameter addition
     */
    StringBuilder addParam(ServiceParameters serviceParameters, Subscriber users, String optionName, StringBuilder bundledInventory,
            Map<String, String> serviceIdentifiersMap) throws Exception
    {
        int maxLength = 50;
        String inventoryItem = "";
        String servicePatmerterColumn = "";
        String dropdownValues = StringPool.BLANK;
        int displayType = serviceParameters.getDisplayType();
        int valueInputControl = serviceParameters.getValueInputControl();
        String defaultValue = serviceParameters.getDefaultValue();
        if (defaultValue != null && defaultValue.startsWith("<INV"))
        {
            defaultValue = defaultValue.replace("<", "");
            defaultValue = defaultValue.replace(">", "");
            String[] array = defaultValue.split(":");
            String bundledInventoryName = array[1];
            String columnName = array[2];
            if (StringUtils.isEmpty(bundledInventory.toString()))
            {
                bundledInventory.append(bundledInventoryName + "=" + serviceParameters.getParameterName() + ":" + columnName);
            }
            else
            {
                bundledInventory.append("," + serviceParameters.getParameterName() + ":" + columnName);
            }
            defaultValue = "";
            if (users != null)
            {
                InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(bundledInventoryName);
                List<InventoryRepository> inventoryItemList = InventoryRepositoryLocalServiceUtil
                        .getSubscriberInventoryByType(users.getSubscriberIndex(), (int) inventoryType.getInventoryTypeIndex());
                logger.trace("Retrieved Inventory List: " + inventoryItemList);
                if (inventoryItemList.size() > 0)
                {
                    for (InventoryRepository invr : inventoryItemList)
                    {
                        defaultValue = getBundledInventoryValue(invr, columnName);
                    }
                }
                logger.debug("Bundled Parameter - Parameter Name: " + serviceParameters.getParameterName() + ", Default Value: " + defaultValue);
            }
        }
        if (serviceParameters.getInventoryTypeIndex() != 0)
        {
            inventoryItem = InventoryTypeLocalServiceUtil.getInventoryType(Long.valueOf(serviceParameters.getInventoryTypeIndex()))
                    .getInventoryTypeName();
            if (users != null)
            {
                List<InventoryRepository> inventoryItemList = InventoryRepositoryLocalServiceUtil
                        .getSubscriberInventoryByType(users.getSubscriberIndex(), serviceParameters.getInventoryTypeIndex());
                logger.trace("Retrieved Inventory List: " + inventoryItemList);
                if (inventoryItemList.size() > 0)
                {
                    for (InventoryRepository invr : inventoryItemList)
                    {
                        defaultValue = invr.getInventoryItem();
                    }
                }
                logger.trace("User Inventory Item: " + defaultValue);
            }
        }
        else if (ServicesTransactionsLocalServiceUtil.getAllowedServiceIdentifiers().contains(serviceParameters.getParameterName())
                && !GetterUtil.getString(serviceParameters.getDefaultValue()).startsWith("<INV"))
        {
            logger.trace("Identifier Column Detected");
            String identifiers = StringPool.BLANK;
            if (serviceIdentifiersMap.containsKey(serviceParameters.getParameterName()))
            {
                identifiers = serviceIdentifiersMap.get(serviceParameters.getParameterName());
            }
            if (StringUtils.isBlank(identifiers))
            {
                displayType = 4;
                defaultValue = StringPool.BLANK;
            }
            else if (!identifiers.contains(","))
            {
                displayType = 4;
                defaultValue = identifiers;
            }
            else
            {
                dropdownValues = identifiers;
                // change type to so that user can select parameter...
                displayType = 2;
                valueInputControl = 0;
                defaultValue = StringPool.BLANK;
            }
        }
        else if (!serviceParameters.getDefaultValue().startsWith("<INV"))
        {
            if (users != null && StringUtils.isNotEmpty(serviceParameters.getServiceTransactionColumn()))
            {
                logger.debug("User ID: " + users.getSubscriberId() + ", Service Transaction Column: "
                        + serviceParameters.getServiceTransactionColumn() + ", Service Option Name: " + optionName);
                ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(optionName);
                logger.debug("Retrieved Service Options: " + serviceOptions);
                List<ServicesTransactions> list = ServicesTransactionsLocalServiceUtil.getServicesTransactions(users.getSubscriberIndex(),
                        (int) serviceOptions.getServiceOptionIndex(), 2);
                if (list.size() != 0)
                {
                    if (!serviceParameters.getServiceTransactionColumn().equals("ITEM"))
                    {
                        ServicesTransactions servicesTransactions = list.get(0);
                        Object val = UIHelper.getValue(servicesTransactions, serviceParameters.getServiceTransactionColumn());
                        if (val != null)
                        {
                            defaultValue = (String) val;
                        }
                    }
                }
                else
                {
                    servicePatmerterColumn = serviceParameters.getServiceTransactionColumn();
                }
            }
        }
        final StringBuilder template = new StringBuilder();
        template.append("parameterName=");
        template.append(serviceParameters.getParameterName());
        template.append(";defaultValue=");
        template.append(defaultValue);
        template.append(";accessMode=");
        template.append(serviceParameters.getAccessMode());
        template.append(";inventoryType=");
        template.append(serviceParameters.getInventoryTypeIndex());
        template.append(";inventoryItem=");
        template.append(inventoryItem);
        template.append(";valueInputControl=");
        template.append(valueInputControl);
        template.append(";maxLength=");
        template.append(maxLength);
        template.append(";displayType=");
        template.append(displayType);
        template.append(";validation=");
        template.append(serviceParameters.getValidation());
        template.append(";externalProcessor=");
        template.append(serviceParameters.getExternalProcessor());
        template.append(";isIdentifierForAddon=");
        template.append(serviceParameters.isIdentifierForAddon());
        template.append(";packageName=");
        template.append(serviceParameters.getPackageName());
        if (StringUtils.isNotBlank(dropdownValues))
        {
            template.append(";dropdownValuesOfControl=");
            template.append(dropdownValues);
        }
        template.append(";regex=");
        template.append(serviceParameters.getRegex());
        template.append(";servicePatmerterColumn=");
        template.append(servicePatmerterColumn);
        if (users != null)
        {
            template.append(";userIndex=");
            template.append(users.getSubscriberIndex());
        }
        logger.info("Service Parameter Template: " + template);
        return template;
    }


    /**
     * Retrieves bundled inventory value from InventoryRepository.
     *
     * @param invr InventoryRepository object
     * @param _columnName Column name to retrieve the value
     * @return Bundled inventory value
     * @throws IllegalArgumentException If an illegal argument is encountered
     * @throws IllegalAccessException If an illegal access is encountered
     * @throws NoSuchFieldException If a non-existent field is accessed
     */
    String getBundledInventoryValue(InventoryRepository invr, String _columnName)
            throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException
    {
        String columnName = _columnName;
        Object[][] obj = (Object[][]) invr.getClass().getField("TABLE_COLUMNS").get(invr);
        for (int i = 0; i < obj.length; i++)
        {
            logger.trace("Column Name: " + obj[i][0]);
            if (columnName.equalsIgnoreCase(obj[i][0].toString()))
            {
                columnName = obj[i][0].toString();
                break;
            }
        }
        logger.debug("columnName : " + columnName);
        return (String) UIHelper.getValue(invr, columnName);
    }


    void fetchCompleteServiceOptionFees(long svcOptionIndex, long contractIdx, Map<String, String> feesMap) throws SystemException, PortalException
    {
        List<Integer> svcOptionAllowedFeeCategoryList = Arrays
                .asList(ConfUtil.getInstance().getKeyValues("[FeesConfiguration]", "admin.conf").get("ServiceOptionsAllowedFeeCategory").split(","))
                .stream().map(Integer::parseInt).collect(Collectors.toList());
        for (int feeCat : svcOptionAllowedFeeCategoryList)
        {
            String feeCategoryName = FeeCategoryConstants.getNameForFeeCategory(feeCat);
            if (StringUtils.isBlank(feeCategoryName))
            {
                logger.debug("Empty or blank fee category name encountered for fee category " + feeCat + ". Skipping for this category.");
                continue;
            }
            JSONArray jsonArray = JSONFactoryUtil.createJSONArray();
            List<ServiceOptionsFees> svcOptionsFeesList = ServiceOptionsFeesLocalServiceUtil
                    .findByServiceOptionAndFeeCategory(Long.valueOf(svcOptionIndex), feeCat);
            if (svcOptionsFeesList == null || svcOptionsFeesList.size() == 0)
            {
                logger.info("No service option fees found for fee category named " + feeCategoryName + ". Adding a default fee with a zero amount.");
                String defaultFeeName = FeesTypeLocalServiceUtil.getFeesType(FeeCategoryConstants.getDefaultTypeIndexForFeeCategory(feeCat))
                        .getName();
                JSONObject jsonObject = JSONFactoryUtil.createJSONObject().put("feeAmount", String.format("%.2f", 0.0)).put("feeName",
                        defaultFeeName);
                jsonArray.put(jsonObject);
                logger.debug("Adding default fee details for fee category name " + feeCategoryName + ". Contents: " + jsonArray.toString());
                feesMap.put(feeCategoryName, jsonArray.length() == 0 ? "" : jsonArray.toString());
                continue;
            }
            for (ServiceOptionsFees svcOptionsFee : svcOptionsFeesList)
            {
                if (svcOptionsFee == null)
                {
                    logger.trace("Null service option fee found for fee category " + feeCat);
                    continue;
                }
                JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
                FeesType feeType = FeesTypeLocalServiceUtil.getFeesType(svcOptionsFee.getFeeTypeIndex());
                String feeAmt = String.format("%.2f", svcOptionsFee.getFeeAmount());
                if (contractIdx != 0)
                {
                    ServiceOptionContractFees contractFee = ServiceOptionContractFeesLocalServiceUtil.findByContractSpecificFee(svcOptionIndex,
                            feeType.getGlCode(), contractIdx);
                    logger.debug("Overriding the service option fees to service option contract fees for the fees type index "
                            + feeType.getFeeTypeIndex());
                    if (contractFee != null)
                    {
                        feeAmt = String.format("%.2f", contractFee.getFeeAmount());
                    }
                }
                jsonObject.put("feeAmount", feeAmt);
                jsonObject.put("feeName", feeType.getName());
                jsonArray.put(jsonObject);
            }
            logger.debug("Adding fee details for fee category name " + feeCategoryName + ". Contents: " + jsonArray.toString());
            feesMap.put(feeCategoryName, jsonArray.length() == 0 ? "" : jsonArray.toString());
        }
        logger.info("Fees fetching and processing completed.");
    }
}
