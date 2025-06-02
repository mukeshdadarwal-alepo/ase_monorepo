package com.alepo.se.crm.provisioning.webhook.deadletter;

import com.alepo.se.administrator.service.SystemConfigurationsLocalService;
import com.alepo.se.crm.provisioning.webhook.WebhookConstants;
import com.alepo.se.crm.provisioning.webhook.WebhookUtil;
import com.alepo.se.crm.provisioning.webhook.consumer.WebhookProcessor;
import com.alepo.se.crm.provisioning.webhook.model.DeadLetterMessage;
import com.alepo.se.crm.provisioning.webhook.producer.EventMessageProducer;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.messaging.BaseMessageListener;
import com.liferay.portal.kernel.messaging.Message;
import com.liferay.portal.kernel.scheduler.SchedulerEngineHelper;
import com.liferay.portal.kernel.scheduler.SchedulerEntry;
import com.liferay.portal.kernel.scheduler.SchedulerEntryImpl;
import com.liferay.portal.kernel.scheduler.Trigger;
import com.liferay.portal.kernel.scheduler.TriggerFactoryUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.jms.Connection;
import javax.jms.ConnectionFactory;
import javax.jms.MessageConsumer;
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
 * Processor for dead letter queue messages. This class handles the scheduled retrying of
 * failed messages from the dead letter queue.
 */
@Component(immediate = true, service = DeadLetterQueueProcessor.class, property = {"cron.expression=0 0/5 * * * ?" // Run
                                                                                                                   // every
                                                                                                                   // 5
                                                                                                                   // minutes
})
public class DeadLetterQueueProcessor extends BaseMessageListener
{

    private static final Log _log = LogFactoryUtil.getLog(DeadLetterQueueProcessor.class);
    private static final long DEFAULT_RECEIVE_TIMEOUT = 5000; // 5 seconds
    private static final String SCHEDULER_GROUP_NAME = "WEBHOOK_DLQ_PROCESSOR";
    private static final String SCHEDULER_JOB_NAME = "Dead Letter Queue Processor";
    @Reference
    private SchedulerEngineHelper schedulerEngineHelper;
    @Reference
    private WebhookProcessor webhookProcessor;
    @Reference
    private EventMessageProducer eventMessageProducer;
    @Reference(
            service = SystemConfigurationsLocalService.class, cardinality = ReferenceCardinality.MANDATORY, policy = ReferencePolicy.STATIC,
            policyOption = ReferencePolicyOption.GREEDY)
    private volatile SystemConfigurationsLocalService systemConfigurationsLocalService;
    private String activeMQUrl;
    private ConnectionFactory connectionFactory;
    private Connection connection;
    private Session session;
    private boolean processing = false;


    /**
     * Activates the component and schedules the job.
     */
    @Activate
    @Modified
    protected void activate()
    {
        _log.info("Activating DeadLetterQueueProcessor");
        scheduleJob();
    }


    /**
     * Deactivates the component and unschedules the job.
     */
    @Deactivate
    protected void deactivate()
    {
        _log.info("Deactivating DeadLetterQueueProcessor");
        unscheduleJob();
        closeJMSResources();
    }


    /**
     * Handle message from the scheduler.
     */
    @Override
    protected void doReceive(Message message) throws Exception
    {
        _log.info("Received scheduled trigger for DLQ processor");
        processDeadLetterQueue();
    }


    /**
     * Schedules the job to process dead letter queue.
     */
    private void scheduleJob()
    {
        try
        {
            // Get cron expression from configuration or use default (every 5 minutes)
            Map<String, String> configuration = systemConfigurationsLocalService.getConfiguration("admin", "NotificationFW");
            String cronExpression = configuration.get("deadletter.cron");
            if (cronExpression == null || cronExpression.trim().isEmpty())
            {
                cronExpression = "0 0/5 * * * ?"; // Default is every 5 minutes
            }
            _log.info("Scheduling DLQ processor with cron: " + cronExpression);
            // Create a trigger for the job
            Trigger trigger = TriggerFactoryUtil.createTrigger(getClass().getName(), getClass().getName(), cronExpression);
            // Create a scheduler entry for the job
            SchedulerEntry schedulerEntry = new SchedulerEntryImpl(SCHEDULER_JOB_NAME, trigger);
            // Register the job with the scheduler
            schedulerEngineHelper.register(this, schedulerEntry, SCHEDULER_GROUP_NAME);
            _log.info("DLQ processor scheduled successfully");
        }
        catch (Exception e)
        {
            _log.error("Failed to schedule DLQ processor: " + e.getMessage(), e);
        }
    }


    /**
     * Unschedules the job.
     */
    private void unscheduleJob()
    {
        try
        {
            schedulerEngineHelper.unregister(this);
            _log.info("DLQ processor unscheduled successfully");
        }
        catch (Exception e)
        {
            _log.error("Failed to unschedule DLQ processor: " + e.getMessage(), e);
        }
    }


    /**
     * Initializes JMS resources needed for processing.
     *
     * @return true if initialization was successful, false otherwise
     */
    private boolean initializeJMSResources()
    {
        try
        {
            if (connection != null)
            {
                // Already initialized
                return true;
            }
            Map<String, String> configuration = systemConfigurationsLocalService.getConfiguration("admin", "NotificationFW");
            String configUrl = configuration.get("activemq.url");
            if (configUrl == null || configUrl.trim().isEmpty())
            {
                _log.error("ActiveMQ URL configuration is missing");
                return false;
            }
            activeMQUrl = configUrl;
            connectionFactory = new ActiveMQConnectionFactory(ActiveMQConnectionFactory.DEFAULT_USER, ActiveMQConnectionFactory.DEFAULT_PASSWORD,
                    activeMQUrl);
            connection = connectionFactory.createConnection();
            connection.start();
            session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
            _log.info("JMS resources initialized for DLQ processor");
            return true;
        }
        catch (Exception e)
        {
            _log.error("Failed to initialize JMS resources for DLQ processor: " + e.getMessage(), e);
            closeJMSResources();
            return false;
        }
    }


    /**
     * Closes JMS resources.
     */
    private void closeJMSResources()
    {
        try
        {
            if (session != null)
            {
                session.close();
                session = null;
            }
            if (connection != null)
            {
                connection.close();
                connection = null;
            }
            _log.info("JMS resources closed for DLQ processor");
        }
        catch (Exception e)
        {
            _log.error("Error closing JMS resources: " + e.getMessage(), e);
        }
    }


    /**
     * Processes messages from the dead letter queue. This method is called by the
     * scheduler.
     */
    public void processDeadLetterQueue()
    {
        if (processing)
        {
            _log.warn("DLQ processor is already running, skipping this execution");
            return;
        }
        processing = true;
        _log.info("Starting DLQ processor execution");
        try
        {
            if (!initializeJMSResources())
            {
                _log.error("Failed to initialize JMS resources, aborting DLQ processing");
                return;
            }
            // Create a queue for the dead letter queue
            Queue dlq = session.createQueue(WebhookConstants.DEAD_LETTER_QUEUE_NAME);
            Queue mainQueue = session.createQueue(WebhookConstants.DEFAULT_QUEUE_NAME);
            // Create a consumer for the queue with no selector
            MessageConsumer consumer = session.createConsumer(dlq);
            List<DeadLetterMessage> processedMessages = new ArrayList<>();
            // Process messages
            while (true)
            {
                TextMessage message = (TextMessage) consumer.receive(DEFAULT_RECEIVE_TIMEOUT);
                if (message == null)
                {
                    break; // No more messages
                }
                try
                {
                    _log.info("Processing message from DLQ: " + message.getStringProperty("messageId"));
                    // Parse the message content
                    String content = message.getText();
                    DeadLetterMessage deadLetterMessage = WebhookUtil.parseDeadLetterMessage(content);
                    // Check if message has exceeded retry attempts
                    if (deadLetterMessage.getRetryCount() >= WebhookConstants.MAX_RETRY_ATTEMPTS)
                    {
                        _log.warn("Message " + deadLetterMessage.getMessageId() + " has exceeded maximum retry attempts ("
                                + WebhookConstants.MAX_RETRY_ATTEMPTS + "), it will be discarded");
                        processedMessages.add(deadLetterMessage);
                        continue;
                    }
                    // Increment retry count
                    deadLetterMessage.incrementRetryCount();
                    // Try to resend to main queue
                    _log.info("Attempting to resend message " + deadLetterMessage.getMessageId() + " to main queue, retry attempt "
                            + deadLetterMessage.getRetryCount());
                    boolean success = eventMessageProducer.publishMessage(deadLetterMessage.getOriginalMessage());
                    if (success)
                    {
                        _log.info("Successfully reprocessed message " + deadLetterMessage.getMessageId());
                    }
                    else
                    {
                        _log.warn("Failed to reprocess message " + deadLetterMessage.getMessageId() + ", will try again later");
                        // Create new DLQ message with incremented retry count
                        TextMessage newDlqMessage = session.createTextMessage(deadLetterMessage.toString());
                        newDlqMessage.setStringProperty("messageId", deadLetterMessage.getMessageId());
                        newDlqMessage.setStringProperty("eventType", deadLetterMessage.getOriginalMessage().getEventType());
                        newDlqMessage.setLongProperty("companyId", deadLetterMessage.getOriginalMessage().getCompanyId());
                        newDlqMessage.setStringProperty("modelName", deadLetterMessage.getOriginalMessage().getModelName());
                        newDlqMessage.setIntProperty("retryCount", deadLetterMessage.getRetryCount());
                        newDlqMessage.setLongProperty("createdTime", deadLetterMessage.getCreatedTime().getTime());
                        if (deadLetterMessage.getLastRetryTime() != null)
                        {
                            newDlqMessage.setLongProperty("lastRetryTime", deadLetterMessage.getLastRetryTime().getTime());
                        }
                        // Create a producer and send the message back to DLQ
                        session.createProducer(dlq).send(newDlqMessage);
                    }
                    processedMessages.add(deadLetterMessage);
                }
                catch (Exception e)
                {
                    _log.error("Error processing DLQ message: " + e.getMessage(), e);
                }
            }
            _log.info("Completed DLQ processor execution, processed " + processedMessages.size() + " messages");
            consumer.close();
        }
        catch (Exception e)
        {
            _log.error("Error during DLQ processing: " + e.getMessage(), e);
        }
        finally
        {
            closeJMSResources();
            processing = false;
        }
    }


    /**
     * Manual trigger for processing the dead letter queue. This can be called from an
     * admin interface to force processing.
     */
    public void triggerProcessing()
    {
        _log.info("Manual trigger for DLQ processing received");
        processDeadLetterQueue();
    }
}