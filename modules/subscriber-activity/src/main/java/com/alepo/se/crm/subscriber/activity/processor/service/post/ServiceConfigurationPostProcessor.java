/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.service.post;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.pc.constants.FeesTypeGLCodeConstant;
import com.alepo.se.crm.pc.model.FeesType;
import com.alepo.se.crm.pc.model.ServiceOptionContractFees;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceOptionsFees;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.FeesTypeLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;

import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class ServiceConfigurationPostProcessor extends an request processor to process the
 * service configurations for a subscriber.
 * 
 */
@Component(service = RequestProcessorAbstract.class)
public class ServiceConfigurationPostProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new service configuration post processor.
     * 
     * @throws Exception the exception
     */
    public ServiceConfigurationPostProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Adds the current parameter of user.
     * 
     * @param map the map
     * @param serviceOptionName the service option name
     * @param subscriber the subscriber
     * @return the map
     * @throws Exception the exception
     */
    private Map<String, String> addCurrentParametersOfUser(Map<String, String> map, String serviceOptionName, Subscriber subscriber) throws Exception
    {
        if (subscriber == null)
        {
            return map;
        }
        ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionName);
        List<ServicesTransactions> list = ServicesTransactionsLocalServiceUtil.getServicesTransactions(subscriber.getSubscriberIndex(),
                (int) serviceOptions.getServiceOptionIndex(), 2);
        Map<String, String> parameterValueMap = new ConcurrentHashMap<String, String>();
        boolean serviceAlreadyPurchased = false;
        String serviceName = ServicesLocalServiceUtil.getServices((long) serviceOptions.getServiceIndex()).getServiceName();
        for (ServicesTransactions servicesTransactions : list)
        {
            serviceAlreadyPurchased = true;
            // code updated to return value separately.
            map.put("state", servicesTransactions.getState() + "");
            long serviceTransactionIndex = servicesTransactions.getServiceTransactionIndex();
            parameterValueMap.put(serviceName + "_identifier", serviceTransactionIndex + "");
            Map<String, ServiceParameters> serviceParamMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOptions);
            for (Object paramKey : serviceParamMap.keySet().toArray())
            {
                ServiceParameters serviceParameters = serviceParamMap.get(paramKey);
                if (serviceParameters.getDisplayType() == 4)
                {
                    logger_.info("Ignoring as displayType is hidden for serviceParameter: " + serviceParameters);
                    continue;
                }
                if (!StringUtils.isEmpty(serviceParameters.getServiceTransactionColumn()))
                {
                    String columnName = serviceParameters.getServiceTransactionColumn();
                    String value = UIHelper.getValue(servicesTransactions, columnName);
                    if (parameterValueMap.containsKey(serviceParameters.getParameterName()))
                    {
                        parameterValueMap.put(serviceParameters.getParameterName(),
                                parameterValueMap.get(serviceParameters.getParameterName()) + "," + value);
                    }
                    else
                    {
                        parameterValueMap.put(serviceParameters.getParameterName(), value);
                    }
                }
            }
            if (serviceOptions.getPurchaseOption() == 0)
            {
                String serviceName_AlreadyPurchased = serviceName + StringPool.UNDERLINE + "AlreadyPurchased";
                if (servicesTransactions.getDepositWaiverAmount() > 0)
                    map.put(serviceName_AlreadyPurchased, String.valueOf(servicesTransactions.getDepositWaiverAmount()));
            }
        }
        String alreadyPurchasedParameters = "";
        for (Entry<String, String> entry : parameterValueMap.entrySet())
        {
            if (StringUtils.isEmpty(entry.getValue()))
            {
                continue;
            }
            if (StringUtils.isEmpty(alreadyPurchasedParameters))
            {
                alreadyPurchasedParameters = entry.getKey() + "=" + entry.getValue();
            }
            else
            {
                alreadyPurchasedParameters = alreadyPurchasedParameters + ";" + entry.getKey() + "=" + entry.getValue();
            }
        }
        if (serviceAlreadyPurchased)
        {
            logger_.info("alreadyPurchasedParameters: " + alreadyPurchasedParameters);
            map.put("alreadyPurchasedParameters", alreadyPurchasedParameters);
            map.put("serviceAlreadyPurchased", "true");
        }
        else
        {
            logger_.info("service is NOT already purchased by User: " + serviceName);
        }
        return map;
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @SuppressWarnings("unchecked")
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Set<String> serviceOptionSet = new HashSet<String>();
        List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
        List<ServicesTransactions> userActiveTrnsaction = null;
        Map<String, String> serviceIdentifiersMap = null;
        boolean addUserServiceOption = true;
        long contractIndex = 0;
        try
        {
            String subscriberId = "";
            Subscriber subscriber = null;
            if (ctx.containsKey("contractIndex"))
            {
                contractIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("contractIndex")));
            }
            if (ctx.containsKey("subscriberId") && ctx.getValue("subscriberId") != null
                    && !org.apache.axis.utils.StringUtils.isEmpty(String.valueOf(ctx.getValue("subscriberId"))))
            {
                subscriberId = (String) ctx.getValue("subscriberId");
                subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
                userActiveTrnsaction = ServicesTransactionsLocalServiceUtil.getSubscriberNonCancelServices(subscriber.getSubscriberIndex(),
                        subscriber.getProductIndex());
                serviceIdentifiersMap = ServicesTransactionsLocalServiceUtil.getServiceIdentifiers(subscriber);
            }
            else
            {
                serviceIdentifiersMap = Collections.emptyMap();
            }
            if (ctx.containsKey("rowMap"))
            {
                Map<String, String>[] maps = (Map<String, String>[]) ctx.getValue("rowMap");
                for (int i = 0; i < maps.length; i++)
                {
                    Map<String, String> tempMap = maps[i];
                    StringBuilder template = new StringBuilder();
                    if (!serviceOptionSet.contains(tempMap.get("serviceOptionName")))
                    {
                        boolean isFirst = true;
                        StringBuilder bundledInventory = new StringBuilder();
                        Map<String, String> parameterMap = new ConcurrentHashMap<String, String>();
                        String optionName = GetterUtil.get(tempMap.get("serviceOptionName"), "");
                        String optionDisplayName = GetterUtil.get(tempMap.get("serviceOptionDisplayName"), "");
                        String optionDescription = GetterUtil.get(tempMap.get("description"), "");
                        String serviceOptionIndex = GetterUtil.get(tempMap.get("serviceOptionIndex"), "");
                        String serviceName = GetterUtil.get(tempMap.get("serviceName"), "");
                        String serviceDisplayName = GetterUtil.get(tempMap.get("serviceDisplayName"), "");
                        String serviceIndex = GetterUtil.get(tempMap.get("serviceIndex"), "0");
                        String serviceToken = GetterUtil.get(tempMap.get("serviceToken"), "");
                        String optionDeposit = "0";
                        String subscriptionToken = GetterUtil.get(tempMap.get("subscriptionToken"), "");
                        DynamicQuery feesQuery = ServiceOptionsFeesLocalServiceUtil.dynamicQuery()
                                .add(PropertyFactoryUtil.forName("serviceOptionIndex").eq(Long.valueOf(serviceOptionIndex)));
                        List<ServiceOptionsFees> allFees = (List) ServiceOptionsFeesLocalServiceUtil.dynamicQuery(feesQuery);
                        if (allFees.size() > 0)
                        {
                            for (ServiceOptionsFees fees : allFees)
                            {
                                if (fees != null)
                                {
                                    List<Integer> existingFees = Arrays.asList(10, 11, 18);
                                    Integer feeTypeIndex = (int) fees.getFeeTypeIndex();
                                    if (!existingFees.contains(feeTypeIndex))
                                    {
                                        String[] nameAndCode = getFeesNameFromFeeIndex(Long.valueOf(feeTypeIndex));
                                        ServiceOptionContractFees contractNewFee = null;
                                        if (contractIndex != 0)
                                        {
                                            contractNewFee = ServiceOptionContractFeesLocalServiceUtil.findByContractSpecificFee(
                                                    Long.parseLong(serviceOptionIndex), Integer.valueOf(nameAndCode[1]), contractIndex);
                                        }
                                        String feeAmount = "";
                                        if (contractNewFee != null)
                                        {
                                            feeAmount = GetterUtil.get(String.valueOf(contractNewFee.getFeeAmount()), "0");
                                        }
                                        else
                                        {
                                            feeAmount = GetterUtil.get(String.valueOf(fees.getFeeAmount()), "0");
                                        }
                                        parameterMap.put(nameAndCode[0], String.format("%.2f", Float.parseFloat(feeAmount)));
                                    }
                                }
                            }
                        }
                        ServiceOptionContractFees contractDepositFee = null, contractSetupfee = null, contractPeriodfee = null;
                        ServiceOptionsFees depositFee = ServiceOptionsFeesLocalServiceUtil
                                .findByServiceOptionAndFeeTypeGLCode(Long.parseLong(serviceOptionIndex), FeesTypeGLCodeConstant.DEPOSIT_FEE);
                        if (contractIndex != 0)
                        {
                            contractDepositFee = ServiceOptionContractFeesLocalServiceUtil
                                    .findByContractSpecificFee(Long.parseLong(serviceOptionIndex), FeesTypeGLCodeConstant.DEPOSIT_FEE, contractIndex);
                            contractSetupfee = ServiceOptionContractFeesLocalServiceUtil.findByContractSpecificFee(Long.parseLong(serviceOptionIndex),
                                    FeesTypeGLCodeConstant.SERVICE_SETUP_FEE, contractIndex);
                            contractPeriodfee = ServiceOptionContractFeesLocalServiceUtil.findByContractSpecificFee(
                                    Long.parseLong(serviceOptionIndex), FeesTypeGLCodeConstant.SERVICE_PERIOD_FEE, contractIndex);
                            logger_.debug("Contract deposit fee:" + contractDepositFee);
                            logger_.debug("Contract setup fee:" + contractSetupfee);
                            logger_.debug("Contract period fee:" + contractPeriodfee);
                        }
                        if (contractDepositFee != null)
                        {
                            optionDeposit = GetterUtil.get(String.valueOf(contractDepositFee.getFeeAmount()), "0");
                        }
                        else if (depositFee != null)
                        {
                            optionDeposit = GetterUtil.get(String.valueOf(depositFee.getFeeAmount()), "0");
                        }
                        serviceOptionSet.add(optionName);
                        ServiceOptions serviceOptionObj = ServiceOptionsLocalServiceUtil.getServiceOptions(Long.valueOf(serviceOptionIndex));
                        logger_.info(serviceOptionObj);
                        Map<String, ServiceParameters> serviceParamMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOptionObj);
                        logger_.info(serviceParamMap);
                        for (Object paramKey : serviceParamMap.keySet().toArray())
                        {
                            ServiceParameters objServiceParameters = serviceParamMap.get(paramKey);
                            // code added to remove the service parameter of type DO not
                            // Display.
                            if (objServiceParameters.getValueInputControl() != 7)
                            {
                                if (isFirst)
                                {
                                    template = addParam(objServiceParameters, subscriber, optionName, userActiveTrnsaction, bundledInventory,
                                            serviceIdentifiersMap);
                                    isFirst = false;
                                }
                                else
                                {
                                    template.append("@@");
                                    template.append(addParam(objServiceParameters, subscriber, optionName, userActiveTrnsaction, bundledInventory,
                                            serviceIdentifiersMap));
                                }
                                logger_.trace(" Service Parameters : " + template);
                            }
                        }
                        logger_.debug("Complete Service Parameters template : " + template);
                        parameterMap.put("serviceName", serviceName);
                        parameterMap.put("serviceDisplayName", serviceDisplayName);
                        parameterMap.put("serviceIndex", serviceIndex);
                        parameterMap.put("serviceOptionName", optionName);
                        parameterMap.put("serviceOptionDisplayName", optionDisplayName);
                        parameterMap.put("optionDescription", optionDescription);
                        parameterMap.put("serviceOptionIndex", serviceOptionIndex);
                        parameterMap.put("purchaseOption", tempMap.get("purchaseOption"));
                        parameterMap.put("serviceOptionDeposit", optionDeposit);
                        parameterMap.put("subscriptionToken", subscriptionToken);
                        parameterMap.put("isContainsAlacarteTag", TagsAndTokensLocalServiceUtil.getTag(Long.valueOf(serviceIndex), Services.class)
                                .contains(ConfUtil.getInstance().getKeyValue("Misc", "alacarteServiceTag", "Alacarte")) ? "true" : "false");
                        String providesToken = serviceOptionObj.getProvidesTokens();
                        parameterMap.put("providesToken", providesToken);
                        Services service = ServicesLocalServiceUtil.getServices(Long.parseLong(serviceIndex));
                        String description = service == null ? StringPool.BLANK : service.getDescription();
                        parameterMap.put("description", description);
                        if (tempMap.containsKey("autorenew"))
                        {
                            parameterMap.put("autorenew", tempMap.get("autorenew"));
                        }
                        if (tempMap.containsKey("purchaseCount"))
                        {
                            parameterMap.put("purchaseCount", tempMap.get("purchaseCount"));
                        }
                        if (tempMap.containsKey("validity"))
                        {
                            String validity = tempMap.get("validity");
                            parameterMap.put("validity", validity);
                        }
                        // If enableWebCancel parameter is present in the input map it
                        // means that this service option is allowed to cancel from
                        // self-care. If MAP doesn't contains this parameter then this
                        // service option cant be cancelled from self-care.
                        if (tempMap.containsKey("enableWebCancel"))
                        {
                            parameterMap.put("enableWebCancel", tempMap.get("enableWebCancel"));
                        }
                        // if ServiceTransactionIndex parameter is present in the input
                        // map then it will be used to get the serviceOption object
                        if (tempMap.containsKey("ServiceTransactionIndex"))
                        {
                            parameterMap.put("ServiceTransactionIndex", tempMap.get("ServiceTransactionIndex"));
                        }
                        if (tempMap.containsKey("autoTopUp"))
                        {
                            parameterMap.put("autoTopUp", tempMap.get("autoTopUp"));
                        }
                        addCurrentParametersOfUser(parameterMap, optionName, subscriber);
                        if (template.length() != 0)
                            parameterMap.put("serviceParameters", template.toString());
                        else
                            parameterMap.put("serviceParameters", "");
                        parameterMap.put("setupFees", String.format("%.2f", Float.parseFloat("0")));
                        parameterMap.put("periodFees", String.format("%.2f", Float.parseFloat("0")));
                        ServiceOptionsFees setupfee = ServiceOptionsFeesLocalServiceUtil
                                .findByServiceOptionAndFeeTypeGLCode(Long.parseLong(serviceOptionIndex), FeesTypeGLCodeConstant.SERVICE_SETUP_FEE);
                        if (contractSetupfee != null)
                        {
                            String setupfeeStr = GetterUtil.get(String.valueOf(contractSetupfee.getFeeAmount()), "0");
                            parameterMap.put("setupFees", String.format("%.2f", Float.parseFloat(setupfeeStr)));
                        }
                        else if (setupfee != null)
                        {
                            String setupfeeStr = GetterUtil.get(String.valueOf(setupfee.getFeeAmount()), "0");
                            parameterMap.put("setupFees", String.format("%.2f", Float.parseFloat(setupfeeStr)));
                        }
                        ServiceOptionsFees periodfee = ServiceOptionsFeesLocalServiceUtil
                                .findByServiceOptionAndFeeTypeGLCode(Long.parseLong(serviceOptionIndex), FeesTypeGLCodeConstant.SERVICE_PERIOD_FEE);
                        if (contractPeriodfee != null)
                        {
                            String periodfeeStr = GetterUtil.get(String.valueOf(contractPeriodfee.getFeeAmount()), "0");
                            parameterMap.put("periodFees", String.format("%.2f", Float.parseFloat(periodfeeStr)));
                        }
                        else if (periodfee != null)
                        {
                            String periodfeeStr = GetterUtil.get(String.valueOf(periodfee.getFeeAmount()), "0");
                            parameterMap.put("periodFees", String.format("%.2f", Float.parseFloat(periodfeeStr)));
                        }
                        if (bundledInventory != null)
                        {
                            parameterMap.put("bundledInventory", bundledInventory.toString());
                        }
                        if (StringUtils.isNotEmpty(subscriberId) && addUserServiceOption)
                        {
                            addUserServiceOption = false;
                            addUserServiceOption = false;
                            int index = 0;
                            Set<String> serviceOptionIndexSet = ServicesTransactionsLocalServiceUtil.getServiceOptions(subscriber);
                            for (Iterator<String> iterator = serviceOptionIndexSet.iterator(); iterator.hasNext();)
                            {
                                String optionIndex = iterator.next();
                                ServiceOptions option = ServiceOptionsLocalServiceUtil.getServiceOptions(Long.valueOf(optionIndex));
                                String userServiceOptionName = option.getServiceOptionName();
                                String userServiceName = ServicesLocalServiceUtil.getServices(Long.valueOf(option.getServiceIndex()))
                                        .getServiceName();
                                parameterMap.put("userServiceOption" + (++index), userServiceName + "@@" + userServiceOptionName);
                            }
                        }
                        String setupFeeInstalmentPeriod = "1";
                        if (tempMap.get("setupFeeInstalmentPeriod") != null)
                        {
                            setupFeeInstalmentPeriod = tempMap.get("setupFeeInstalmentPeriod");
                        }
                        parameterMap.put("setupFeeInstalmentPeriod", setupFeeInstalmentPeriod);
                        parameterMap.put("serviceToken", serviceToken);
                        if (ctx.getOperationCode().equalsIgnoreCase("getSubscribersAvailableServices") && !(subscriberId.isEmpty()))
                        {
                            Subscriber contractedSubscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
                            DynamicQuery contractFeesQuery = ServiceOptionContractFeesLocalServiceUtil.dynamicQuery()
                                    .add(PropertyFactoryUtil.forName("serviceOptionIndex").eq(Long.valueOf(serviceOptionIndex)))
                                    .add(PropertyFactoryUtil.forName("contractIndex").eq(contractedSubscriber.getContractIndex()));
                            List<ServiceOptionContractFees> contractFees = (List) ServiceOptionContractFeesLocalServiceUtil
                                    .dynamicQuery(contractFeesQuery);
                            if (contractFees.size() > 0)
                            {
                                for (ServiceOptionContractFees fees : contractFees)
                                {
                                    String feeName = getFeesNameFromFeeIndex(fees.getFeeTypeIndex())[0];
                                    String feeAmount = GetterUtil.get(String.valueOf(fees.getFeeAmount()), "0");
                                    if (feeName.equals("depositFee"))
                                    {
                                        parameterMap.put("serviceOptionDeposit", String.format("%.2f", Float.parseFloat(feeAmount)));
                                    }
                                    else if (feeName.equals("servicePeriodFee"))
                                    {
                                        parameterMap.put("periodFees", String.format("%.2f", Float.parseFloat(feeAmount)));
                                    }
                                    else if (feeName.equals("serviceSetupFee"))
                                    {
                                        parameterMap.put("setupFees", String.format("%.2f", Float.parseFloat(feeAmount)));
                                    }
                                    else
                                    {
                                        parameterMap.put(feeName, String.format("%.2f", Float.parseFloat(feeAmount)));
                                    }
                                }
                            }
                        }
                        logger_.info(parameterMap);
                        mapObj.add(parameterMap);
                    }
                }
            }
        }
        catch (Exception e)
        {
            logger_.error(e);
        }
        response.setValue("rowMap", mapObj.toArray(new Map[mapObj.size()]));
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    /**
     * Adds the parameters.
     * 
     * @param serviceParameters the service parameters
     * @param users the users
     * @param optionName the option name
     * @param userTransaction the user transaction
     * @param bundledInventory the bundled inventory
     * @param serviceIdentifiersMap
     * @return the string builder
     * @throws Exception the exception
     */
    private StringBuilder addParam(ServiceParameters serviceParameters, Subscriber users, String optionName,
            List<ServicesTransactions> userTransaction, StringBuilder bundledInventory, Map<String, String> serviceIdentifiersMap) throws Exception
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
                logger_.trace("Inventory List  : " + inventoryItemList);
                if (inventoryItemList.size() > 0)
                {
                    for (InventoryRepository invr : inventoryItemList)
                    {
                        defaultValue = getBundledInventoryValue(invr, columnName);
                    }
                }
                logger_.info("Bundled Parameter : " + serviceParameters.getParameterName() + " : " + defaultValue);
            }
        }
        if (serviceParameters.getInventoryTypeIndex() != 0)
        {
            inventoryItem = InventoryTypeLocalServiceUtil.getInventoryType(Long.valueOf(serviceParameters.getInventoryTypeIndex()))
                    .getInventoryTypeName();
            if (users != null)
            {
                logger_.info("userId : " + users.getSubscriberId());
                List<InventoryRepository> inventoryItemList = InventoryRepositoryLocalServiceUtil
                        .getSubscriberInventoryByType(users.getSubscriberIndex(), serviceParameters.getInventoryTypeIndex());
                logger_.trace("Inventory List  : " + inventoryItemList);
                if (inventoryItemList.size() > 0)
                {
                    for (InventoryRepository invr : inventoryItemList)
                    {
                        defaultValue = invr.getInventoryItem();
                    }
                }
                logger_.trace("userInventoryItem : " + defaultValue);
            }
        }
        else if (ServicesTransactionsLocalServiceUtil.getAllowedServiceIdentifiers().contains(serviceParameters.getParameterName())
                && !GetterUtil.getString(serviceParameters.getDefaultValue()).startsWith("<INV"))
        {
            logger_.trace("is identifier column ");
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
                logger_.debug("userId : " + users.getSubscriberId() + "  Transaction Column : " + serviceParameters.getServiceTransactionColumn()
                        + "  optionName : " + optionName);
                ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(optionName);
                List<ServicesTransactions> list = ServicesTransactionsLocalServiceUtil.getServicesTransactions(users.getSubscriberIndex(),
                        (int) serviceOptions.getServiceOptionIndex(), 2);
                logger_.trace("list : " + list);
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
                        logger_.debug("defaultValue ServiceTransactions: " + defaultValue);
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
        return template;
    }


    private String getBundledInventoryValue(InventoryRepository invr, String _columnName)
            throws IllegalArgumentException, SecurityException, IllegalAccessException, NoSuchFieldException
    {
        String columnName = _columnName;
        Object[][] obj = (Object[][]) invr.getClass().getField("TABLE_COLUMNS").get(invr);
        for (int i = 0; i < obj.length; i++)
        {
            logger_.trace("Column Name: " + obj[i][0]);
            if (columnName.equalsIgnoreCase(obj[i][0].toString()))
            {
                columnName = obj[i][0].toString();
                break;
            }
        }
        logger_.debug("columnName : " + columnName);
        return (String) UIHelper.getValue(invr, columnName);
    }


    private String[] getFeesNameFromFeeIndex(long index) throws NumberFormatException, PortalException, SystemException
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
}