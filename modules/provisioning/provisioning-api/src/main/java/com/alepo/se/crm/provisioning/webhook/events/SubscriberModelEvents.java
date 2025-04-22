package com.alepo.se.crm.provisioning.webhook.events;

import com.alepo.se.crm.provisioning.webhook.producer.EventMessageProducer;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.ModelListener;

import java.util.Map;

import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


/**
 * Model listener for Subscriber entity that publishes events to ActiveMQ. Listens for
 * create, update, and delete events on Subscriber models.
 *
 * @author AIGenerated
 */
@Component(immediate = true, service = ModelListener.class)
public class SubscriberModelEvents extends BaseModelEvents<Subscriber>
{

    private static final Log _log = LogFactoryUtil.getLog(SubscriberModelEvents.class);


    @Reference
    protected void setEventMessageProducer(EventMessageProducer eventMessageProducer)
    {
        super.setEventMessageProducer(eventMessageProducer);
    }


    @Override
    public void onAfterCreate(Subscriber subscriber) throws ModelListenerException
    {
        try
        {
            _log.debug("Subscriber created: " + subscriber.getSubscriberId());
            publishEvent(subscriber, "subscriber.created", Subscriber.class.getName(), extractModelData(subscriber));
        }
        catch (Exception e)
        {
            _log.error("Error publishing subscriber.created event: " + e.getMessage(), e);
            throw new ModelListenerException(e);
        }
    }


    @Override
    public void onAfterUpdate(Subscriber subscriber) throws ModelListenerException
    {
        try
        {
            _log.debug("Subscriber updated: " + subscriber.getSubscriberId());
            publishEvent(subscriber, "subscriber.updated", Subscriber.class.getName(), extractModelData(subscriber));
        }
        catch (Exception e)
        {
            _log.error("Error publishing subscriber.updated event: " + e.getMessage(), e);
            throw new ModelListenerException(e);
        }
    }


    @Override
    public void onAfterRemove(Subscriber subscriber) throws ModelListenerException
    {
        try
        {
            _log.debug("Subscriber removed: " + subscriber.getSubscriberId());
            publishEvent(subscriber, "subscriber.deleted", Subscriber.class.getName(), extractModelData(subscriber));
        }
        catch (Exception e)
        {
            _log.error("Error publishing subscriber.deleted event: " + e.getMessage(), e);
            throw new ModelListenerException(e);
        }
    }


    @Override
    protected Map<String, Object> extractModelData(Subscriber subscriber)
    {
        return subscriber.getModelAttributes();
    }
}