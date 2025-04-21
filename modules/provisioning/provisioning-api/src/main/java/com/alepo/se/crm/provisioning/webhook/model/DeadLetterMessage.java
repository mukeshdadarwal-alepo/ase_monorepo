package com.alepo.se.crm.provisioning.webhook.model;

import java.util.Date;


/**
 * Represents a message in the dead letter queue. This class wraps the original event
 * message along with metadata about failure and retry attempts.
 */
public class DeadLetterMessage
{

    private EventMessage originalMessage;
    private String errorMessage;
    private Date createdTime;
    private Date lastRetryTime;
    private int retryCount;
    private String messageId;


    public DeadLetterMessage()
    {
        this.createdTime = new Date();
        this.retryCount = 0;
    }


    public DeadLetterMessage(EventMessage originalMessage, String errorMessage)
    {
        this();
        this.originalMessage = originalMessage;
        this.errorMessage = errorMessage;
    }


    public DeadLetterMessage(EventMessage originalMessage, String errorMessage, String messageId)
    {
        this(originalMessage, errorMessage);
        this.messageId = messageId;
    }


    public EventMessage getOriginalMessage()
    {
        return originalMessage;
    }


    public void setOriginalMessage(EventMessage originalMessage)
    {
        this.originalMessage = originalMessage;
    }


    public String getErrorMessage()
    {
        return errorMessage;
    }


    public void setErrorMessage(String errorMessage)
    {
        this.errorMessage = errorMessage;
    }


    public Date getCreatedTime()
    {
        return createdTime;
    }


    public void setCreatedTime(Date createdTime)
    {
        this.createdTime = createdTime;
    }


    public Date getLastRetryTime()
    {
        return lastRetryTime;
    }


    public void setLastRetryTime(Date lastRetryTime)
    {
        this.lastRetryTime = lastRetryTime;
    }


    public int getRetryCount()
    {
        return retryCount;
    }


    public void setRetryCount(int retryCount)
    {
        this.retryCount = retryCount;
    }


    public void incrementRetryCount()
    {
        this.retryCount++;
        this.lastRetryTime = new Date();
    }


    public String getMessageId()
    {
        return messageId;
    }


    public void setMessageId(String messageId)
    {
        this.messageId = messageId;
    }


    @Override
    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("{\"messageId\":\"").append(messageId).append("\",\"originalMessage\":").append(originalMessage).append(",\"errorMessage\":\"")
                .append(errorMessage.replace("\"", "\\\"")).append("\",\"retryCount\":").append(retryCount).append(",\"createdTime\":")
                .append(createdTime.getTime());
        if (lastRetryTime != null)
        {
            sb.append(",\"lastRetryTime\":").append(lastRetryTime.getTime());
        }
        sb.append("}");
        return sb.toString();
    }
}