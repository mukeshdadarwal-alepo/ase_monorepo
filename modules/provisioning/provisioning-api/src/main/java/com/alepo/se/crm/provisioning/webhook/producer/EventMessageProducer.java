package com.alepo.se.crm.provisioning.webhook.producer;

import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalService;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.provisioning.model.WebhookConfig;
import com.alepo.se.crm.provisioning.model.WebhookExecutionLog;
import com.alepo.se.crm.provisioning.service.WebhookConfigLocalServiceUtil;
import com.alepo.se.crm.provisioning.webhook.WebhookConstants;
import com.alepo.se.crm.provisioning.webhook.WebhookUtil;
import com.alepo.se.crm.provisioning.webhook.consumer.WebhookProcessor;
import com.alepo.se.crm.provisioning.webhook.consumer.WebhookResult;
import com.alepo.se.crm.provisioning.webhook.model.DeadLetterMessage;
import com.alepo.se.crm.provisioning.webhook.model.EventMessage;
import com.alepo.se.crm.provisioning.webhook.util.WebhookCommonUtil;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.JMSException;
import javax.jms.MessageProducer;
import javax.jms.Queue;
import javax.jms.Session;
import javax.jms.TextMessage;

import org.apache.activemq.ActiveMQConnectionFactory;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.component.annotations.ReferenceCardinality;
import org.osgi.service.component.annotations.ReferencePolicy;
import org.osgi.service.component.annotations.ReferencePolicyOption;


/**
 * Service for publishing event messages to ActiveMQ. This service handles the connection
 * and publishing logic for model events.
 *
 * @author AIGenerated
 */
@Component(immediate = true, property = {"messaging.event.queue=event_message_queue"}, service = EventMessageProducer.class)
public class EventMessageProducer
{

    private static final Log _log = LogFactoryUtil.getLog(EventMessageProducer.class);
    private ConnectionFactory connectionFactory;
    private Connection connection;
    private Session session;
    private Map<String, MessageProducer> producerMap;
    private static volatile boolean isCleaning;
    private static volatile boolean isInitializing;
    private static final Object MUTEX = new Object();
    private static final Object MUTEX_INIT = new Object();
    private String activeMQUrl;
    // Adding reference to WebhookProcessor for direct processing when queue is
    // unavailable
    @Reference
    private volatile WebhookProcessor webhookProcessor;
    // Flag to control direct processing fallback behavior
    private boolean enableDirectProcessingFallback = true;
    // Flag to control dead letter queue behavior
    private boolean enableDeadLetterQueue = true;
    @Reference(
            service = SystemConfigurationsLocalService.class, cardinality = ReferenceCardinality.MANDATORY, policy = ReferencePolicy.STATIC,
            policyOption = ReferencePolicyOption.GREEDY, bind = "setSystemConfigurationsLocalService")
    private volatile SystemConfigurationsLocalService systemConfigurationsLocalService;

    protected void setSystemConfigurationsLocalService(SystemConfigurationsLocalService systemConfigurationsLocalService)
    {
        this.systemConfigurationsLocalService = systemConfigurationsLocalService;
        checkAndInitializeProducers();
    }


    @Activate
    @Modified
    protected void activate()
    {
        if (systemConfigurationsLocalService != null)
        {
            checkAndInitializeProducers();
        }
    }


    /**
     * Checks the current state of producers and initializes them if necessary. This
     * method ensures that all required producers are ready for sending messages.
     */
    private void checkAndInitializeProducers()
    {
        Map<String, String> configuration = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "NotificationFW");
        String configUrl = configuration.get("activemq.url");
        if (configUrl == null || configUrl.trim().isEmpty())
        {
            _log.error("ActiveMQ URL configuration is missing");
            return;
        }
        if (activeMQUrl != null && configUrl.equalsIgnoreCase(activeMQUrl))
        {
            if (producerMap == null || producerMap.isEmpty())
            {
                initializeJMSResources();
            }
        }
        else
        {
            activeMQUrl = configUrl;
            initializeJMSResources();
        }
    }


    private void initializeJMSResources()
    {
        if (!isInitializing)
        {
            synchronized (MUTEX_INIT)
            {
                if (!isInitializing)
                {
                    doCleanup();
                    isInitializing = true;
                    producerMap = Collections.synchronizedMap(new HashMap<String, MessageProducer>());
                    try
                    {
                        // Initialize ActiveMQ connection
                        connectionFactory = new ActiveMQConnectionFactory(ActiveMQConnectionFactory.DEFAULT_USER,
                                ActiveMQConnectionFactory.DEFAULT_PASSWORD, activeMQUrl);
                        _log.info("Connecting to ActiveMQ URL: " + activeMQUrl);
                        connection = connectionFactory.createConnection();
                        connection.start();
                        // Create session
                        session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
                        // Create default queue producer
                        createProducer(WebhookConstants.DEFAULT_QUEUE_NAME);
                        // Create dead letter queue producer
                        createProducer(WebhookConstants.DEAD_LETTER_QUEUE_NAME);
                        _log.info("EventMessageProducer initialized successfully");
                        isInitializing = false;
                    }
                    catch (Exception e)
                    {
                        _log.error("Failed to initialize EventMessageProducer: " + e.getMessage(), e);
                        doCleanup();
                    }
                    isInitializing = false;
                }
            }
        }
    }


    /**
     * Creates a producer for the specified queue name.
     *
     * @param queueName The name of the queue for which to create a producer
     * @throws Exception if there is an error creating the producer
     */
    private void createProducer(String queueName) throws Exception
    {
        if (session != null)
        {
            Queue queue = session.createQueue(queueName);
            MessageProducer producer = session.createProducer(queue);
            producerMap.put(queueName, producer);
            _log.debug("Created producer for queue: " + queueName);
        }
    }


    /**
     * Gets a producer for the specified queue name, creating one if it doesn't exist.
     *
     * @param queueName The name of the queue
     * @return The message producer for the queue
     * @throws Exception if there is an error getting or creating the producer
     */
    private MessageProducer getProducer(String queueName) throws Exception
    {
        if (!producerMap.containsKey(queueName))
        {
            try
            {
                createProducer(queueName);
            }
            catch (javax.jms.IllegalStateException e)
            {
                closeProducer(queueName);
                closeSession();
                createSession();
                createProducer(queueName);
            }
        }
        return producerMap.get(queueName);
    }


    /**
     * Creates a new session for the existing connection.
     *
     * @throws Exception if there is an error creating the session
     */
    private void createSession() throws Exception
    {
        if (connection != null)
        {
            session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
        }
    }


    private void doCleanup()
    {
        if (!isCleaning && !isInitializing)
        {
            synchronized (MUTEX)
            {
                if (!isCleaning && !isInitializing)
                {
                    isCleaning = true;
                    _log.info("Cleanup on producers invoked");
                    if (producerMap != null)
                    {
                        for (Iterator<String> iterator = producerMap.keySet().iterator(); iterator.hasNext();)
                        {
                            String queueName = iterator.next();
                            closeProducer(producerMap.get(queueName));
                        }
                        producerMap.clear();
                    }
                    producerMap = null;
                    closeSession();
                    closeConnection();
                    _log.info("Cleanup done...");
                    isCleaning = false;
                }
            }
        }
    }


    /**
     * Closes the producer for the specified queue name.
     *
     * @param queueName The name of the queue whose producer should be closed
     */
    private void closeProducer(String queueName)
    {
        if (producerMap != null && producerMap.containsKey(queueName))
        {
            closeProducer(producerMap.get(queueName));
            producerMap.remove(queueName);
        }
    }


    /**
     * Closes the specified message producer.
     *
     * @param producer The producer to close
     */
    private void closeProducer(MessageProducer producer)
    {
        try
        {
            if (producer != null)
            {
                _log.info("Closing producer " + producer);
                producer.close();
            }
        }
        catch (Exception e)
        {
            _log.error("Error closing producer: " + e.getMessage(), e);
        }
    }


    /**
     * Closes the JMS session.
     */
    private void closeSession()
    {
        try
        {
            if (session != null)
            {
                session.close();
                session = null;
            }
        }
        catch (Exception e)
        {
            _log.error("Error closing session: " + e.getMessage(), e);
        }
    }


    /**
     * Closes the JMS connection.
     */
    private void closeConnection()
    {
        try
        {
            if (connection != null)
            {
                connection.close();
                connection = null;
            }
        }
        catch (Exception e)
        {
            _log.error("Error closing connection: " + e.getMessage(), e);
        }
    }


    @Deactivate
    protected void deactivate()
    {
        doCleanup();
        _log.info("EventMessageProducer resources released");
    }


    /**
     * Checks if the producer is properly initialized and attempts to reinitialize if
     * needed.
     *
     * @return true if producer is initialized or reinitialization was successful, false
     *         otherwise
     */
    private boolean ensureProducerInitialized()
    {
        if (connection != null && session != null && producerMap != null && !producerMap.isEmpty())
        {
            try
            {
                // Test connection by getting metadata
                connection.getMetaData();
                return true;
            }
            catch (JMSException e)
            {
                _log.warn("Connection test failed, attempting reinitialization", e);
            }
        }
        // Reinitialize resources
        checkAndInitializeProducers();
        return connection != null && session != null && producerMap != null && !producerMap.isEmpty();
    }


    /**
     * Filter webhooks based on service tags configured in webhook filter. If no service
     * tags filter is configured, webhook triggers for all services. If service tags
     * filter is configured, webhook only triggers if any of the service's tags match.
     *
     * @param webhooks List of webhooks to filter
     * @param eventMessage Event message containing service information
     * @return Filtered list of webhooks
     */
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
     * Parse comma-separated service tags from webhook configuration.
     *
     * @param serviceTagsStr Comma-separated service tags string
     * @return Set of trimmed service tags
     */
    private Set<String> parseServiceTags(String serviceTagsStr)
    {
        if (Validator.isNull(serviceTagsStr))
        {
            return new HashSet<>();
        }
        return Arrays.stream(StringUtil.split(serviceTagsStr.trim(), ','))
                .map(String::trim)
                .filter(tag -> !tag.isEmpty())
                .collect(Collectors.toSet());
    }

    /**
     * Extract service tags from event message for service-related events.
     *
     * @param eventMessage Event message
     * @return Set of service tags associated with the event
     */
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
     * Check if the event type is service-related.
     *
     * @param eventType Event type string
     * @return true if service-related event
     */
    private boolean isServiceRelatedEvent(String eventType)
    {
        return eventType != null && eventType.startsWith("servicetransaction.");
    }

    /**
     * Extract service indexes from event message model data.
     *
     * @param eventMessage Event message
     * @return Set of service indexes
     */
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
        
        // Check for service1, service2, etc. (format used by WebhookExecutorListener)
        for (String key : modelData.keySet())
        {
            if (key.startsWith("service") && key.length() > 7)
            {
                String suffix = key.substring(7);
                if (suffix.matches("\\d+"))
                {
                    try
                    {
                        long serviceTransactionIndex = GetterUtil.getLong(modelData.get(key));
                        if (serviceTransactionIndex > 0)
                        {
                            ServicesTransactions serviceTransaction = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
                            if (serviceTransaction != null && serviceTransaction.getServiceIndex() > 0)
                            {
                                serviceIndexes.add((long) serviceTransaction.getServiceIndex());
                            }
                        }
                    }
                    catch (Exception e)
                    {
                        _log.error("Error getting service index from " + key + ": " + e.getMessage(), e);
                    }
                }
            }
        }
        
        return serviceIndexes;
    }

    /**
     * Get service tags from tagsandtokens table for a given service index.
     *
     * @param serviceIndex Service index
     * @return List of service tags
     */
    private List<String> getServiceTags(Long serviceIndex)
    {
        List<String> tags = new ArrayList<>();
        try
        {
            String query = "SELECT TAG_TOKEN FROM tagsandtokens " +
                    "WHERE ENTITY = 'com.alepo.se.crm.pc.model.Services' " +
                    "AND ENTITYINDEX = ? AND TYPE = 0";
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

    /**
     * Publishes an event message to the ActiveMQ topic.
     *
     * @param eventMessage The event message to publish
     * @return true if published successfully, false otherwise
     */
    public boolean publishMessage(EventMessage eventMessage)
    {
        try
        {
            // Get active webhooks for this event type to log pending executions
            List<WebhookConfig> webhooks = WebhookConfigLocalServiceUtil.getActiveWebhookConfigsByEventType(eventMessage.getEventType(),
                    eventMessage.getCompanyId());
            if (webhooks == null || webhooks.isEmpty())
            {
                _log.debug("No active webhooks found for event type: " + eventMessage.getEventType());
                return true; // No webhooks to process, consider it successful
            }
            
            // Filter webhooks based on service tags
            webhooks = filterWebhooksByServiceTags(webhooks, eventMessage);
            if (webhooks.isEmpty())
            {
                _log.debug("No webhooks match the service tags for event type: " + eventMessage.getEventType());
                return true; // No matching webhooks, consider it successful
            }
            // Create context and pending result
            Map<String, Object> context = WebhookCommonUtil.createTemplateContext(eventMessage);
            WebhookResult pendingResult = WebhookCommonUtil.createPendingResult("Pending execution - Message queued");
            // Log pending execution for each webhook
            for (WebhookConfig webhook : webhooks)
            {
                WebhookExecutionLog executionlog = null;
                try
                {
                    // Process templates
                    // WebhookCommonUtil.ProcessedWebhookData processedData =
                    // WebhookCommonUtil.processWebhookTemplates(webhook, context);
                    // Log pending execution
                    executionlog = WebhookUtil.logWebhookExecution(webhook, pendingResult, eventMessage, webhook.getUrl(), webhook.getHttpBody());
                    if (executionlog != null)
                    {
                        eventMessage.getModelData().put("webhooklogId", executionlog.getExecutionLogId());
                        eventMessage.getModelData().put("webhookId", webhook.getWebhookConfigId());
                        eventMessage.setModelData(eventMessage.getModelData());
                    }
                }
                catch (Exception e)
                {
                    _log.error("Error logging pending webhook execution for webhook " + webhook.getWebhookConfigId() + ": " + e.getMessage(), e);
                }
                // Ensure producer is initialized before publishing message
                if (!ensureProducerInitialized())
                {
                    _log.warn("Failed to initialize producer. Checking if direct processing is possible.");
                    return processDirectly(eventMessage);
                }
                // Get the producer for the default queue
                MessageProducer producer = getProducer(WebhookConstants.DEFAULT_QUEUE_NAME);
                if (producer == null)
                {
                    _log.warn("Failed to get producer for queue. Checking if direct processing is possible.");
                    return processDirectly(eventMessage);
                }
                // Create and send text message with JSON content
                TextMessage message = session.createTextMessage(eventMessage.toString());
                message.setStringProperty("eventType", eventMessage.getEventType());
                message.setLongProperty("companyId", eventMessage.getCompanyId());
                message.setStringProperty("modelName", eventMessage.getModelName());
                if (executionlog != null)
                {
                    message.setLongProperty("webhooklogId", executionlog.getExecutionLogId());
                }
                producer.send(message);
                _log.debug("Published message: " + eventMessage.toString());
            }
            return true;
        }
        catch (JMSException e)
        {
            _log.error("Failed to publish message: " + e.getMessage(), e);
            // Try to cleanup and reinitialize on failure
            doCleanup();
            checkAndInitializeProducers();
            // Try to send to dead letter queue or process directly as fallback
            return handleFailedMessage(eventMessage, "JMS Error: " + e.getMessage());
        }
        catch (Exception e)
        {
            _log.error("Unexpected error publishing message: " + e.getMessage(), e);
            // Try to send to dead letter queue or process directly as fallback
            return handleFailedMessage(eventMessage, "Unexpected Error: " + e.getMessage());
        }
    }


    /**
     * Handles a failed message either by sending it to the dead letter queue or
     * processing it directly if the dead letter queue is unavailable
     *
     * @param eventMessage The original event message that failed
     * @param errorMessage The error message describing the failure
     * @return true if the message was handled successfully, false otherwise
     */
    private boolean handleFailedMessage(EventMessage eventMessage, String errorMessage)
    {
        if (enableDeadLetterQueue)
        {
            try
            {
                return sendToDeadLetterQueue(eventMessage, errorMessage);
            }
            catch (Exception e)
            {
                _log.error("Failed to send to dead letter queue: " + e.getMessage(), e);
            }
        }
        // If dead letter queue is disabled or sending to it failed, try direct processing
        return processDirectly(eventMessage);
    }


    /**
     * Sends a failed message to the dead letter queue
     *
     * @param eventMessage The original event message that failed
     * @param errorMessage The error message describing the failure
     * @return true if sent successfully, false otherwise
     */
    private boolean sendToDeadLetterQueue(EventMessage eventMessage, String errorMessage) throws Exception
    {
        // Ensure producer is initialized
        if (!ensureProducerInitialized())
        {
            _log.error("Failed to initialize producer for dead letter queue. Message lost.");
            return false;
        }
        // Get the producer for the dead letter queue
        MessageProducer producer = getProducer(WebhookConstants.DEAD_LETTER_QUEUE_NAME);
        if (producer == null)
        {
            _log.error("Failed to get producer for dead letter queue. Message lost.");
            return false;
        }
        // Create dead letter message
        DeadLetterMessage deadLetterMessage = new DeadLetterMessage(eventMessage, errorMessage, UUID.randomUUID().toString());
        // Create and send text message
        TextMessage message = session.createTextMessage(deadLetterMessage.toString());
        message.setStringProperty("messageId", deadLetterMessage.getMessageId());
        message.setStringProperty("eventType", eventMessage.getEventType());
        message.setLongProperty("companyId", eventMessage.getCompanyId());
        message.setStringProperty("modelName", eventMessage.getModelName());
        message.setIntProperty("retryCount", deadLetterMessage.getRetryCount());
        message.setLongProperty("createdTime", deadLetterMessage.getCreatedTime().getTime());
        producer.send(message);
        _log.info("Sent message to dead letter queue: " + deadLetterMessage.getMessageId());
        return true;
    }


    /**
     * Process the event message directly through the webhook processor This is a fallback
     * when ActiveMQ is unavailable
     *
     * @param eventMessage The event message to process
     * @return true if processed successfully, false otherwise
     */
    private boolean processDirectly(EventMessage eventMessage)
    {
        if (!enableDirectProcessingFallback || webhookProcessor == null)
        {
            _log.error("Direct processing fallback is disabled or webhook processor is unavailable. Message processing skipped.");
            return false;
        }
        try
        {
            _log.info("ActiveMQ unavailable, processing message directly: " + eventMessage.getEventType());
            webhookProcessor.processEvent(eventMessage);
            return true;
        }
        catch (Exception e)
        {
            _log.error("Failed to process message directly: " + e.getMessage(), e);
            return false;
        }
    }


    /**
     * Enable or disable direct processing fallback
     *
     * @param enable true to enable, false to disable
     */
    public void setDirectProcessingFallback(boolean enable)
    {
        this.enableDirectProcessingFallback = enable;
        _log.info("Direct processing fallback " + (enable ? "enabled" : "disabled"));
    }


    /**
     * Enable or disable dead letter queue
     *
     * @param enable true to enable, false to disable
     */
    public void setDeadLetterQueue(boolean enable)
    {
        this.enableDeadLetterQueue = enable;
        _log.info("Dead letter queue " + (enable ? "enabled" : "disabled"));
    }
}