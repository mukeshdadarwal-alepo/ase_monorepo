package com.alepo.se.notification.messagebus.util;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.messaging.Message;
import com.liferay.portal.kernel.util.GetterUtil;

import javax.jms.JMSException;
import javax.jms.ObjectMessage;

import org.apache.log4j.MDC;


public class NotificationMDCHelper
{

    public static void fromMDCContextToMessageBusObject(Message message)
    {
        message.put("subscriberIndex", GetterUtil.get(MDC.get("subscriberIndex"), ""));
        message.put("subscriberId", GetterUtil.get(MDC.get("subscriberId"), ""));
        message.put("RequestId", GetterUtil.get(MDC.get("RequestId"), ""));
    }


    public static void toMDCContextFromMessageBusObject(Message message)
    {
        String subscriberIndex = GetterUtil.getString(message.get("subscriberIndex"), StringPool.BLANK);
        String subscriberId = GetterUtil.get(message.get("subscriberId"), StringPool.BLANK);
        String RequestId = GetterUtil.get(message.get("RequestId"), StringPool.BLANK);
        MDC.put("subscriberIndex", subscriberIndex);
        MDC.put("subscriberId", subscriberId);
        MDC.put("RequestId", RequestId);
    }


    public static void fromMDCContextToActiveMQObject(ObjectMessage message) throws JMSException
    {
        message.setStringProperty("subscriberIndex", GetterUtil.get(MDC.get("subscriberIndex"), ""));
        message.setStringProperty("subscriberId", GetterUtil.get(MDC.get("subscriberId"), ""));
        message.setStringProperty("RequestId", GetterUtil.get(MDC.get("RequestId"), ""));
    }


    public static void toMDCContextFromActiveMQObject(ObjectMessage message) throws JMSException
    {
        String subscriberIndex = GetterUtil.getString(message.getStringProperty("subscriberIndex"), StringPool.BLANK);
        String subscriberId = GetterUtil.get(message.getStringProperty("subscriberId"), StringPool.BLANK);
        String RequestId = GetterUtil.get(message.getStringProperty("RequestId"), StringPool.BLANK);
        MDC.put("subscriberIndex", subscriberIndex);
        MDC.put("subscriberId", subscriberId);
        MDC.put("RequestId", RequestId);
    }
}
