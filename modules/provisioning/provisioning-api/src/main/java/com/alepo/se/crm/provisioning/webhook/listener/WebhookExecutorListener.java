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
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
    private EventMessageProducer eventMessageProducer;
    @Reference
    private DelegateHandlerService _delegateHandlerService;


    @Override
    public void processResponse(DelegateContext ctx, DelegateResponse response)
    {
        // Check provisioning and legacy mode flags
        boolean provisioningLegacyEnabled = GetterUtil.getBoolean(PropsUtil.get("provisioning.legacy.application"), false);
        boolean legacyEnabled = GetterUtil.getBoolean(PropsUtil.get("legacy.application"), true);
        if (provisioningLegacyEnabled)
        {
            logger.info("Provisioning is enabled (provisioning.legacy.application=true), skipping webhook workflow.");
            return;
        }
        if (legacyEnabled)
        {
            logger.info("Legacy mode is not enabled (legacy.application=false), skipping webhook workflow.");
            return;
        }
        try
        {
            logger.info("Subscriber created: ");
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            Map<String, Object> modelData = new HashMap<String, Object>();
            String eventName = "";
            String className = "";
            Map<String, String> webhooksList = new HashMap<>();
            if (ctx.getOperationCode().equalsIgnoreCase("addSubscriber"))
            {
                eventName = "subscriber.created";
                className = Subscriber.class.getName();
                webhooksList = processWebhooksList(webhooksList, eventName, className);
            }
            else if (ctx.getOperationCode().equalsIgnoreCase("deleteSubscriber"))
            {
                eventName = "subscriber.deleted";
                className = Subscriber.class.getName();
                webhooksList = processWebhooksList(webhooksList, eventName, className);
            }
            else if (ctx.containsKey("event.update") && ctx.getStringValue("event.update") == StringPoolExt.TRUE)
            {
                eventName = "subscriber.updated";
                className = Subscriber.class.getName();
                webhooksList = processWebhooksList(webhooksList, eventName, className);
            }
            if (ctx.containsKey("event.create.service"))
            {
                eventName = "servicetransaction.purchased";
                className = "com.alepo.se.crm.subscriber.model.Service";
                webhooksList = processWebhooksList(webhooksList, eventName, className);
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
                webhooksList = processWebhooksList(webhooksList, eventName, className);
            }
            if (eventName.isBlank())
            {
                return;
            }
            if (className.equalsIgnoreCase(Subscriber.class.getName()))
            {
                Map<String, Result> detailedCompareResult = (Map<String, Result>) ctx.getValue("detailedCompareResult");
                if (detailedCompareResult != null)
                {
                    modelData.putAll(detailedCompareResult);
                }
            }
            if (ctx.containsKey(ServicesTransactions.class.getName()))
            {
                Object servicesTransactionsValue = ctx.getValue(ServicesTransactions.class.getName());
                List<ServicesTransactions> servicesTransactionsList = new ArrayList<>();
                if (servicesTransactionsValue instanceof List)
                {
                    List<ServicesTransactions> tempList = (List<ServicesTransactions>) servicesTransactionsValue;
                    servicesTransactionsList.addAll(tempList);
                }
                else if (servicesTransactionsValue instanceof ServicesTransactions)
                {
                    servicesTransactionsList.add((ServicesTransactions) servicesTransactionsValue);
                }
                else
                {
                    logger.warn("Unexpected type for ServicesTransactions: " + servicesTransactionsValue.getClass().getName());
                }
                if (!servicesTransactionsList.isEmpty())
                {
                    int idx = 1;
                    for (ServicesTransactions servicesTransactions : servicesTransactionsList)
                    {
                        modelData.put("service" + idx, Long.valueOf(servicesTransactions.getServiceTransactionIndex()));
                        idx++;
                    }
                    try
                    {
                        subscriber = SubscriberLocalServiceUtil
                                .getSubscriber(((ServicesTransactions) servicesTransactionsList.get(0)).getUserIndex());
                    }
                    catch (Exception e)
                    {
                    }
                }
            }
            logger.info("Subscriber created: " + subscriber.getSubscriberId());
            Map<String, Object> subscriberAttributes = extractModelData(subscriber);
            modelData.putAll(subscriberAttributes);
            webhooksList.entrySet().forEach(entry -> {
                publishEvent(entry.getKey(), entry.getValue(), modelData, Long.valueOf(String.valueOf(subscriberAttributes.get("companyId"))));
            });
        }
        catch (Exception e)
        {
            logger.error("Error publishing subscriber.created event: " + e.getMessage(), e);
            throw new ModelListenerException(e);
        }
    }


    protected Map<String, String> processWebhooksList(Map<String, String> webhooksList, String eventName, String className)
    {
        webhooksList.put(eventName, className);
        return webhooksList;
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
            boolean published = eventMessageProducer.publishMessage(eventMessage);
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
        Map<String, Object> subscriberObject = subscriber.getModelAttributes();
        subscriberObject.put("password", subscriber.getPassword());
        subscriberObject.put("productName", subscriber.getProductName());
        return subscriberObject;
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
