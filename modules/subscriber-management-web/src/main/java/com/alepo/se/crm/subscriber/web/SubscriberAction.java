/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.web;

import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.subscriber.action.utils.ServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;


// TODO: Auto-generated Javadoc
/**
 * The class SubscriberAction will be used to retrieve the list of subscriber and render
 * it on JSPs. It also converts the request parameters to API compatible parameters.
 */
public class SubscriberAction extends GenericPortlet
{

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.se.administrator.portlet.GenericPortlet#processSpecific(ActionRequest,
     * PortletURL, Class)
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


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.se.administrator.portlet.GenericPortlet#overrideDeleteContext(
     * DelegateContext, String)
     */
    @Override
    public void overrideDeleteContext(DelegateContext ctx, String primaryKey)
    {
        ctx.setValue("subscriberIndex", primaryKey);
    }
}