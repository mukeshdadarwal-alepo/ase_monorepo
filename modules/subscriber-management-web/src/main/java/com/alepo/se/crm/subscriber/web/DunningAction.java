package com.alepo.se.crm.subscriber.web;

import com.alepo.se.administrator.utils.ActionResponseClass;
import com.liferay.portal.kernel.util.StringPool;
import javax.portlet.ActionRequest;
import com.liferay.portal.kernel.util.StringPool;
import com.alepo.se.workflow.handler.DelegateContext;
import javax.portlet.PortletURL;

public class DunningAction extends GenericPortlet
{
    public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
    {
        logger.info("revokeDunning_checkBox :" + actionRequest.getParameter("revokeDunning_checkBox"));
        logger.info("suspendDunning_checkBox :" + actionRequest.getParameter("suspendDunning_checkBox"));
        
        boolean revokeDunning = "on".equals(actionRequest.getParameter("revokeDunning_checkBox"))? true : false;
        boolean suspendDunning = "on".equals(actionRequest.getParameter("suspendDunning_checkBox"))? true : false;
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