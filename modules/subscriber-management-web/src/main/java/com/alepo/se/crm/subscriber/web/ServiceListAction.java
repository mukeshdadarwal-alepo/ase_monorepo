/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.web;

import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletConfig;
import javax.portlet.PortletURL;
import javax.portlet.RenderRequest;
import javax.portlet.RenderResponse;

import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.subscriber.action.utils.AvailableServiceUtil;
import com.alepo.se.crm.subscriber.action.utils.ServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.utils.constants.StringPoolExt;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.StringPool;


// TODO: Auto-generated Javadoc
/**
 * The class ServiceListAction extends an action to get the list of service options and render it on JSPs.
 */
public class ServiceListAction extends GenericPortlet
{

    /* (non-Javadoc)
     * @see com.alepo.se.administrator.portlet.GenericPortlet#processSpecific(ActionRequest, PortletURL, Class)
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
    {
        DelegateContext ctx = super.createContext(actionRequest);
        String cmd = actionRequest.getParameter(StringPoolExt.CMD);
        if ("purchaseService".equalsIgnoreCase(cmd))
        {
            ServiceUtil.convertServiceParametersForUpdateOrPurchase(ctx);
            return super.processOperation(ctx);
        }
        else
        {
            return super.processSpecific(actionRequest, url, entity);
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.se.administrator.portlet.GenericPortlet#renderSpecific(ActionMapping, ActionForm, PortletConfig, RenderRequest, RenderResponse)
     */
    @Override
    public ActionForward renderSpecific( RenderRequest renderRequest,
            RenderResponse renderResponse)
    {
        String cmd = renderRequest.getParameter(StringPoolExt.CMD);
        String portletName = config.getPortletName();
        if ("purchaseService".equalsIgnoreCase(cmd))
        {
            String subscriberId = ParamUtil.getString(renderRequest, "subscriberId");
            String serviceName = ParamUtil.getString(renderRequest, "serviceName");
            String serviceOptionName = ParamUtil.getString(renderRequest, "serviceOptionName");
            Map<String, String>[] availableServiceRowMap = AvailableServiceUtil.getAvailableServiceRowMap(subscriberId, serviceName,
                    serviceOptionName);
            renderRequest.setAttribute("availableServiceRowMap", availableServiceRowMap);
            return mapping.findForward("ase." + portletName + StringPool.PERIOD + cmd);
        }
        else
        {
            return super.renderSpecific(mapping, form, config, renderRequest, renderResponse);
        }
    }
}