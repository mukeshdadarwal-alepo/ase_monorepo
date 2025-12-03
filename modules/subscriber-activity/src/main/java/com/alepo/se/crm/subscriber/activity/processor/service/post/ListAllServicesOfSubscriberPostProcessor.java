package com.alepo.se.crm.subscriber.activity.processor.service.post;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.model.Services;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.subscriber.enums.ServiceState;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The ListAllServicesOfSubscriberPostProcessor class handles the post-processing of
 * requests to list all services of a subscriber.
 *
 * This class extends RequestProcessorAbstract and is responsible for implementing the
 * logic required to augment and finalize the response after the initial processing of
 * listing services. It may involve additional data enrichment, filtering, or formatting
 * to meet the specific needs of the request.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ListAllServicesOfSubscriberPostProcessor extends RequestProcessorAbstract
{

    private final static Log logger = LogFactoryUtil.getLog(ListAllServicesOfSubscriberPostProcessor.class);
    private static ServiceConfigurationsFacade serviceConfigurationsFacade = ServiceConfigurationsFacade.getInstance();


    /**
     * Constructor for ListAllServicesOfSubscriberPostProcessor. It initializes the
     * post-processor which is responsible for post-processing the list of all services
     * for a subscriber. This may involve additional data fetching and transformation
     * specific to the business logic.
     *
     * @throws AlepoCustomException if there is an issue during the initialization
     *             process.
     *
     * @AIGeneratedComment.
     */
    public ListAllServicesOfSubscriberPostProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @SuppressWarnings("unchecked")
    /**
     * Processes the incoming request and generates a response based on the delegate
     * context. This method orchestrates the overall workflow for handling a request to
     * list all services of a subscriber.
     *
     * @param ctx The delegate context containing request information and necessary data
     *            to process the request.
     * @return The response object containing the result of the request processing.
     *
     * @AIGeneratedComment.
     */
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
                addServiceIdentifier(tempMap, serviceTransactionIndex);
            }
            catch (SystemException | PortalException e)
            {
                logger.error("Error while fetching the service options for the service option index " + serviceOptionIndex + " : " + e.getMessage());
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
     * Adds the service identifier to the response map for a specific service transaction.
     * The service identifier is retrieved from the subscription identifier table and
     * formatted as "IDENTIFIERVALUE-IDENTIFIERKEY".
     *
     * @param tempMap The map where service identifier is to be added.
     * @param serviceTransactionIndex The index of the service transaction.
     */
    private void addServiceIdentifier(Map<String, String> tempMap, long serviceTransactionIndex)
    {
        try
        {
            ServicesTransactions servicesTransactions = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
            long subscriptionIdentifierIndex = servicesTransactions.getSubscriptionIdentifierIndex();
            if (subscriptionIdentifierIndex > 0)
            {
                SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                        .getSubscriptionIdentifier(subscriptionIdentifierIndex);
                if (subscriptionIdentifier != null)
                {
                    String identifierValue = subscriptionIdentifier.getIdentifierValue();
                    String identifierKey = subscriptionIdentifier.getIdentifierKey();
                    if (!StringUtils.isEmpty(identifierValue) && !StringUtils.isEmpty(identifierKey))
                    {
                        tempMap.put("serviceIdentifier", identifierValue + "-" + identifierKey);
                        logger.debug("Added service identifier [" + identifierValue + "-" + identifierKey + "] for service transaction "
                                + serviceTransactionIndex);
                    }
                    else
                    {
                        logger.debug("Identifier value or key is empty for subscription identifier index " + subscriptionIdentifierIndex);
                    }
                }
                else
                {
                    logger.debug("No subscription identifier found for index " + subscriptionIdentifierIndex);
                }
            }
            else
            {
                logger.debug("No subscription identifier index found for service transaction " + serviceTransactionIndex);
            }
        }
        catch (SystemException | PortalException e)
        {
            logger.error(
                    "Error while adding the service identifier for service transaction index " + serviceTransactionIndex + " : " + e.getMessage());
        }
    }


    /**
     * Updates the service status in the provided map. This method is used to set the
     * current status of a service within the temporary map.
     *
     * @param tempMap The map where service status is to be updated.
     * @param serviceStatus The status to be set for the service.
     *
     * @AIGeneratedComment.
     */
    private void updateServiceStatus(Map<String, String> tempMap, String serviceStatus)
    {
        tempMap.put("serviceStatus", String.valueOf(ServiceState.valueOf(Integer.valueOf(serviceStatus))));
    }


    /**
     * Adds parameters for services already purchased by the user to the temporary map.
     * This method is used to track already purchased service options and their associated
     * parameters.
     *
     * @param tempMap The map where already purchased parameters are to be added.
     * @param serviceName The name of the service.
     * @param serviceOptions The service options to check for already purchased items.
     * @param serviceTransactionIndex The index of the service transaction.
     *
     * @AIGeneratedComment.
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
            logger.error("Error occurred: " + e.getMessage());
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
     * Adds service parameters to the temporary map for a specific user and service
     * options. This method processes service options and extracts parameters that are
     * relevant to the user.
     *
     * @param tempMap The map where service parameters are to be added.
     * @param userId The user identifier for whom the service parameters are added.
     * @param serviceOptions The service options containing the parameters to be added.
     *
     * @AIGeneratedComment.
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
        }
    }


    /**
     * Adds a service parameter to the bundled inventory string builder and updates the
     * service identifiers map. This method constructs parameter strings based on the
     * service options and subscriber details.
     *
     * @param serviceParameter The service parameter to be added.
     * @param subscriber The subscriber to which the service parameter is associated.
     * @param serviceOptionName The name of the service option.
     * @param bundledInventory The string builder for the bundled inventory.
     * @param serviceIdentifiersMap The map of service identifiers to be updated.
     * @return The updated bundled inventory string.
     * @throws Exception if there is an error while adding the parameter.
     *
     * @AIGeneratedComment.
     */
    private String addParameter(ServiceParameters serviceParameter, Subscriber subscriber, String serviceOptionName, StringBuilder bundledInventory,
            Map<String, String> serviceIdentifiersMap) throws Exception
    {
        String parameter = serviceConfigurationsFacade
                .addParam(serviceParameter, subscriber, serviceOptionName, bundledInventory, serviceIdentifiersMap).toString();
        return parameter;
    }


    /**
     * Adds the service option fees to the provided map for a specific service option and
     * user contract. The fees are retrieved based on the service option index and user
     * contract index.
     *
     * @param tempMap The map where service option fees are to be added.
     * @param serviceOptionIndex The index of the service option whose fees are to be
     *            added.
     * @param userContractIndex The index of the user contract for which fees are to be
     *            added.
     *
     * @AIGeneratedComment.
     */
    private void addServiceOptionFees(Map<String, String> tempMap, long serviceOptionIndex, int userContractIndex)
    {
        try
        {
            ServiceConfigurationsFacade.getInstance().fetchCompleteServiceOptionFees(serviceOptionIndex, userContractIndex, tempMap);
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Error while fetching the service option fees for the service option index " + serviceOptionIndex + " : " + e.getMessage());
        }
        tempMap.remove("userContractIndex");
    }
}
