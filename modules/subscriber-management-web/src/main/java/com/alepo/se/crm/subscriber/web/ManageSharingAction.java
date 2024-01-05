/**
 * 
 */
package com.alepo.se.crm.subscriber.web;

import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.util.ParamUtil;

import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;


/**
 * @author alepo
 *
 */
public class ManageSharingAction extends GenericPortlet
{

    /**
     * 
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
    {
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        actionResponseClass.setStatusCode(9999);
        actionResponseClass.setStatusText(SubscriberManagementErrorKeys.KEY_FAILED);
        DelegateContext ctx = null;
        String CMD = ParamUtil.getString(actionRequest, StringPoolExt.CMD);
        if ("childSharedLimitsList".equalsIgnoreCase(CMD))
        {
            ctx = super.createContext(actionRequest);
            ctx.getKeyparamMap().put("subscriberId", actionRequest.getParameter("subscriberId"));
            ctx.getKeyparamMap().put("subscriberIndex", actionRequest.getParameter("subscriberIndex"));
            ctx.getKeyparamMap().put("command", "getChildSharedLimitsList");
            DelegateResponse response = DelegateHandler.getInstance().process(ctx, "getChildSharedLimitsList");
            if (response.getStatusCode() == 0)
            {
                Map<String, Object> childSharedLimitsList = response.getKeyparamMap();
                logger.info("Response found : " + childSharedLimitsList);
                actionResponseClass.setStatusCode(0);
                actionResponseClass.setStatusText(SubscriberManagementErrorKeys.KEY_SUCCESS);
                actionResponseClass.setAdditionalAttributes(UIHelper.getJSONObject(response.getKeyparamMap()));
            }
            else
            {
                logger.info("Response not found.");
            }
        }
        else
        {
            return super.processSpecific(actionRequest, url, entity);
        }
        return actionResponseClass;
    }
}