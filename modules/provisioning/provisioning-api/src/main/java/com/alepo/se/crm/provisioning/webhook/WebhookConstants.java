package com.alepo.se.crm.provisioning.webhook;

public interface WebhookConstants
{

    String DEFAULT_BROKER_URL = "tcp://localhost:61616";
    String DEFAULT_QUEUE_NAME = "model.events.queue";
    String CLIENT_ID_PREFIX = "webhook-consumer-";
}