/*
 * Alepo Copyright
 */
package com.alepo.se.crm.provisioning.web.portlet;

import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;


/**
 * The class ProvisioningLogAction allows to view all the logs for any action performed
 * and the response message received for the action.
 */
public class ProvisioningLogAction extends GenericPortlet
{

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.se.administrator.portlet.GenericPortlet#processSpecific(ActionRequest,
     * PortletURL, Class)
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String cmd = ParamUtil.getString(req, "CMD");
        if (cmd.equals("executeProvisioning"))
        {
            return processExecuteProvisioning(req, url, entity);
        }
        return super.processSpecific(req, url, entity);
    }


    /**
     * Processes an action request and executes provisioning.
     *
     * @param req the req
     * @param url the url
     * @param entity the entity
     * @return the action response class
     * @throws Exception the exception
     */
    private ActionResponseClass processExecuteProvisioning(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        DelegateContext ctx = new DelegateContext();
        ctx.setOperationCode("provisioningCommandExecute");
        // adding product name for further processing in context
        ctx.getKeyparamMap().putAll(CommonUtils.convertStringArrayTOString(req.getParameterMap()));
        ctx.getKeyparamMap().put("executingUserIndex", PortalUtil.getUser(req).getUserId() + "");
        DelegateResponse response = DelegateHandler.getInstance().process(ctx);
        return new ActionResponseClass(response.getStatusCode(), response.getStatusMessage());
    }
}