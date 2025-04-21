package com.alepo.se.crm.provisioning.webhook;

/**
 * Constants for webhook operations
 */
public class WebhookConstants
{

    // Default queue name for event messages
    public static final String DEFAULT_QUEUE_NAME = "webhook_event_queue";
    // Dead letter queue for failed messages
    public static final String DEAD_LETTER_QUEUE_NAME = "webhook_dead_letter_queue";
    // Maximum number of retry attempts for dead letter queue messages
    public static final int MAX_RETRY_ATTEMPTS = 5;
    // Default delay between retries in milliseconds (5 minutes)
    public static final long DEFAULT_RETRY_DELAY = 300000;
    String DEFAULT_BROKER_URL = "tcp://localhost:61616";
    String CLIENT_ID_PREFIX = "webhook-consumer-";
}