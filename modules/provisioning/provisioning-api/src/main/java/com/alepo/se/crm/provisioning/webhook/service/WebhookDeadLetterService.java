package com.alepo.se.crm.provisioning.webhook.service;

import com.alepo.se.crm.provisioning.webhook.model.WebhookDeadLetterMessage;
import java.util.List;


/**
 * Service interface for managing webhook dead letter queue operations.
 */
public interface WebhookDeadLetterService
{

    /**
     * Add a failed webhook message to the dead letter queue
     * 
     * @param message The webhook message that failed to deliver
     */
    void addToDeadLetterQueue(WebhookDeadLetterMessage message);


    /**
     * Retrieve messages from the dead letter queue that are ready for retry
     * 
     * @param maxMessages Maximum number of messages to retrieve
     * @return List of messages ready for retry
     */
    List<WebhookDeadLetterMessage> getMessagesForRetry(int maxMessages);


    /**
     * Remove a message from the dead letter queue after successful processing
     * 
     * @param webhookConfigId The ID of the webhook configuration
     * @param messageId The ID of the message to remove
     */
    void removeFromDeadLetterQueue(long webhookConfigId, long messageId);


    /**
     * Update retry information for a message after a failed retry attempt
     * 
     * @param message The message that failed retry
     */
    void updateRetryStatus(WebhookDeadLetterMessage message);
}