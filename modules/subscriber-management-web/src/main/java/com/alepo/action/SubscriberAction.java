/*
 * Alepo Copyright
 */
package com.alepo.action;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;

import com.alepo.action.utils.ServiceUtil;
import com.alepo.ase.action.ActionResponseClass;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;


// TODO: Auto-generated Javadoc
/**
 * The class SubscriberAction will be used to retrieve the list of subscriber and render
 * it on JSPs. It also converts the request parameters to API compatible parameters.
 */
public class SubscriberAction extends GenericAction
{

    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.action.GenericAction#processSpecific(ActionRequest, PortletURL,
     * Class)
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
     * @see com.alepo.action.GenericAction#overrideDeleteContext(DelegateContext, String)
     */
    @Override
    public void overrideDeleteContext(DelegateContext ctx, String primaryKey)
    {
        ctx.setValue("subscriberIndex", primaryKey);
    }
}
