/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.service.post;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.ServiceOptionContractFees;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceOptionsFees;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ServiceOptionContractFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsFeesLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The class ListAllServicesOfSubscriberPostProcessor extends an request processor to
 * process the service configurations of all the services for a subscriber.
 */
@Component(service = RequestProcessorAbstract.class)
public class ListAllServicesOfSubscriberPostProcessor extends RequestProcessorAbstract
{

    /**
     * Logger for ListAllServicesOfSubscriberPostProcessor class.
     */
    private final static Log logger = LogFactoryUtil.getLog(ListAllServicesOfSubscriberPostProcessor.class);
    /**
     * Instance of ServiceConfigurationsFacade for handling service configurations.
     */
    private static ServiceConfigurationsFacade serviceConfigurationsFacade = ServiceConfigurationsFacade.getInstance();


    /**
     * Constructor for ListAllServicesOfSubscriberPostProcessor.
     *
     * @throws AlepoCustomException if an Alepo-specific exception occurs
     */
    public ListAllServicesOfSubscriberPostProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the request to handle service configurations for a subscriber.
     *
     * @param ctx DelegateContext object containing the context for processing the request
     * @return DelegateResponse object with the processed request details
     */
    @SuppressWarnings("unchecked")
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        List<Map<String, String>> responseMap = new ArrayList<Map<String, String>>();
        Map<String, String>[] maps = (Map<String, String>[]) ctx.getValue("rowMap");
        for (int i = 0; i < maps.length; i++)
        {
            Map<String, String> tempMap = maps[i];
            long serviceOptionIndex = Long.valueOf(GetterUtil.get(tempMap.get("serviceOptionIndex"), "0"));
            String serviceName = GetterUtil.get(tempMap.get("serviceName"), "");
            String serviceIndex = GetterUtil.get(tempMap.get("serviceIndex"), "0");
            String userId = ctx.getStringValue("subscriberId");
            String serviceStatus = GetterUtil.get(tempMap.get("serviceStatus"), "0");
            int userContractIndex = GetterUtil.getInteger(tempMap.get("userContractIndex"), 0);
            long serviceTransactionIndex = Long.valueOf(GetterUtil.get(tempMap.get("serviceTransactionIndex"), "0"));
            try
            {
                tempMap.put("isContainsAlacarteTag", TagsAndTokensLocalServiceUtil.getTag(Long.valueOf(serviceIndex), Services.class)
                        .contains(ConfUtil.getInstance().getKeyValue("Misc", "alacarteServiceTag", "")) ? "true" : "false");
            }
            catch (NumberFormatException | SystemException e)
            {
                logger.error("Error while adding the alacarte tag info for service option index " + serviceOptionIndex + " : " + e.getMessage());
                e.printStackTrace();
            }
            addServiceOptionFees(tempMap, serviceOptionIndex, userContractIndex);
            updateServiceStatus(tempMap, serviceStatus);
            try
            {
                ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(serviceOptionIndex);
                if (!userId.isEmpty())
                {
                    addServiceParameters(tempMap, userId, serviceOptions);
                }
                addAlreadyPurchasedParameters(tempMap, serviceName, serviceOptions, serviceTransactionIndex);
            }
            catch (SystemException | PortalException e)
            {
                logger.error("Error while fetching the service options for the service option index " + serviceOptionIndex + " : " + e.getMessage());
                e.printStackTrace();
            }
            logger.info("Added the updated data for the service transaction with service transaction index " + serviceTransactionIndex
                    + " in the response.");
            responseMap.add(tempMap);
        }
        response.setValue("rowMap", responseMap.toArray(new Map[responseMap.size()]));
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }


    /**
     * Updates the service status based on the provided information.
     *
     * @param tempMap Map containing temporary data
     * @param serviceStatus Status of the service
     */
    private void updateServiceStatus(Map<String, String> tempMap, String serviceStatus)
    {
        tempMap.put("serviceStatus", String.valueOf(ServiceState.valueOf(Integer.valueOf(serviceStatus))));
    }


    /**
     * Adds parameters already purchased by the user to the provided map.
     *
     * @param tempMap Map containing temporary data
     * @param serviceName Name of the service
     * @param serviceOptions ServiceOptions object containing service options
     * @param serviceTransactionIndex Index of the service transaction
     */
    private void addAlreadyPurchasedParameters(Map<String, String> tempMap, String serviceName, ServiceOptions serviceOptions,
            long serviceTransactionIndex)
    {
        StringJoiner alreadyPurchasedParameters = new StringJoiner(";");
        alreadyPurchasedParameters.add(((serviceName + "_identifier").concat("=").concat(serviceTransactionIndex + "")));
        Map<String, ServiceParameters> serviceParamMap = null;
        ServicesTransactions servicesTransactions = null;
        try
        {
            serviceParamMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOptions);
            servicesTransactions = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
        }
        catch (NumberFormatException | PortalException | SystemException e)
        {
            e.printStackTrace();
        }
        for (Object paramKey : serviceParamMap.keySet().toArray())
        {
            ServiceParameters serviceParameters = serviceParamMap.get(paramKey);
            if (serviceParameters.getDisplayType() == 4)
            {
                logger.debug("Ignoring the parameter as displayType is hidden for the service parameter index: "
                        + serviceParameters.getServiceParameterIndex());
                continue;
            }
            if (!StringUtils.isEmpty(serviceParameters.getServiceTransactionColumn()))
            {
                String columnName = serviceParameters.getServiceTransactionColumn();
                String value = UIHelper.getValue(servicesTransactions, columnName);
                alreadyPurchasedParameters.add(serviceParameters.getParameterName().concat("=").concat(value));
            }
        }
        tempMap.put("alreadyPurchasedParameters", alreadyPurchasedParameters.toString());
    }


    /**
     * Adds service parameters for a user to the provided map.
     *
     * @param tempMap Map containing temporary data
     * @param userId User ID
     * @param serviceOptions ServiceOptions object containing service options
     */
    private void addServiceParameters(Map<String, String> tempMap, String userId, ServiceOptions serviceOptions)
    {
        try
        {
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(userId);
            Map<String, String> serviceIdentifiersMap = ServicesTransactionsLocalServiceUtil.getServiceIdentifiers(subscriber);
            Map<String, ServiceParameters> serviceParametersMap = ServiceParametersLocalServiceUtil.getAllServiceParameter(serviceOptions);
            StringBuilder bundledInventory = new StringBuilder();
            StringJoiner serviceParameters = new StringJoiner("@@");
            for (Object paramKey : serviceParametersMap.keySet().toArray())
            {
                serviceParameters.add(addParameter(serviceParametersMap.get(paramKey), subscriber, serviceOptions.getServiceOptionName(),
                        bundledInventory, serviceIdentifiersMap));
            }
            if (bundledInventory != null)
            {
                tempMap.put("bundledInventory", bundledInventory.toString());
            }
            tempMap.put("serviceParameters", serviceParameters.toString());
        }
        catch (Exception e)
        {
            logger.error("Error while adding the service parameters for the service option index " + serviceOptions.getServiceOptionIndex() + " : "
                    + e.getMessage());
            e.printStackTrace();
        }
    }


    /**
     * Adds a parameter based on service parameters and subscriber details.
     *
     * @param serviceParameter ServiceParameters object
     * @param subscriber Subscriber object containing subscriber details
     * @param serviceOptionName Service option name
     * @param bundledInventory Bundled inventory details
     * @param serviceIdentifiersMap Map containing service identifiers
     * @return String containing the added parameter details
     * @throws Exception If an exception occurs during parameter addition
     */
    private String addParameter(ServiceParameters serviceParameter, Subscriber subscriber, String serviceOptionName, StringBuilder bundledInventory,
            Map<String, String> serviceIdentifiersMap) throws Exception
    {
        String parameter = serviceConfigurationsFacade
                .addParam(serviceParameter, subscriber, serviceOptionName, bundledInventory, serviceIdentifiersMap).toString();
        return parameter;
    }


    /**
     * Adds service option fees to the provided map.
     *
     * @param tempMap Map containing temporary data
     * @param serviceOptionIndex Index of the service option
     * @param userContractIndex Index of the user contract
     */
    @SuppressWarnings({"unchecked", "serial", "rawtypes"})
    private void addServiceOptionFees(Map<String, String> tempMap, long serviceOptionIndex, int userContractIndex)
    {
        DynamicQuery serviceOptionFeesQuery = DynamicQueryFactoryUtil.forClass(ServiceOptionsFees.class)
                .add(PropertyFactoryUtil.forName("serviceOptionIndex").eq(serviceOptionIndex));
        List<ServiceOptionsFees> serviceOptionFeesList = null;
        try
        {
            serviceOptionFeesList = (List) ServiceOptionsFeesLocalServiceUtil.dynamicQuery(serviceOptionFeesQuery);
        }
        catch (SystemException e)
        {
            logger.error("Error while fetching the service option fees for the service option index " + serviceOptionIndex + " : " + e.getMessage());
            e.printStackTrace();
        }
        Map<String, String> defaultFeesMap = new HashMap<String, String>()
        {

            {
                put("10", "periodFees");
                put("11", "setUpFees");
                put("18", "depositFees");
            }
        };
        for (ServiceOptionsFees fees : serviceOptionFeesList)
        {
            if (fees != null)
            {
                long feeTypeIndex = fees.getFeeTypeIndex();
                String[] feesNameAndGlCode = getFeesNameAndGlCodeFromFeeIndex(feeTypeIndex);
                String feeName = defaultFeesMap.containsKey(String.valueOf(feeTypeIndex))
                        ? defaultFeesMap.get(String.valueOf(feeTypeIndex))
                        : feesNameAndGlCode[0];
                String feeAmount = GetterUtil.get(String.valueOf(fees.getFeeAmount()), "0");
                if (userContractIndex != 0)
                {
                    ServiceOptionContractFees contractFee = null;
                    try
                    {
                        contractFee = ServiceOptionContractFeesLocalServiceUtil.findByContractSpecificFee(serviceOptionIndex,
                                Long.valueOf(feesNameAndGlCode[1]), userContractIndex);
                        if (contractFee != null)
                        {
                            logger.debug(
                                    "Overriding the service option fees to service option contract fees for the fees type index " + feeTypeIndex);
                            feeAmount = GetterUtil.get(String.valueOf(contractFee.getFeeAmount()), "0");
                        }
                    }
                    catch (NumberFormatException | SystemException e)
                    {
                        logger.error("Error while fetching the service option contract fees for the service option index " + serviceOptionIndex
                                + " and contract index " + userContractIndex + " : " + e.getMessage());
                        e.printStackTrace();
                    }
                }
                tempMap.put(feeName, feeAmount);
            }
        }
        tempMap.remove("userContractIndex");
    }


    /**
     * Retrieves fees name and GL code from the provided fee index.
     *
     * @param feeTypeIndex Index of the fee type
     * @return String array containing fee name and GL code
     */
    private String[] getFeesNameAndGlCodeFromFeeIndex(long feeTypeIndex)
    {
        String[] feeNameAndFeeIndex = new String[2];
        try
        {
            feeNameAndFeeIndex = serviceConfigurationsFacade.getFeesNameAndGlCodeFromFeeIndex(feeTypeIndex);
        }
        catch (PortalException | SystemException e)
        {
            logger.error("Error while fetching the feestype for the fee type index " + feeTypeIndex + " : " + e.getMessage());
            e.printStackTrace();
        }
        return feeNameAndFeeIndex;
    }
}
