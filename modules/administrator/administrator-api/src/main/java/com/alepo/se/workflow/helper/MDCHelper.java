package com.alepo.se.workflow.helper;

import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.UUID;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.MDC;


public class MDCHelper
{

    public static void putMDCValuesInContext(DelegateContext context)
    {
        String subscriberIndex = GetterUtil.getString(context.getValue("subscriberIndex"), StringPool.BLANK);
        String subscriberId = GetterUtil.get(context.getValue("subscriberId"), StringPool.BLANK);
        MDC.put("subscriberIndex", subscriberIndex);
        MDC.put("subscriberId", subscriberId);
        MDC.put("RequestId", getRequestId(context));
    }


    public static String getRequestId(DelegateContext context)
    {
        String transactionId = GetterUtil.get(MDC.get("RequestId"),
                GetterUtil.getString(context.getValue("transactionId"), UUID.randomUUID().toString()));
        return StringUtils.isNotEmpty(transactionId) ? transactionId : UUID.randomUUID().toString();
    }


    public static void removeMDCValuesFromContext()
    {
        MDC.remove("subscriberIndex");
        MDC.remove("subscriberId");
        MDC.remove("RequestId");
    }


    public static String get(String string)
    {
        return GetterUtil.get(MDC.get(string), StringPool.BLANK);
    }


    public static void put(String key, String value)
    {
        MDC.put(key, value);
    }


    public static String getInstanceId()
    {
        return GetterUtil.getString(System.getenv("INSTANCE_ID"), StringPool.BLANK);
    }
}