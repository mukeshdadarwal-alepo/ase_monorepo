/*
 * Alepo Copyright
 */
package com.alepo.se.notification.portlet;

import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.notification.processors.impl.NotificationMain;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;


// TODO: Auto-generated Javadoc
/**
 * The class ConsumerInitializeAction extends a generic action class to initialize the consumer and process the action request.
 */
@SuppressWarnings("serial")
public class ConsumerInitializeAction extends GenericPortlet
{

    /*
     * Processes the specific action request.
     * 
     * @see com.alepo.action.GenericAction#processSpecific(javax.portlet.ActionRequest,
     * javax.portlet.PortletURL, java.lang.Class)
     */
    public ActionResponseClass processSpecific(ActionRequest actionRequest, PortletURL url, Class<?> entity) throws Exception
    {
        String cmd = GetterUtil.getString(actionRequest.getParameter("CMD"));
        if ("initializeConsumer".equals(cmd))
        {
            String consumerId = ParamUtil.getString(actionRequest, "queueId", StringPool.BLANK);
            if (!StringPool.BLANK.equals(consumerId))
            {
                int reInitializeConsumer = NotificationMain.getInstance().reinitializeConsumer(consumerId);
                if (reInitializeConsumer == 1)
                {
                    return new ActionResponseClass(99999, "Initialization disabled by configuration");
                }
                else if (reInitializeConsumer == 2)
                {
                    return new ActionResponseClass(99999, "Failed to reinitialize");
                }
                else if (reInitializeConsumer == 4)
                {
                    return new ActionResponseClass(99999, "Not connected with ActiveMQ, Please try to re-initialize all queues");
                }
                else
                {
                    return new ActionResponseClass(0, "Request has been processed successfully.");
                }
            }
        }
        else if ("reinitializeAll".equals(cmd))
        {
            int reinitializeAllConsumers = NotificationMain.getInstance().reinitializeAllConsumers();
            if (reinitializeAllConsumers == 0)
            {
                return new ActionResponseClass(0, "Request has been processed successfully.");
            }
            else
            {
                return new ActionResponseClass(99999, "Failed to reinitialize");
            }
        }
        return new ActionResponseClass(0, "Request has been processed successfully.");
    }
}