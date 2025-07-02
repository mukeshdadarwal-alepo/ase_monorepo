package com.alepo.se.crm.provisioning.webhook.consumer;

import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.model.WebhookParameter;
import com.alepo.se.crm.provisioning.service.WebhookConfigLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.WebhookParameterLocalServiceUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.provisioning.webhook.WebhookUtil;
import com.alepo.se.crm.provisioning.webhook.model.EventMessage;
import com.alepo.se.crm.provisioning.webhook.service.WebhookDeadLetterService;
import com.alepo.se.crm.provisioning.webhook.util.WebhookCommonUtil;
import com.alepo.se.crm.provisioning.webhook.util.WebhookHttpExecutor;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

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
            // Tag filtering is now done in the producer (EventMessageProducer)
            // to avoid producing unnecessary messages
            // Create context for template processing
            Map<String, Object> context = WebhookCommonUtil.createTemplateContext(eventMessage);
            // Execute webhooks
            for (WebhookConfig webhook : webhooks)
            {
                if (webhook.getWebhookConfigId() == GetterUtil.getLong(eventMessage.getModelData().get("webhookId"), 0))
                    executeWebhook(webhook, context, eventMessage);
            }
        }
        catch (Exception e)
        {
            _log.error("Error processing event: " + e.getMessage(), e);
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
                // Process templates
                if (eventMessage.getModelData().containsKey("subscriberIndex"))
                {
                    long userIndex = GetterUtil.getLong(eventMessage.getModelData().get("subscriberIndex"));
                    try
                    {
                        CompanyThreadLocal.setCompanyId(eventMessage.getCompanyId());
                        SubscriberDetail details = SubscriberDetailLocalServiceUtil.getSubscriberDetail(userIndex);
                        if (context.containsKey("service"))
                        {
                            try
                            {
                                JSONObject serviceObject = JSONFactoryUtil.getJSONFactory().createJSONObject(String.valueOf(context.get("service")));
                                if (serviceObject != null)
                                {
                                    // Extract all keys like service1, service2, ... and
                                    // get
                                    // their values
                                    java.util.Iterator<String> keys = serviceObject.keys();
                                    while (keys.hasNext())
                                    {
                                        String key = keys.next();
                                        if (key.matches("service\\d+"))
                                        {
                                            Object value = serviceObject.get(key);
                                            // You can process the value here as needed
                                            ServicesTransactions servicesTransactions = ServicesTransactionsLocalServiceUtil
                                                    .getServicesTransactions(GetterUtil.getLong(value));
                                            Map<String, Object> transactions = servicesTransactions.getModelAttributes();
                                            transactions.put("subscriptionType", ServicesLocalServiceUtil
                                                    .getServices(servicesTransactions.getServiceIndex()).getSubscriptionType());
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
                        context.putAll(WebhookCommonUtil.addJSONContext(details.getModelAttributes(), "subscriberDetails"));
                    }
                    catch (Exception e)
                    {
                        _log.error("unable to fetch subscriber: " + e.getMessage());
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
                _log.error("Error executing webhook: " + e.getMessage(), e);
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
     * @deprecated Tag filtering has been moved to EventMessageProducer to avoid producing unnecessary messages.
     * This method is kept for backward compatibility but is no longer used.
     * 
     * Filter webhooks based on service tags configured in webhook filter. If no service
     * tags filter is configured, webhook triggers for all services. If service tags
     * filter is configured, webhook only triggers if any of the service's tags match.
     *
     * @param webhooks List of webhooks to filter
     * @param eventMessage Event message containing service information
     * @return Filtered list of webhooks
     */
    @Deprecated
    private List<WebhookConfig> filterWebhooksByServiceTags(List<WebhookConfig> webhooks, EventMessage eventMessage)
    {
        List<WebhookConfig> filteredWebhooks = new ArrayList<>();
        for (WebhookConfig webhook : webhooks)
        {
            try
            {
                // If no service tags filter configured, include webhook
                if (Validator.isNull(webhook.getServiceTags()) || webhook.getServiceTags().trim().isEmpty())
                {
                    filteredWebhooks.add(webhook);
                    continue;
                }
                // Parse webhook service tags filter (comma-separated)
                Set<String> webhookTags = parseServiceTags(webhook.getServiceTags());
                if (webhookTags.isEmpty())
                {
                    filteredWebhooks.add(webhook);
                    continue;
                }
                // Get service tags from event message
                Set<String> eventServiceTags = getEventServiceTags(eventMessage);
                // Check if any webhook tag matches any service tag
                if (eventServiceTags.stream().anyMatch(webhookTags::contains))
                {
                    filteredWebhooks.add(webhook);
                    _log.debug("Webhook " + webhook.getName() + " matches service tags: " + eventServiceTags);
                }
                else
                {
                    _log.debug("Webhook " + webhook.getName() + " does not match service tags. Webhook tags: " + webhookTags + ", Service tags: "
                            + eventServiceTags);
                }
            }
            catch (Exception e)
            {
                // If error in filtering, include webhook to avoid missing notifications
                _log.error("Error filtering webhook " + webhook.getName() + " by service tags: " + e.getMessage(), e);
                filteredWebhooks.add(webhook);
            }
        }
        return filteredWebhooks;
    }


    /**
     * @deprecated Tag filtering has been moved to EventMessageProducer.
     * Parse comma-separated service tags from webhook configuration.
     *
     * @param serviceTagsStr Comma-separated service tags string
     * @return Set of trimmed service tags
     */
    @Deprecated
    private Set<String> parseServiceTags(String serviceTagsStr)
    {
        if (Validator.isNull(serviceTagsStr))
        {
            return new HashSet<>();
        }
        return Arrays.stream(StringUtil.split(serviceTagsStr.trim(), ',')).map(String::trim).filter(tag -> !tag.isEmpty())
                .collect(Collectors.toSet());
    }


    /**
     * @deprecated Tag filtering has been moved to EventMessageProducer.
     * Extract service tags from event message for service-related events.
     *
     * @param eventMessage Event message
     * @return Set of service tags associated with the event
     */
    @Deprecated
    private Set<String> getEventServiceTags(EventMessage eventMessage)
    {
        Set<String> serviceTags = new HashSet<>();
        try
        {
            // Check if this is a service-related event
            if (!isServiceRelatedEvent(eventMessage.getEventType()))
            {
                return serviceTags;
            }
            // Extract service indexes from event data
            Set<Long> serviceIndexes = extractServiceIndexes(eventMessage);
            // Get tags for each service
            for (Long serviceIndex : serviceIndexes)
            {
                List<String> tags = getServiceTags(serviceIndex);
                serviceTags.addAll(tags);
            }
        }
        catch (Exception e)
        {
            _log.error("Error extracting service tags from event: " + e.getMessage(), e);
        }
        return serviceTags;
    }


    /**
     * @deprecated Tag filtering has been moved to EventMessageProducer.
     * Check if the event type is service-related.
     *
     * @param eventType Event type string
     * @return true if service-related event
     */
    @Deprecated
    private boolean isServiceRelatedEvent(String eventType)
    {
        return eventType != null && eventType.startsWith("servicetransaction.");
    }


    /**
     * @deprecated Tag filtering has been moved to EventMessageProducer.
     * Extract service indexes from event message model data.
     *
     * @param eventMessage Event message
     * @return Set of service indexes
     */
    @Deprecated
    private Set<Long> extractServiceIndexes(EventMessage eventMessage)
    {
        Set<Long> serviceIndexes = new HashSet<>();
        Map<String, Object> modelData = eventMessage.getModelData();
        if (modelData == null)
        {
            return serviceIndexes;
        }
        // Check for direct serviceIndex in model data
        if (modelData.containsKey("serviceIndex"))
        {
            long serviceIndex = GetterUtil.getLong(modelData.get("serviceIndex"));
            if (serviceIndex > 0)
            {
                serviceIndexes.add(serviceIndex);
            }
        }
        // Check for serviceTransactionIndex and get serviceIndex from it
        if (modelData.containsKey("serviceTransactionIndex"))
        {
            try
            {
                long serviceTransactionIndex = GetterUtil.getLong(modelData.get("serviceTransactionIndex"));
                ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
                if (serviceTransaction != null && serviceTransaction.getServiceIndex() > 0)
                {
                    serviceIndexes.add((long) serviceTransaction.getServiceIndex());
                }
            }
            catch (Exception e)
            {
                _log.error("Error getting service index from service transaction: " + e.getMessage(), e);
            }
        }
        return serviceIndexes;
    }


    /**
     * @deprecated Tag filtering has been moved to EventMessageProducer.
     * Get service tags from tagsandtokens table for a given service index.
     *
     * @param serviceIndex Service index
     * @return List of service tags
     */
    @Deprecated
    private List<String> getServiceTags(Long serviceIndex)
    {
        List<String> tags = new ArrayList<>();
        try
        {
            String query = "SELECT TAG_TOKEN FROM tagsandtokens " + "WHERE ENTITY = 'com.alepo.se.crm.pc.model.Services' "
                    + "AND ENTITYINDEX = ? AND TYPE = 0";
            String[] filters = new String[]{String.valueOf(serviceIndex)};
            List<Object> results = CustomQueryLocalServiceUtil.queryResultSet(query, filters, null, null, 0, Integer.MAX_VALUE);
            for (Object result : results)
            {
                if (result instanceof Object[])
                {
                    Object[] row = (Object[]) result;
                    if (row.length > 0 && row[0] != null)
                    {
                        tags.add(row[0].toString());
                    }
                }
                else if (result != null)
                {
                    tags.add(result.toString());
                }
            }
        }
        catch (Exception e)
        {
            _log.error("Error retrieving service tags for serviceIndex " + serviceIndex + ": " + e.getMessage(), e);
        }
        return tags;
    }
}