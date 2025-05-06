package com.alepo.se.crm.provisioning.webhook.listener;

import com.alepo.se.administrator.utils.Result;
import com.alepo.se.crm.provisioning.webhook.model.EventMessage;
import com.alepo.se.crm.provisioning.webhook.producer.EventMessageProducer;
import com.alepo.se.crm.subscriber.constants.ProvisioningConstants;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateHandlerService;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.handler.listener.DelegatePostOperationListener;
import com.liferay.portal.kernel.exception.ModelListenerException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.Map;

import org.osgi.framework.BundleContext;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Modified;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, service = DelegatePostOperationListener.class)
public class WebhookExecutorListener implements DelegatePostOperationListener
{

    private static Log logger = LogFactoryUtil.getLog(WebhookExecutorListener.class);
    @Reference
    private DelegateHandlerService _delegateHandlerService;


    @Override
    public void processResponse(DelegateContext ctx, DelegateResponse response)
    {
        try
        {
            logger.info("Subscriber created: ");
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            Map<String, Object> modelData = new HashMap<String, Object>();
            String eventName = "";
            String className = "";
            if (ctx.getOperationCode().equalsIgnoreCase("addSubscriber"))
            {
                eventName = "subscriber.created";
                className = Subscriber.class.getName();
            }
            else if (ctx.getOperationCode().equalsIgnoreCase("deleteSubscriber"))
            {
                eventName = "subscriber.deleted";
                className = Subscriber.class.getName();
            }
            else if (ctx.containsKey("event.update") && ctx.getStringValue("event.update") == StringPoolExt.TRUE)
            {
                eventName = "subscriber.updated";
                className = Subscriber.class.getName();
            }
            else if (ctx.containsKey("event.create.service"))
            {
                eventName = "servicetransaction.purchased";
                className = ServicesTransactions.class.getName();
            }
            else if (ctx.containsKey("event.update.service"))
            {
                if (ctx.getStringValue("event.update.service").equalsIgnoreCase(ProvisioningConstants.SERVICESONUPDATECOMMAND))
                {
                    eventName = "servicetransaction.updated";
                }
                else
                {
                    eventName = "servicetransaction.cancelled";
                }
                className = "com.alepo.se.crm.subscriber.model.Service";
            }
            if (eventName.isBlank())
            {
                return;
            }
            if (className.equalsIgnoreCase(Subscriber.class.getName()))
            {
                Map<String, Result> detailedCompareResult = (Map<String, Result>) ctx.getValue("detailedCompareResult");
                modelData.putAll(detailedCompareResult);
            }
            if (ctx.containsKey(ServicesTransactions.class.getName()))
            {
                ServicesTransactions servicesTransactions = (ServicesTransactions) ctx.getValue(ServicesTransactions.class.getName());
                modelData.putAll(servicesTransactions.getModelAttributes());
                subscriber = SubscriberLocalServiceUtil.getSubscriber(servicesTransactions.getUserIndex());
            }
            logger.info("Subscriber created: " + subscriber.getSubscriberId());
            Map<String, Object> subscriberAttributes = extractModelData(subscriber);
            modelData.putAll(subscriberAttributes);
            publishEvent(eventName, className, modelData, Long.valueOf(String.valueOf(subscriberAttributes.get("companyId"))));
        }
        catch (Exception e)
        {
            logger.error("Error publishing subscriber.created event: " + e.getMessage(), e);
            throw new ModelListenerException(e);
        }
    }

    // @Reference
    private EventMessageProducer eventMessageProducer;


    protected EventMessageProducer getEventMessageProducer()
    {
        return new EventMessageProducer();
    }


    protected boolean publishEvent(String eventType, String modelName, Map<String, Object> modelData, long companyId)
    {
        try
        {
            // Create event message
            EventMessage eventMessage = new EventMessage();
            eventMessage.setEventType(eventType);
            eventMessage.setModelName(modelName);
            eventMessage.setModelData(modelData);
            eventMessage.setCompanyId(companyId);
            // Publish to message broker
            boolean published = getEventMessageProducer().publishMessage(eventMessage);
            if (!published)
            {
                logger.info("Failed to publish " + eventType + " event for model: " + modelName);
            }
            return published;
        }
        catch (Exception e)
        {
            logger.error("Error publishing event: " + e.getMessage(), e);
            return false;
        }
    }


    protected Map<String, Object> extractModelData(Subscriber subscriber)
    {
        return subscriber.getModelAttributes();
    }


    public void registerListeners()
    {
        logger.info("registerListeners Rollback called");
        DelegateHandler.getInstance().registerPostListener(this);
    }


    @Activate
    @Modified
    protected void activate(BundleContext bundleContext)
    {
        logger.info("Webhook PostListener.activate()");
        try
        {
            _delegateHandlerService.registerPostListener(this);
        }
        catch (Exception ex)
        {
            logger.error("Error in executing post response: " + ex.getMessage());
        }
    }
}
