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
 * The ProvisioningLogAction class extends the GenericPortlet and provides action handling
 * capabilities specific to provisioning logs. This class is designed to receive portlet
 * action requests, process those requests by invoking the appropriate provisioning
 * methods, and generate responses that reflect the outcome of the action.
 *
 * It serves as a controller in the context of a portlet, managing the flow of data
 * between the user interface and the backend provisioning system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ProvisioningLogAction extends GenericPortlet
{

    /**
     * Processes a specific action request for an entity. This method is typically invoked
     * to handle custom actions that are not covered by the standard provisioning process.
     * It may involve additional logic or steps that are unique to the entity or action
     * being processed.
     *
     * @param req The action request object containing the data required for processing
     *            the specific action.
     * @param url The portlet URL to which the response will be sent.
     * @param entity The class of the entity for which the specific action is being
     *            processed.
     * @return An instance of ActionResponseClass containing the outcome of the action
     *         processing.
     * @throws Exception If there is any issue in processing the specific action.
     *
     * @AIGeneratedComment.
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
     * Executes the provisioning process for a given entity. This method is responsible
     * for handling the provisioning logic, which may include creating, updating, or
     * deleting resources associated with the entity. It uses the provided ActionRequest
     * and PortletURL to perform actions and generate the appropriate response.
     *
     * @param req The action request object containing the necessary data to process the
     *            provisioning.
     * @param url The portlet URL to which the response will be sent.
     * @param entity The class of the entity that is being provisioned.
     * @return An instance of ActionResponseClass containing the results of the
     *         provisioning operation.
     * @throws Exception If there is an error during the provisioning process.
     *
     * @AIGeneratedComment.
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