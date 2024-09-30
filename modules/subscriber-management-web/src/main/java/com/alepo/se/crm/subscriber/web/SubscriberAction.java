package com.alepo.se.crm.subscriber.web;

import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.subscriber.action.utils.ServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.utils.PipelineOperationsConstants;


import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;


/**
 * The SubscriberAction class extends the GenericPortlet class to provide custom portlet
 * actions. It is used to define portlet behavior specific to subscriber management such
 * as subscription actions, profile updates, and other subscriber-related operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SubscriberAction extends GenericPortlet
{

    /**
     * Processes a specific action request and returns a response object. This method
     * handles the business logic associated with the actionRequest and generates a URL
     * using the provided portlet URL. It may throw an exception if processing fails.
     *
     * @param actionRequest The action request to be processed.
     * @param url The portlet URL used to generate a response URL.
     * @param entity The class type of the entity involved in the action.
     * @return An instance of ActionResponseClass representing the outcome of the
     *         processing.
     * @throws Exception if any error occurs during the processing of the action request.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
    {
        DelegateContext ctx = super.createContext(actionRequest);
        if ("addSubscriber".equalsIgnoreCase(ctx.getOperationCode()))
        {
            ServiceUtil.convertServiceParametersForAddSubscriber(ctx);
            return super.processOperation(ctx);
        }
        if ("addSubscriptionService".equalsIgnoreCase(ctx.getOperationCode()))
        {
            ServiceUtil.convertServiceParametersForAddSubscriber(ctx);
            return super.processOperation(ctx);
        }
        else if ("updateSubscriberService".equalsIgnoreCase(ctx.getOperationCode()))
        {
            ServiceUtil.convertServiceParametersForUpdateOrPurchase(ctx);
            return super.processOperation(ctx);
        }
        else if ("SwitchProduct".equalsIgnoreCase(ctx.getOperationCode()))
        {
            ServiceUtil.convertServiceParameters(ctx);
            return super.processOperation(ctx);
        }
        else if (PipelineOperationsConstants.SWITCHPRODUCTCONFIGEOP.equalsIgnoreCase(ctx.getOperationCode()))
        {
            ServiceUtil.convertServiceParameters(ctx);
            return super.processOperation(ctx);
        }
        else if ("updateSubscriberTags".equalsIgnoreCase(ctx.getOperationCode()))
        {
            SystemConfigurationsLocalServiceUtil.updateSystemGlobalTags(ctx.getStringValue("tags"));
            return super.processSpecific(actionRequest, url, entity);
        }
        else
        {
            return super.processSpecific(actionRequest, url, entity);
        }
    }


    /**
     * Overrides the default delete context behavior for a specific delegate context. This
     * method provides custom logic for deleting context data associated with the given
     * primary key.
     *
     * @param ctx The delegate context in which the delete operation is to be performed.
     * @param primaryKey The primary key identifying the context data to be deleted.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void overrideDeleteContext(DelegateContext ctx, String primaryKey)
    {
        ctx.setValue("subscriberIndex", primaryKey);
    }
}