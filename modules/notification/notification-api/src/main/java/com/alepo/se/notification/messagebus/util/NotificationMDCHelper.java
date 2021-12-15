package com.alepo.se.notification.messagebus.util;

import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.messaging.Message;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.log4j.MDC;


public class NotificationMDCHelper
{

    public static void extractAndSetValuesInNotificationrequest(Message message)
    {
        message.put("subscriberIndex", GetterUtil.get(MDC.get("subscriberIndex"), ""));
        message.put("subscriberId", GetterUtil.get(MDC.get("subscriberId"), ""));
        message.put("RequestId", GetterUtil.get(MDC.get("RequestId"), ""));
    }


    public static void putMDCValuesInContext(Message message)
    {
        String subscriberIndex = GetterUtil.getString(message.get("subscriberIndex"), StringPool.BLANK);
        String subscriberId = GetterUtil.get(message.get("subscriberId"), StringPool.BLANK);
        String RequestId = GetterUtil.get(message.get("RequestId"), StringPool.BLANK);
        MDC.put("subscriberIndex", subscriberIndex);
        MDC.put("subscriberId", subscriberId);
        MDC.put("RequestId", RequestId);
    }
}
