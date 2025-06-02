package com.alepo.se.crm.provisioning.webhook.consumer;

import com.alepo.se.crm.pc.service.ServicesLocalServiceUtil;
import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.model.WebhookParameter;
import com.alepo.se.crm.provisioning.service.WebhookConfigLocalServiceUtil;
import com.alepo.se.crm.provisioning.service.WebhookParameterLocalServiceUtil;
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

import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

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
                        if (CompanyThreadLocal.getCompanyId() == 0)
                        {
                            CompanyThreadLocal.setCompanyId(eventMessage.getCompanyId());
                        }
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
}