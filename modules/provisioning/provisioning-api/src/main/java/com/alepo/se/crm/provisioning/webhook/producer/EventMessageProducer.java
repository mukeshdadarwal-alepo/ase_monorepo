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
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringUtil;
import com.liferay.portal.kernel.util.Validator;
import com.rits.cloning.Cloner;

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
        return Arrays.stream(StringUtil.split(serviceTagsStr.trim(), ',')).map(String::trim).filter(tag -> !tag.isEmpty())
                .collect(Collectors.toSet());
    }


    /**
     * Check if the event type is service-related.
     *
     * @param eventType Event type string
     * @return true if service-related event
     */
    private boolean isServiceRelatedEvent(Map<String, Object> modelData)
    {
        return modelData.containsKey("serviceMap");
    }


    /**
     * Extracts service indexes from event message model data using legacy fallback
     * methods. This method checks for direct serviceIndex fields and
     * serviceTransactionIndex fields in the model data as a fallback when modern service
     * map extraction fails.
     *
     * @param eventMessage Event message containing model data
     * @return Set of service indexes found in model data
     */
    private Set<Long> extractServiceIndexes(EventMessage eventMessage)
    {
        Set<Long> serviceIndexes = new HashSet<>();
        Map<String, Object> modelData = eventMessage.getModelData();
        if (modelData == null)
        {
            return serviceIndexes;
        }
        // Extract from direct serviceIndex field
        extractDirectServiceIndex(modelData, serviceIndexes);
        // Extract from serviceTransactionIndex field (requires database lookup)
        extractServiceIndexFromTransaction(modelData, serviceIndexes);
        return serviceIndexes;
    }


    /**
     * Extracts service index directly from model data if present.
     *
     * @param modelData The model data map
     * @param serviceIndexes Set to add found service indexes to
     */
    private void extractDirectServiceIndex(Map<String, Object> modelData, Set<Long> serviceIndexes)
    {
        if (!modelData.containsKey("serviceIndex"))
        {
            return;
        }
        long serviceIndex = GetterUtil.getLong(modelData.get("serviceIndex"));
        if (serviceIndex > 0)
        {
            serviceIndexes.add(serviceIndex);
        }
    }


    /**
     * Extracts service index from serviceTransactionIndex by performing database lookup.
     * This is a legacy fallback method that requires a database call.
     *
     * @param modelData The model data map
     * @param serviceIndexes Set to add found service indexes to
     */
    private void extractServiceIndexFromTransaction(Map<String, Object> modelData, Set<Long> serviceIndexes)
    {
        if (!modelData.containsKey("serviceTransactionIndex"))
        {
            return;
        }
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


    /**
     * Retrieves service tags from the tagsandtokens table for a given service index.
     * Returns an empty set if no tags are found or if an error occurs.
     *
     * @param serviceIndex The service index to retrieve tags for
     * @return Set of service tags, empty if none found or error occurs
     */
    private Set<String> getServiceTags(Long serviceIndex)
    {
        if (serviceIndex == null || serviceIndex <= 0)
        {
            _log.debug("Invalid serviceIndex provided: " + serviceIndex);
            return new HashSet<>();
        }
        Set<String> tags = new HashSet<>();
        try
        {
            // Build query with service index placeholder replacement
            String query = SqlQueriesUtil.getInstance().getQuery("PROVISIONING.TAGSANDTOKENS.GET_SERVICE_TAGS");
            query = query.replace("${ENTITYINDEX}", String.valueOf(serviceIndex));
            // Execute query to get raw results
            List<Object> queryResults = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null, 0, Integer.MAX_VALUE);
            // Extract tags from query results
            for (Object result : queryResults)
            {
                if (result == null)
                {
                    continue;
                }
                String tag;
                if (result instanceof Object[])
                {
                    Object[] row = (Object[]) result;
                    tag = (row.length > 0 && row[0] != null) ? row[0].toString() : null;
                }
                else
                {
                    tag = result.toString();
                }
                if (tag != null && !tag.trim().isEmpty())
                {
                    tags.add(tag.trim());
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
     * Data structure to hold both service indexes and service number to index mapping
     * extracted from the service map in a single pass.
     */
    private static class ServiceMappingResult
    {

        private final Set<Long> serviceIndexes;
        private final Map<Integer, Long> serviceNumToIndexMap;

        public ServiceMappingResult(Set<Long> serviceIndexes, Map<Integer, Long> serviceNumToIndexMap)
        {
            this.serviceIndexes = serviceIndexes;
            this.serviceNumToIndexMap = serviceNumToIndexMap;
        }


        public Set<Long> getServiceIndexes()
        {
            return serviceIndexes;
        }


        public Map<Integer, Long> getServiceNumToIndexMap()
        {
            return serviceNumToIndexMap;
        }
    }

    /**
     * Extracts both service indexes and service number to index mapping from service map
     * in a single iteration to avoid code duplication and improve performance.
     *
     * @param eventMessage The event message containing service map
     * @return ServiceMappingResult containing both extracted data structures
     */
    private ServiceMappingResult extractServiceMappings(EventMessage eventMessage)
    {
        Set<Long> serviceIndexes = new HashSet<>();
        Map<Integer, Long> serviceNumToIndexMap = new HashMap<>();
        @SuppressWarnings("unchecked")
        Map<String, Object> serviceMap = (Map<String, Object>) eventMessage.getModelData().get("serviceMap");
        // Extract both service indexes and mapping in single iteration
        for (Map.Entry<String, Object> entry : serviceMap.entrySet())
        {
            String key = entry.getKey();
            Object value = entry.getValue();
            // Check if this is a valid service entry
            if (!key.startsWith("service") || !(value instanceof String))
            {
                continue;
            }
            String serviceValue = (String) value;
            // Parse serviceIndex from "serviceTransactionIndex_serviceIndex" format
            if (serviceValue.contains("_"))
            {
                String[] parts = serviceValue.split("_");
                if (parts.length == 2)
                {
                    try
                    {
                        Long serviceIndex = Long.parseLong(parts[1]);
                        serviceIndexes.add(serviceIndex);
                        // Also extract service number for mapping (e.g., "service1" -> 1)
                        if (key.length() > 7)
                        {
                            String suffix = key.substring(7);
                            if (suffix.matches("\\d+"))
                            {
                                int serviceNum = Integer.parseInt(suffix);
                                serviceNumToIndexMap.put(serviceNum, serviceIndex);
                            }
                        }
                    }
                    catch (NumberFormatException e)
                    {
                        _log.warn("Error parsing service mapping for key " + key + " and value " + serviceValue + ": " + e.getMessage(), e);
                    }
                }
            }
        }
        return new ServiceMappingResult(serviceIndexes, serviceNumToIndexMap);
    }


    /**
     * Builds a map of service indexes to their associated tags from a given set of
     * service indexes. Only includes service indexes that have tags associated with them.
     *
     * @param serviceIndexes Set of service indexes to retrieve tags for
     * @return Map where key is serviceIndex and value is set of service tags (only
     *         includes services with tags)
     */
    private Map<Long, Set<String>> buildServiceTagsMapFromIndexes(Set<Long> serviceIndexes)
    {
        Map<Long, Set<String>> serviceTagsMap = new HashMap<>();
        for (Long serviceIndex : serviceIndexes)
        {
            Set<String> tags = getServiceTags(serviceIndex);
            if (!tags.isEmpty())
            {
                serviceTagsMap.put(serviceIndex, tags);
            }
        }
        return serviceTagsMap;
    }


    /**
     * Filters the event message for a specific webhook based on service tag matching.
     * Universal webhooks (no tags) process all services. Tagged webhooks only process
     * services with matching tags. If no services match, the webhook is skipped.
     *
     * @param webhook The webhook configuration to filter for
     * @param eventMessage The event message to filter (modified in-place)
     * @param serviceTagsMap Pre-built map of service indexes to their tags
     * @param serviceNumToIndexMap Pre-built map of service numbers to service indexes
     * @return true to continue processing this webhook, false to skip this webhook
     */
    private boolean filterEventForWebhook(WebhookConfig webhook, EventMessage eventMessage, Map<Long, Set<String>> serviceTagsMap,
            Map<Integer, Long> serviceNumToIndexMap)
    {
        try
        {
            Set<String> webhookTags = parseServiceTags(webhook.getServiceTags());
            // Universal webhook (no tags) - process all services
            if (webhookTags.isEmpty())
            {
                _log.debug("Webhook " + webhook.getName() + " is universal - processing all services");
                return true;
            }
            // Check if service mapping is available
            if (serviceNumToIndexMap.isEmpty())
            {
                _log.warn("No service mapping found for webhook " + webhook.getName() + " - processing without filtering");
                return true;
            }
            // Find services that match webhook tags
            Set<Integer> matchingServiceNums = findMatchingServices(serviceNumToIndexMap, serviceTagsMap, webhookTags, webhook.getName());
            // If no services match, skip this webhook
            if (matchingServiceNums.isEmpty())
            {
                _log.debug("Webhook " + webhook.getName() + " has no matching services - skipping webhook execution");
                return false;
            }
            // Apply filtering result for matching services
            applyServiceFiltering(eventMessage, matchingServiceNums, webhook.getName());
            return true;
        }
        catch (Exception e)
        {
            _log.error("Error filtering services for webhook " + webhook.getName() + ": " + e.getMessage() + ". Processing with all services.", e);
            return false;
        }
    }


    /**
     * Finds service numbers that match the webhook tags.
     *
     * @param serviceNumToIndexMap Mapping of service numbers to service indexes
     * @param serviceTagsMap Mapping of service indexes to their tags
     * @param webhookTags Set of webhook tags to match against
     * @param webhookName Webhook name for logging
     * @return Set of matching service numbers
     */
    private Set<Integer> findMatchingServices(Map<Integer, Long> serviceNumToIndexMap, Map<Long, Set<String>> serviceTagsMap, Set<String> webhookTags,
            String webhookName)
    {
        Set<Integer> matchingServiceNums = new HashSet<>();
        for (Map.Entry<Integer, Long> entry : serviceNumToIndexMap.entrySet())
        {
            Integer serviceNum = entry.getKey();
            Long serviceIndex = entry.getValue();
            Set<String> serviceTags = serviceTagsMap.get(serviceIndex);
            if (serviceTags != null && serviceTags.stream().anyMatch(webhookTags::contains))
            {
                matchingServiceNums.add(serviceNum);
                _log.debug("Service" + serviceNum + " (index: " + serviceIndex + ") matches webhook " + webhookName + " tags");
            }
        }
        return matchingServiceNums;
    }


    /**
     * Applies service filtering to the event message based on matching services. Assumes
     * that matchingServiceNums is not empty (empty case is handled by caller).
     *
     * @param eventMessage The event message to modify
     * @param matchingServiceNums Set of service numbers that matched (must not be empty)
     * @param webhookName Webhook name for logging
     */
    private void applyServiceFiltering(EventMessage eventMessage, Set<Integer> matchingServiceNums, String webhookName)
    {
        // Filter service map to only include matching services
        Object serviceMapObj = eventMessage.getModelData().get("serviceMap");
        @SuppressWarnings("unchecked")
        Map<String, Object> serviceMap = (Map<String, Object>) serviceMapObj;
        Map<String, Object> filteredServiceMap = new HashMap<>();
        for (Integer serviceNum : matchingServiceNums)
        {
            String serviceKey = "service" + serviceNum;
            if (serviceMap.containsKey(serviceKey))
            {
                filteredServiceMap.put(serviceKey, serviceMap.get(serviceKey));
            }
        }
        // Update event with filtered services
        eventMessage.getModelData().put("serviceMap", filteredServiceMap);
        _log.debug("Webhook " + webhookName + " filtered to " + filteredServiceMap.size() + " matching services");
    }


    /**
     * Processes webhook execution by logging pending execution and sending message to
     * queue. This method handles the core webhook processing logic including execution
     * logging, message creation, and JMS queue publishing.
     *
     * @param webhook The webhook configuration to process
     * @param eventMessage The event message to send
     * @param pendingResult The pending result object for webhook execution logging
     * @throws Exception if there's an error during webhook processing
     */
    private boolean processWebhookExecution(WebhookConfig webhook, EventMessage eventMessage, WebhookResult pendingResult)
    {
        EventMessage deepClonedEventMessage = deepCloneEventMessage(eventMessage);
        try
        {
            // Log pending webhook execution
            WebhookExecutionLog executionLog = logPendingWebhookExecution(webhook, deepClonedEventMessage, pendingResult);
            // Ensure JMS infrastructure is ready
            if (!ensureJMSInfrastructure())
            {
                return processDirectly(deepClonedEventMessage);
            }
            else
            {
                // Create and publish JMS message
                return publishWebhookMessage(webhook, deepClonedEventMessage, executionLog);
            }
        }
        catch (JMSException e)
        {
            _log.error("Failed to publish message: " + e.getMessage(), e);
            // Try to cleanup and reinitialize on failure
            doCleanup();
            checkAndInitializeProducers();
            // Try to send to dead letter queue or process directly as fallback
            return handleFailedMessage(eventMessage, deepClonedEventMessage, "JMS Error: " + e.getMessage());
        }
        catch (Exception e)
        {
            _log.error("Unexpected error publishing message: " + e.getMessage(), e);
            // Try to send to dead letter queue or process directly as fallback
            return handleFailedMessage(eventMessage, deepClonedEventMessage, "Unexpected Error: " + e.getMessage());
        }
    }


    /**
     * Creates a deep clone of the EventMessage object to ensure thread safety. Uses the
     * robust-it cloning library for comprehensive deep cloning.
     *
     * @param original The original EventMessage to clone
     * @return A deep copy of the EventMessage
     */
    private EventMessage deepCloneEventMessage(EventMessage originalEventMsg)
    {
        if (originalEventMsg == null)
        {
            return null;
        }
        Cloner cloner = new Cloner();
        return cloner.deepClone(originalEventMsg);
    }


    /**
     * Logs pending webhook execution and updates event message with execution details.
     *
     * @param webhook The webhook configuration
     * @param eventMessage The event message to update
     * @param pendingResult The pending result for logging
     * @return WebhookExecutionLog if successful, null otherwise
     */
    private WebhookExecutionLog logPendingWebhookExecution(WebhookConfig webhook, EventMessage eventMessage, WebhookResult pendingResult)
    {
        try
        {
            WebhookExecutionLog executionLog = WebhookUtil.logWebhookExecution(webhook, pendingResult, eventMessage, webhook.getUrl(),
                    webhook.getHttpBody());
            if (executionLog != null)
            {
                Map<String, Object> modelData = eventMessage.getModelData();
                modelData.put("webhooklogId", executionLog.getExecutionLogId());
                modelData.put("webhookId", webhook.getWebhookConfigId());
                eventMessage.setModelData(modelData);
            }
            return executionLog;
        }
        catch (Exception e)
        {
            _log.error("Error logging pending webhook execution for webhook " + webhook.getWebhookConfigId() + ": " + e.getMessage(), e);
            return null;
        }
    }


    /**
     * Ensures JMS infrastructure (producer and session) is ready for message publishing.
     *
     * @return true if infrastructure is ready, false otherwise
     */
    private boolean ensureJMSInfrastructure()
    {
        if (!ensureProducerInitialized())
        {
            _log.warn("Failed to initialize producer. Will attempt direct processing.");
            return false;
        }
        try
        {
            MessageProducer producer = getProducer(WebhookConstants.DEFAULT_QUEUE_NAME);
            if (producer == null)
            {
                _log.warn("Failed to get producer for queue. Will attempt direct processing.");
                return false;
            }
        }
        catch (Exception e)
        {
            _log.warn("Error accessing message producer: " + e.getMessage() + ". Will attempt direct processing.");
            return false;
        }
        return true;
    }


    /**
     * Creates and publishes JMS message for webhook processing.
     *
     * @param webhook The webhook configuration
     * @param eventMessage The event message
     * @param executionLog The execution log (can be null)
     * @throws Exception if message publishing fails
     */
    private boolean publishWebhookMessage(WebhookConfig webhook, EventMessage eventMessage, WebhookExecutionLog executionLog) throws Exception
    {
        MessageProducer producer = getProducer(WebhookConstants.DEFAULT_QUEUE_NAME);
        // Create JMS text message
        TextMessage message = session.createTextMessage(eventMessage.toString());
        // Set message properties
        setMessageProperties(message, eventMessage, executionLog);
        // Send message to queue
        producer.send(message);
        _log.debug("Published message for webhook " + webhook.getName() + ": " + eventMessage.toString());
        return true;
    }


    /**
     * Sets standard properties on JMS message.
     *
     * @param message The JMS message
     * @param eventMessage The event message
     * @param executionLog The execution log (can be null)
     * @throws Exception if setting properties fails
     */
    private void setMessageProperties(TextMessage message, EventMessage eventMessage, WebhookExecutionLog executionLog) throws Exception
    {
        message.setStringProperty("eventType", eventMessage.getEventType());
        message.setLongProperty("companyId", eventMessage.getCompanyId());
        message.setStringProperty("modelName", eventMessage.getModelName());
        if (executionLog != null)
        {
            message.setLongProperty("webhooklogId", executionLog.getExecutionLogId());
        }
    }


    /**
     * Processes webhooks for non-service-related events. All webhooks are executed
     * without any service filtering since there are no services to filter on.
     *
     * @param webhooks List of active webhooks to process
     * @param eventMessage The event message to process
     * @return true if all webhooks processed successfully
     * @throws Exception if there's an error during webhook processing
     */
    private boolean processNonServiceRelatedEvent(List<WebhookConfig> webhooks, EventMessage eventMessage)
    {
        _log.debug("Processing " + webhooks.size() + " webhooks for non-service-related event");
        WebhookResult pendingResult = createPendingWebhookResult();
        boolean allSuccessful = true;
        for (WebhookConfig webhook : webhooks)
        {
            boolean success = processWebhookExecution(webhook, eventMessage, pendingResult);
            if (!success)
            {
                allSuccessful = false;
                _log.error("Webhook execution failed for webhook: " + webhook.getName());
            }
        }
        return allSuccessful;
    }


    /**
     * Processes webhooks for service-related events with service tag filtering. Each
     * webhook is filtered to only process services that match its configured tags.
     *
     * @param webhooks List of active webhooks to process
     * @param eventMessage The event message to process
     * @return true if all webhooks processed successfully
     * @throws Exception if there's an error during webhook processing
     */
    private boolean processServiceRelatedEvent(List<WebhookConfig> webhooks, EventMessage eventMessage)
    {
        _log.debug("Processing " + webhooks.size() + " webhooks for service-related event with filtering");
        // Extract service mappings once for all webhooks (performance optimization)
        ServiceMappingResult mappingResult = extractServiceMappings(eventMessage);
        Set<Long> serviceIndexes = mappingResult.getServiceIndexes();
        Map<Integer, Long> serviceNumToIndexMap = mappingResult.getServiceNumToIndexMap();
        // Fallback to legacy method if modern extraction yields no results
        if (serviceIndexes.isEmpty())
        {
            serviceIndexes = extractServiceIndexes(eventMessage);
            _log.debug("Using legacy service index extraction for " + serviceIndexes.size() + " services");
        }
        // Build service tags map from extracted service indexes
        Map<Long, Set<String>> serviceTagsMap = buildServiceTagsMapFromIndexes(serviceIndexes);
        // Clone original service map for restoration after each webhook processing
        Map<String, Object> originalServiceMap = cloneOriginalServiceMap(eventMessage);
        WebhookResult pendingResult = createPendingWebhookResult();
        boolean allSuccessful = true;
        try
        {
            for (WebhookConfig webhook : webhooks)
            {
                boolean success = processWebhookWithServiceFiltering(webhook, eventMessage, serviceTagsMap, serviceNumToIndexMap, originalServiceMap,
                        pendingResult);
                if (!success)
                {
                    allSuccessful = false;
                    _log.error("Webhook execution failed for webhook: " + webhook.getName());
                }
            }
            return allSuccessful;
        }
        finally
        {
            // Always restore original service map after all webhooks processed
            restoreOriginalServiceMap(eventMessage, originalServiceMap);
        }
    }


    /**
     * Creates a standard pending webhook result for execution logging.
     *
     * @return WebhookResult with pending status
     */
    private WebhookResult createPendingWebhookResult()
    {
        return WebhookCommonUtil.createPendingResult("Pending execution - Message queued");
    }


    /**
     * Processes a webhook with service filtering applied.
     *
     * @param webhook The webhook to process
     * @param eventMessage The event message
     * @param serviceTagsMap Pre-built service tags mapping
     * @param serviceNumToIndexMap Pre-built service number to index mapping
     * @param originalServiceMap Original service map for restoration
     * @param pendingResult The pending result for logging
     * @return
     * @throws JMSException if JMS-related error occurs during processing
     */
    private boolean processWebhookWithServiceFiltering(WebhookConfig webhook, EventMessage eventMessage, Map<Long, Set<String>> serviceTagsMap,
            Map<Integer, Long> serviceNumToIndexMap, Map<String, Object> originalServiceMap, WebhookResult pendingResult)
    {
        // Restore original service map for this webhook iteration
        restoreOriginalServiceMap(eventMessage, originalServiceMap);
        // Apply service filtering for this specific webhook
        boolean shouldProcessWebhook = filterEventForWebhook(webhook, eventMessage, serviceTagsMap, serviceNumToIndexMap);
        if (shouldProcessWebhook)
        {
            // Process webhook with filtered services
            return processWebhookExecution(webhook, eventMessage, pendingResult);
        }
        else
        {
            _log.debug("Skipping webhook " + webhook.getName() + " - no matching services found");
            return true;
        }
    }


    /**
     * Clones the original service map from the event message for later restoration.
     *
     * @param eventMessage The event message containing the service map
     * @return Cloned service map or null if no service map exists
     */
    private Map<String, Object> cloneOriginalServiceMap(EventMessage eventMessage)
    {
        Object serviceMapObj = eventMessage.getModelData().get("serviceMap");
        if (serviceMapObj instanceof Map)
        {
            @SuppressWarnings("unchecked")
            Map<String, Object> tempServiceMap = (Map<String, Object>) serviceMapObj;
            return new HashMap<>(tempServiceMap);
        }
        return null;
    }


    /**
     * Restores the original service map to the event message.
     *
     * @param eventMessage The event message to restore
     * @param originalServiceMap The original service map to restore
     */
    private void restoreOriginalServiceMap(EventMessage eventMessage, Map<String, Object> originalServiceMap)
    {
        if (originalServiceMap != null)
        {
            eventMessage.getModelData().put("serviceMap", new HashMap<>(originalServiceMap));
        }
    }


    /**
     * Publishes an event message to the ActiveMQ topic.
     *
     * @param eventMessage The event message to publish
     * @return true if published successfully, false otherwise
     */
    public boolean publishMessage(EventMessage eventMessage)
    {
        // Get active webhooks for this event type
        List<WebhookConfig> webhooks = WebhookConfigLocalServiceUtil.getActiveWebhookConfigsByEventType(eventMessage.getEventType(),
                eventMessage.getCompanyId());
        if (webhooks == null || webhooks.isEmpty())
        {
            _log.debug("No active webhooks found for event type: " + eventMessage.getEventType());
            return true; // No webhooks to process, consider it successful
        }
        // Route to appropriate processing method based on event type
        if (isServiceRelatedEvent(eventMessage.getModelData()))
        {
            return processServiceRelatedEvent(webhooks, eventMessage);
        }
        else
        {
            return processNonServiceRelatedEvent(webhooks, eventMessage);
        }
    }


    /**
     * Handles a failed message either by sending it to the dead letter queue or
     * processing it directly if the dead letter queue is unavailable
     *
     * @param eventMessage The original event message that failed
     * @param deepClonedEventMessage
     * @param errorMessage The error message describing the failure
     * @return true if the message was handled successfully, false otherwise
     */
    private boolean handleFailedMessage(EventMessage eventMessage, EventMessage deepClonedEventMessage, String errorMessage)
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
        return processDirectly(deepClonedEventMessage);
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