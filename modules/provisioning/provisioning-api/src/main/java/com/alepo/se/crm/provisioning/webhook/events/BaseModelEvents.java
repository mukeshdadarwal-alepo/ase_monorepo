package com.alepo.se.crm.provisioning.webhook.events;

import com.alepo.se.crm.provisioning.webhook.producer.EventMessageProducer;
import com.alepo.se.crm.provisioning.webhook.producer.model.EventMessage;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.BaseModel;
import com.liferay.portal.kernel.model.BaseModelListener;

import java.util.Map;


/**
 * Base class for model events that provides common functionality for publishing events.
 * This class can be extended by other model event classes to reuse the event publishing
 * logic.
 *
 * @author AIGenerated
 */
public abstract class BaseModelEvents<T extends BaseModel<T>> extends BaseModelListener<T>
{

    private static final Log _log = LogFactoryUtil.getLog(BaseModelEvents.class);
    private EventMessageProducer eventMessageProducer;


    protected EventMessageProducer getEventMessageProducer()
    {
        return eventMessageProducer;
    }


    protected void setEventMessageProducer(EventMessageProducer eventMessageProducer)
    {
        this.eventMessageProducer = eventMessageProducer;
    }


    /**
     * Creates and publishes an event message for a model action.
     *
     * @param model The model being modified
     * @param eventType The type of event (created, updated, deleted)
     * @param modelName The name of the model class
     * @param modelData Map containing model data to be included in the event
     * @return true if event was published successfully, false otherwise
     */
    protected boolean publishEvent(T model, String eventType, String modelName, Map<String, Object> modelData)
    {
        try
        {
            // Create event message
            EventMessage eventMessage = new EventMessage();
            eventMessage.setEventType(eventType);
            eventMessage.setModelName(modelName);
            eventMessage.setModelData(modelData);
            // Get companyId from model if available
            Map<String, Object> attributes = model.getModelAttributes();
            eventMessage.setCompanyId(Long.valueOf(String.valueOf(attributes.get("companyId"))));
            // Publish to message broker
            boolean published = getEventMessageProducer().publishMessage(eventMessage);
            if (!published)
            {
                _log.error("Failed to publish " + eventType + " event for model: " + modelName);
            }
            return published;
        }
        catch (Exception e)
        {
            _log.error("Error publishing event: " + e.getMessage(), e);
            return false;
        }
    }


    /**
     * Extract model-specific data to be included in the event message. Implementors
     * should extract relevant fields from the model.
     *
     * @param model The model being modified
     * @return Map containing model data
     */
    protected abstract Map<String, Object> extractModelData(T model);
}