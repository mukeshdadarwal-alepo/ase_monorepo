package com.alepo.se.crm.provisioning.webhook.listener;

import com.alepo.se.administrator.utils.Result;
import com.alepo.se.crm.provisioning.webhook.WebhookUtil;
import com.alepo.se.crm.provisioning.webhook.model.EventMessage;
import com.alepo.se.crm.provisioning.webhook.producer.EventMessageProducer;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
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
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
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
            if (!WebhookUtil.isWebhookOperationSupported(ctx.getOperationCode()))
            {
                return;
            }
            logger.info("Processing webhook event for operation: " + ctx.getOperationCode());
            Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
            Map<String, Object> modelData = new HashMap<String, Object>();
            String eventName = ctx.getOperationCode();
            String modelName = StringUtils.EMPTY;
            if (ctx.containsKey("event.update"))
            {
                modelName = Subscriber.class.getName();
                Map<String, Result> detailedCompareResult = (Map<String, Result>) ctx.getValue("detailedCompareResult");
                if (detailedCompareResult != null)
                {
                    modelData.put("detailedCompareResult", detailedCompareResult);
                }
            }
            if (ctx.containsKey("event.update.service") || ctx.containsKey("event.create.service"))
            {
                modelName = "com.alepo.se.crm.subscriber.model.Service";
                if (ctx.containsKey(ServicesTransactions.class.getName()))
                {
                    Object servicesTransactionsValue = ctx.getValue(ServicesTransactions.class.getName());
                    List<ServicesTransactions> servicesTransactionsList = new ArrayList<>();
                    if (servicesTransactionsValue instanceof List)
                    {
                        servicesTransactionsList.addAll((List<ServicesTransactions>) servicesTransactionsValue);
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
                        Map<String, Object> serviceMap = new HashMap<String, Object>();
                        int idx = 1;
                        for (ServicesTransactions servicesTransactions : servicesTransactionsList)
                        {
                            // Store value as "serviceTransactionIndex_serviceIndex"
                            // format
                            String serviceValue = servicesTransactions.getServiceTransactionIndex() + "_" + servicesTransactions.getServiceIndex();
                            serviceMap.put("service" + idx, serviceValue);
                            idx++;
                        }
                        modelData.put("serviceMap", serviceMap);
                        try
                        {
                            if (subscriber == null)
                            {
                                subscriber = SubscriberLocalServiceUtil
                                        .getSubscriber(((ServicesTransactions) servicesTransactionsList.get(0)).getUserIndex());
                            }
                        }
                        catch (Exception e)
                        {
                            logger.error("Failed to fetch subscriber from servicesTransaction");
                        }
                    }
                }
            }
            if (subscriber != null)
            {
                modelData.put("subscriberIndex", subscriber.getSubscriberIndex());
            }
            addOperationDetails(ctx, modelData);
            publishEvent(eventName, modelName, modelData, subscriber.getCompanyId());
        }
        catch (Exception e)
        {
            logger.error("Error publishing webhook event: " + e.getMessage(), e);
            throw new ModelListenerException(e);
        }
    }


    private void addOperationDetails(DelegateContext ctx, Map<String, Object> modelData)
    {
        Map<String, Object> operationDetails = new HashMap<>();
        operationDetails.put("operationComment", ctx.getStringValue("operationComment"));
        operationDetails.put("operationTimeStamp", new Date());
        operationDetails.put("operatorId", ctx.getPerformedBy());
        modelData.put("operationDetails", operationDetails);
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
                logger.error("Failed to execute some or all webhooks for event " + eventType);
            }
            return published;
        }
        catch (Exception e)
        {
            logger.error("Error publishing event: " + e.getMessage(), e);
            return false;
        }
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
            logger.info("Webhook PostListener activated successfully");
        }
        catch (Exception ex)
        {
            logger.error("Error in activating webhook post listener: " + ex.getMessage(), ex);
        }
    }
}
