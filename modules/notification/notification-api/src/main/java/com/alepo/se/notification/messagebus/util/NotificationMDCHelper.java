package com.alepo.se.notification.messagebus.util;

import com.alepo.se.workflow.helper.MDCHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.messaging.Message;
import com.liferay.portal.kernel.util.GetterUtil;

import javax.jms.JMSException;
import javax.jms.ObjectMessage;


public class NotificationMDCHelper
{

    public static void fromMDCContextToMessageBusObject(Message message)
    {
        message.put("subscriberIndex", MDCHelper.get("subscriberIndex"));
        message.put("subscriberId", MDCHelper.get("subscriberId"));
        message.put("RequestId", MDCHelper.get("RequestId"));
    }


    public static void toMDCContextFromMessageBusObject(Message message)
    {
        String subscriberIndex = GetterUtil.getString(message.get("subscriberIndex"), StringPool.BLANK);
        String subscriberId = GetterUtil.get(message.get("subscriberId"), StringPool.BLANK);
        String RequestId = GetterUtil.get(message.get("RequestId"), StringPool.BLANK);
        MDCHelper.put("subscriberIndex", subscriberIndex);
        MDCHelper.put("subscriberId", subscriberId);
        MDCHelper.put("RequestId", RequestId);
    }


    public static void fromMDCContextToActiveMQObject(ObjectMessage message) throws JMSException
    {
        message.setStringProperty("subscriberIndex", MDCHelper.get("subscriberIndex"));
        message.setStringProperty("subscriberId", MDCHelper.get("subscriberId"));
        message.setStringProperty("RequestId", MDCHelper.get("RequestId"));
    }


    public static void toMDCContextFromActiveMQObject(ObjectMessage message) throws JMSException
    {
        String subscriberIndex = GetterUtil.getString(message.getStringProperty("subscriberIndex"), StringPool.BLANK);
        String subscriberId = GetterUtil.get(message.getStringProperty("subscriberId"), StringPool.BLANK);
        String RequestId = GetterUtil.get(message.getStringProperty("RequestId"), StringPool.BLANK);
        MDCHelper.put("subscriberIndex", subscriberIndex);
        MDCHelper.put("subscriberId", subscriberId);
        MDCHelper.put("RequestId", RequestId);
    }
}
