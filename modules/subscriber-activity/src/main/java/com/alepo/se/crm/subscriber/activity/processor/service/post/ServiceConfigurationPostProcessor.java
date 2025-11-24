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
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.FeesTypeLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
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
import org.osgi.service.component.annotations.Component;


/**
 * The ServiceConfigurationPostProcessor class handles the post-processing of service
 * configuration requests.
 *
 * This class extends the RequestProcessorAbstract to provide specific functionalities for
 * post-processing service configurations, such as applying additional parameters or
 * modifying existing ones.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ServiceConfigurationPostProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for ServiceConfigurationPostProcessor. Initializes a new instance of
     * the post processor for service configurations. It may perform any necessary setup
     * or initialization.
     *
     * @throws Exception if an error occurs during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public ServiceConfigurationPostProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Adds the current parameters of a user to the given map. This method updates the map
     * with user-specific service parameters based on the service option name.
     *
     * @param map The map to be updated with user parameters.
     * @param serviceOptionName The name of the service option to use for parameter
     *            addition.
     * @param subscriber The subscriber whose parameters are to be added.
     * @return The map updated with the current parameters of the user.
     * @throws Exception if there is an error during the update process.
     *
     * @AIGeneratedComment.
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
                String serviceName_AlreadyPurchased_ = serviceName + StringPool.UNDERLINE + "AlreadyPurchased_";
                if (!servicesTransactions.getDepositWaiverAmount().isEmpty())
                    map.put(serviceName_AlreadyPurchased_ + "DepositWaiver", String.valueOf(servicesTransactions.getDepositWaiverAmount()));
                if (!servicesTransactions.getSetupFeeWaiverAmount().isEmpty())
                    map.put(serviceName_AlreadyPurchased_ + "SetupWaiver", String.valueOf(servicesTransactions.getSetupFeeWaiverAmount()));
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


    @SuppressWarnings("unchecked")
    /**
     * Processes the incoming delegate request within the given context. This method
     * handles the request by performing necessary actions and generating a response.
     *
     * @param ctx The context of the delegate request.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
     */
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
                boolean isFilterSimTypeServices = isFilterSimTypeServices(ctx);
                if (isFilterSimTypeServices)
                {
                    maps = filterSimTypeServices(maps);
                }
                for (int i = 0; i < maps.length; i++)
                {
                    Map<String, String> tempMap = maps[i];
                    StringBuilder template = new StringBuilder();
                    if (!serviceOptionSet.contains(tempMap.get("serviceOptionName"))
                            || PipelineOperationsConstants.LISTPRESENTSERVICESOFUSER.equalsIgnoreCase(ctx.getOperationCode()))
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
                        // This method retrieves all service options fees within allowed
                        // fee categories. If a contract-specific fee exists for the same
                        // fee type index, it will override existing default fees.
                        ServiceConfigurationsFacade.getInstance().fetchCompleteServiceOptionFees(Long.valueOf(serviceOptionIndex), contractIndex,
                                parameterMap);
                        serviceOptionSet.add(optionName);
                        ServiceOptions serviceOptionObj = ServiceOptionsLocalServiceUtil.getServiceOptions(Long.valueOf(serviceOptionIndex));
                        logger_.info(serviceOptionObj);
                        Map<String, ServiceParameters> serviceParamMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOptionObj);
                        logger_.info(serviceParamMap);
                        for (Object paramKey : serviceParamMap.keySet().toArray())
                        {
                            ServiceParameters objServiceParameters = serviceParamMap.get(paramKey);
                            // Ignoring the service parameter of type do not display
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
                        parameterMap.put("isContainsAlacarteTag",
                                TagsAndTokensLocalServiceUtil.isTagAndTokenExists(Services.class.getName(), Long.valueOf(serviceIndex),
                                        ConfUtil.getInstance().getKeyValue("Misc", "alacarteServiceTag", "Alacarte")) ? "true" : "false");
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
                        // service option can't be cancelled from self-care.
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
                        // it will add only those fees that are available only for the
                        // contract specific not for the service options
                        if (contractIndex > 0 && !(subscriberId.isEmpty()))
                        {
                            Subscriber contractedSubscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
                            DynamicQuery contractFeesQuery = DynamicQueryFactoryUtil.forClass(ServiceOptionContractFees.class)
                                    .add(PropertyFactoryUtil.forName("serviceOptionIndex").eq(Long.valueOf(serviceOptionIndex)))
                                    .add(PropertyFactoryUtil.forName("contractIndex").eq(contractedSubscriber.getContractIndex()));
                            List<ServiceOptionContractFees> contractFees = (List) ServiceOptionContractFeesLocalServiceUtil
                                    .dynamicQuery(contractFeesQuery);
                            if (contractFees.size() > 0)
                            {
                                // Contract specific service option fees are fetched from
                                // the ServiceOptionsContractFees system parameter
                                List<Long> defaultFeeTypeIndexes = Arrays.asList(
                                        FeeCategoryConstants.FeeCategory.SERVICE_PERIOD_FEE.getDefaultTypeIndex(),
                                        FeeCategoryConstants.FeeCategory.SERVICE_SETUP_FEE.getDefaultTypeIndex(),
                                        FeeCategoryConstants.FeeCategory.DEPOSIT_FEE.getDefaultTypeIndex());
                                for (ServiceOptionContractFees fees : contractFees)
                                {
                                    // Check if the fee is not a default fee
                                    if (!defaultFeeTypeIndexes.contains(fees.getFeeTypeIndex()))
                                    {
                                        String feeName = FeesTypeLocalServiceUtil.getFeesType(fees.getFeeTypeIndex()).getName();
                                        parameterMap.put(feeName,
                                                String.format("%.2f", Float.parseFloat(GetterUtil.get(String.valueOf(fees.getFeeAmount()), "0"))));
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


    private boolean isFilterSimTypeServices(DelegateContext ctx)
    {
        boolean filterSimTypeServices = Boolean.parseBoolean(ctx.getStringValue("filterSimTypeServices"));
        if (filterSimTypeServices)
        {
            if (ctx.containsKey("subscriberId"))
            {
                try
                {
                    Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getStringValue("subscriberId"));
                    return !subscriber.hasEsim();
                }
                catch (NoSuchSubscriberException | SystemException e)
                {
                    logger_.error("Subscriber does not exist");
                }
            }
        }
        return false;
    }


    private Map<String, String>[] filterSimTypeServices(Map<String, String>[] maps)
    {
        Set<String> simTypeServiceIndexes = new HashSet<>();
        Set<String> checkedServiceIndexes = new HashSet<>();
        List<Map<String, String>> filteredList = new ArrayList<>();
        for (Map<String, String> map : maps)
        {
            String serviceIndex = map.get("serviceIndex");
            // Check service type only once per serviceIndex
            if (!checkedServiceIndexes.contains(serviceIndex))
            {
                boolean isSimType = TagsAndTokensLocalServiceUtil.isTagAndTokenExists(Services.class.getName(), Long.parseLong(serviceIndex),
                        StringPoolExt.SIM_TYPE);
                if (isSimType)
                {
                    simTypeServiceIndexes.add(serviceIndex);
                }
                checkedServiceIndexes.add(serviceIndex);
            }
            // Add to filtered list if not a SIM type service
            if (!simTypeServiceIndexes.contains(serviceIndex))
            {
                filteredList.add(map);
            }
        }
        return filteredList.toArray(new Map[0]);
    }


    /**
     * Adds parameters to the service based on the provided inputs. This method constructs
     * a parameter string for service configuration by incorporating user transactions and
     * service identifiers.
     *
     * @param serviceParameters The service parameters to be updated.
     * @param users The subscriber to whom the service parameters belong.
     * @param optionName The name of the service option.
     * @param userTransaction The list of user transactions.
     * @param bundledInventory The bundled inventory string to be appended.
     * @param serviceIdentifiersMap The map of service identifiers.
     * @return The updated StringBuilder with added parameters.
     * @throws Exception if there is an error during the parameter addition process.
     *
     * @AIGeneratedComment.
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
            // Initializes a new StringBuilder instance for building string templates.
            // @AIGeneratedComment.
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


    /**
     * Retrieves the value of a specific column from the bundled inventory. This method
     * queries the inventory repository to obtain the value for the given column name.
     *
     * @param invr The inventory repository to query.
     * @param _columnName The name of the column whose value needs to be retrieved.
     * @return The value of the specified column as a string.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Retrieves an array of fee names associated with the given fee index. This method
     * parses the fee index to identify corresponding fee names in the system.
     *
     * @param index The fee index used to lookup fee names.
     * @return An array of fee names associated with the index.
     * @throws NumberFormatException if the index cannot be parsed as a number.
     * @throws PortalException if there is a portal-related exception during the lookup.
     * @throws SystemException if a system-level error occurs during the lookup.
     *
     * @AIGeneratedComment.
     */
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