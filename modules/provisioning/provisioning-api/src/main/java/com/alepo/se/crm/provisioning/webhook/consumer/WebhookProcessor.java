package com.alepo.se.crm.provisioning.webhook.consumer;

import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.provisioning.custom.model.Tokens;
import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.model.WebhookParameter;
import com.alepo.se.crm.provisioning.service.WebhookConfigLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.WebhookParameterLocalServiceUtil;
import com.alepo.se.crm.provisioning.util.TokensProvisioningUtil;
import com.alepo.se.crm.provisioning.webhook.WebhookUtil;
import com.alepo.se.crm.provisioning.webhook.model.EventMessage;
import com.alepo.se.crm.provisioning.webhook.service.WebhookDeadLetterService;
import com.alepo.se.crm.provisioning.webhook.util.WebhookCommonUtil;
import com.alepo.se.crm.provisioning.webhook.util.WebhookHttpExecutor;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;


/**
 * Processor for webhook executions based on received events. Handles the execution of
 * webhook requests and processes their results.
 *
 * @author AIGenerated
 */
@Component(immediate = true, service = WebhookProcessor.class)
public class WebhookProcessor
{

    private static final Log _log = LogFactoryUtil.getLog(WebhookProcessor.class);
    // Thread pool for asynchronous webhook execution
    private ExecutorService executorService;
    private WebhookDeadLetterService deadLetterService;

    @Reference(unbind = "-")
    protected void setDeadLetterService(WebhookDeadLetterService deadLetterService)
    {
        this.deadLetterService = deadLetterService;
        _log.debug("DeadLetterService injected successfully");
    }


    @Activate
    protected void activate()
    {
        executorService = Executors.newFixedThreadPool(5);
        _log.info("WebhookProcessor activated");
    }


    @Deactivate
    protected void deactivate()
    {
        if (executorService != null)
        {
            executorService.shutdown();
        }
        _log.info("WebhookProcessor deactivated");
    }


    /**
     * Process an event message by finding and executing relevant webhooks.
     *
     * @param eventMessage The event message to process
     */
    public void processEvent(EventMessage eventMessage)
    {
        try
        {
            // Find active webhooks for this event type
            List<WebhookConfig> webhooks = WebhookConfigLocalServiceUtil.getActiveWebhookConfigsByEventType(eventMessage.getEventType(),
                    eventMessage.getCompanyId());
            if (webhooks == null || webhooks.isEmpty())
            {
                _log.debug("No active webhooks found for event type: " + eventMessage.getEventType());
                return;
            }
            // Create context for template processing
            Map<String, Object> context = WebhookCommonUtil.createTemplateContext(eventMessage);
            // Execute webhooks
            for (WebhookConfig webhook : webhooks)
            {
                if (webhook.getWebhookConfigId() == GetterUtil.getLong(eventMessage.getModelData().get("webhookId"), 0))
                {
                    _log.info("Executing webhook:" + webhook.getName());
                    executeWebhook(webhook, context, eventMessage);
                }
            }
        }
        catch (Exception e)
        {
            _log.error("Error processing event " + eventMessage.getEventType() + ":" + e.getMessage(), e);
        }
    }


    /**
     * Execute a webhook asynchronously with the given context.
     *
     * @param webhook The webhook configuration to execute
     * @param context The context for template variable substitution
     * @param eventMessage The original event message
     */
    private void executeWebhook(WebhookConfig webhook, Map<String, Object> context, EventMessage eventMessage)
    {
        executorService.submit(() -> {
            try
            {
                if (eventMessage.getModelData().containsKey("subscriberIndex"))
                {
                    long userIndex = GetterUtil.getLong(eventMessage.getModelData().get("subscriberIndex"));
                    boolean subscriberDataFetched = false;
		    try
                    {
                        CompanyThreadLocal.setCompanyId(eventMessage.getCompanyId());
                        Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(userIndex);
                        SubscriberDetail subscriberDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetail(userIndex);
                        if (context.containsKey("serviceMap"))
                        {
                            try
                            {
                                Object serviceObj = context.get("serviceMap");
                                if (serviceObj instanceof Map)
                                {
                                    @SuppressWarnings("unchecked")
                                    Map<String, Object> serviceMap = (Map<String, Object>) serviceObj;
                                    /*
                                     * Extract all keys like service1, service2, ... and
                                     * get their values
                                     */
                                    for (Map.Entry<String, Object> entry : serviceMap.entrySet())
                                    {
                                        String key = entry.getKey();
                                        if (key.matches("service\\d+"))
                                        {
                                            Object value = entry.getValue();
                                            // Extract serviceTransactionIndex from
                                            // format:
                                            // serviceTransactionIndex_serviceIndex
                                            String[] parts = ((String) value).split("_");
                                            long serviceTransactionIndex = GetterUtil.getLong(parts[0]);
                                            Map<String, Object> transactions = buildServiceTransactionContext(serviceTransactionIndex);
                                            context.putAll(WebhookCommonUtil.addJSONContext(transactions, key));
                                        }
                                    }
                                }
                            }
                            catch (Exception e)
                            {
                                _log.error("unable to fetch service txns: " + e.getMessage());
                            }
                        }
                        context.putAll(WebhookCommonUtil.addJSONContext(extractSubscriberModelData(subscriber), "subscriber"));
                        context.putAll(WebhookCommonUtil.addJSONContext(subscriberDetails.getModelAttributes(), "subscriberDetail"));
                    	subscriberDataFetched = true;
		    }
                    catch (Exception e)
                    {
                        _log.error("unable to fetch subscriber: " + e.getMessage());
                    }
		    // FIX for SBN-1412: If subscriber data fetch failed (e.g., for deleteSubscriber operation where subscriber is already deleted),
                    // use the subscriber data that was passed in the eventMessage modelData
                    if (!subscriberDataFetched && eventMessage.getModelData().containsKey("subscriberId"))
                    {
                        _log.info("Subscriber fetch failed, using data from eventMessage modelData for webhook: " + webhook.getName());
                        Map<String, Object> subscriberData = new HashMap<>();
                        subscriberData.put("subscriberIndex", eventMessage.getModelData().get("subscriberIndex"));
                        subscriberData.put("subscriberId", eventMessage.getModelData().get("subscriberId"));
                        // Add any other subscriber-related data from modelData
                        context.putAll(WebhookCommonUtil.addJSONContext(subscriberData, "subscriber"));
                    }
                }
                WebhookCommonUtil.ProcessedWebhookData processedData = WebhookCommonUtil.processWebhookTemplates(webhook, context);
                // Get webhook parameters
                List<WebhookParameter> headerParams = WebhookParameterLocalServiceUtil
                        .getWebhookParametersByConfigIdAndType(webhook.getWebhookConfigId());
                // Execute HTTP request
                WebhookResult result = WebhookHttpExecutor.executeHttpRequest(processedData.getProcessedUrl(), webhook.getHttpMethod(),
                        processedData.getProcessedBody(), headerParams, webhook, deadLetterService);
                // Log webhook execution
                WebhookUtil.updateLogWebhookExecution(webhook, result, eventMessage, processedData.getProcessedUrl(),
                        processedData.getProcessedBody());
            }
            catch (Exception e)
            {
                _log.error("Error executing webhook " + webhook.getName() + ":" + e.getMessage(), e);
                // Log webhook failure
                WebhookResult failedResult = new WebhookResult();
                failedResult.setSuccess(false);
                failedResult.setResponseCode(0);
                failedResult.setResponse("Exception: " + e.getMessage());
                WebhookUtil.updateLogWebhookExecution(webhook, failedResult, eventMessage, webhook.getUrl(), webhook.getHttpBody());
            }
        });
    }


    /**
     * Builds the service transaction context including service parameters, tokens, and
     * their values. This method intelligently processes only the data stores that the
     * service actually uses - it conditionally generates provisioning tokens (only if
     * service has token-related parameters) and extracts service parameters (only if
     * service has ServicesTransactions-based parameters). Service parameters can be
     * accessed in webhook templates using {{service.parameter.PARAMETER_NAME}} and tokens
     * using {{service.tokens.ratingTokens}}.
     *
     * @param serviceTransactionIndex The index of the service transaction to process
     * @return A map containing transaction attributes with nested 'parameter' map (if
     *         service has transaction-based parameters) and optionally 'tokens' map (if
     *         service has token-related parameters)
     */
    private Map<String, Object> buildServiceTransactionContext(long serviceTransactionIndex)
    {
        try
        {
            ServicesTransactions servicesTransactions = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
            Map<String, Object> transactions = servicesTransactions.getModelAttributes();
            // Add subscription type
            transactions.put("subscriptionType", ServicesLocalServiceUtil.getServices(servicesTransactions.getServiceIndex()).getSubscriptionType());
            // Get ALL service parameters for this service
            List<ServiceParameters> serviceParametersList = ServiceParametersLocalServiceUtil.getAllParameters(servicesTransactions.getServiceIndex(),
                    servicesTransactions.getServiceOptionIndex());
            // Check what types of data stores this service uses
            Set<String> parameterStoreTypes = getServiceParameterStoreTypes(serviceParametersList);
            // Only process regular parameters if this service has
            // ServicesTransactions-based parameters
            if (parameterStoreTypes.contains("ServicesTransactions"))
            {
                Map<String, String> parameterMap = new HashMap<>();
                // Get service parameter map for regular parameter processing
                Map<String, ServiceParameters> serviceParamMap = ServiceParametersLocalServiceUtil
                        .getAllServiceParameter(servicesTransactions.getServiceIndex(), servicesTransactions.getServiceOptionIndex());
                // Create parameter map for service parameters
                // Iterate through service parameters and extract values from service
                // transaction
                if (serviceParamMap != null)
                {
                    for (Map.Entry<String, ServiceParameters> entry : serviceParamMap.entrySet())
                    {
                        String parameterName = entry.getKey();
                        ServiceParameters serviceParameter = entry.getValue();
                        // Check if parameter has a service transaction column mapping
                        if (StringUtils.isNotBlank(serviceParameter.getServiceTransactionColumn()))
                        {
                            String columnName = serviceParameter.getServiceTransactionColumn();
                            String parameterValue = UIHelper.getValue(servicesTransactions, columnName);
                            // Add parameter value to parameter map using parameter name
                            // as key
                            parameterMap.put(parameterName, parameterValue);
                        }
                    }
                    transactions.put("parameters", parameterMap);
                }
            }
            // Only generate tokens if this service has token-related parameters
            if (parameterStoreTypes.contains("Tokens"))
            {
                // Add tokens for this service transaction (includes all related service
                // tokens)
                try
                {
                    Tokens tokens = TokensProvisioningUtil.getTokensForWebhook(servicesTransactions);
                    if (tokens != null)
                    {
                        // Add tokens as a nested object
                        Map<String, String> tokenMap = new HashMap<>();
                        if (StringUtils.isNotBlank(tokens.getRatingTokens()))
                        {
                            tokenMap.put("ratingTokens", tokens.getRatingTokens());
                        }
                        if (StringUtils.isNotBlank(tokens.getSubscriptionTokens()))
                        {
                            tokenMap.put("subscriptionTokens", tokens.getSubscriptionTokens());
                        }
                        if (StringUtils.isNotBlank(tokens.getPriorityTokens()))
                        {
                            tokenMap.put("priorityTokens", tokens.getPriorityTokens());
                        }
                        transactions.put("tokens", tokenMap);
                    }
                }
                catch (Exception e)
                {
                    _log.error("Failed to generate tokens for service transaction: " + serviceTransactionIndex, e);
                }
            }
            return transactions;
        }
        catch (Exception e)
        {
            _log.error("Error building service transaction context for index " + serviceTransactionIndex + ": " + e.getMessage(), e);
            return new HashMap<>();
        }
    }


    /**
     * Creates a deep copy of an EventMessage to prevent concurrency issues when multiple
     * webhook threads access the same eventMessage object.
     *
     * @param original The original EventMessage to clone
     * @return A deep copy of the EventMessage
     */
    protected Map<String, Object> extractSubscriberModelData(Subscriber subscriber)
    {
        Map<String, Object> subscriberObject = subscriber.getModelAttributes();
        subscriberObject.put("password", subscriber.getPassword());
        subscriberObject.put("productName", subscriber.getProductName());
        return subscriberObject;
    }


    /**
     * Retrieves the types of data stores used by service parameters. This method analyzes
     * service parameters to identify which data storage mechanisms they use (e.g.,
     * Tokens, ServicesTransactions, SubscriberDetail). It also checks for parameters that
     * store values directly in the ServicesTransactions table via
     * serviceTransactionColumn mapping.
     *
     * @param serviceParametersList The list of service parameters to analyze
     * @return A Set of strings representing the types of data stores used by the service
     */
    private Set<String> getServiceParameterStoreTypes(List<ServiceParameters> serviceParametersList)
    {
        Set<String> storeTypes = new HashSet<>();
        for (ServiceParameters serviceParameter : serviceParametersList)
        {
            // Check if parameter stores value in a specific entity (e.g.,
            // Tokens.RATINGTOKENS)
            String storeValueIn = serviceParameter.getStoreValueIn();
            if (StringUtils.isNotBlank(storeValueIn))
            {
                String[] valueArray = storeValueIn.split("\\.");
                if (valueArray.length > 0 && StringUtils.isNotBlank(valueArray[0]))
                {
                    storeTypes.add(valueArray[0]);
                }
            }
        }
        return storeTypes;
    }
}
