package com.alepo.se.crm.subscriber.web;

import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.petra.string.StringPool;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;


/**
 * The DunningAction class extends the GenericPortlet class to provide specific
 * functionality for dunning actions. It encapsulates the logic required to handle portlet
 * requests related to dunning processes, such as sending reminders or suspending services
 * for overdue accounts.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class DunningAction extends GenericPortlet
{

    /**
     * Processes a specific action request for a portlet and returns the corresponding
     * action response. This method handles the action request by performing operations
     * based on the given entity class. It uses the provided PortletURL to generate a
     * response URL for redirect or other purposes.
     *
     * @param actionRequest The action request object containing the client's request
     *            information.
     * @param url The portlet URL to which the response should be directed.
     * @param entity The class of the entity on which the action is to be performed.
     * @return An instance of ActionResponseClass representing the response to the action
     *         request.
     * @throws Exception if an error occurs during the processing of the action request.
     *
     * @AIGeneratedComment.
     */
    public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
    {
        logger.info("revokeDunning_checkBox :" + actionRequest.getParameter("revokeDunning_checkBox"));
        logger.info("suspendDunning_checkBox :" + actionRequest.getParameter("suspendDunning_checkBox"));
        boolean revokeDunning = "on".equals(actionRequest.getParameter("revokeDunning_checkBox")) ? true : false;
        boolean suspendDunning = "on".equals(actionRequest.getParameter("suspendDunning_checkBox")) ? true : false;
        String command = StringPool.BLANK;
        if (revokeDunning && suspendDunning)
        {
            command = "revokeSuspendDunning";
        }
        else if (revokeDunning)
        {
            command = "revokeDunning";
        }
        else if (suspendDunning)
        {
            command = "suspendDunning";
        }
        logger.info("command" + command);
        DelegateContext ctx = createContext(actionRequest);
        ctx.setOperationCode(command);
        return processOperation(ctx);
    }
}