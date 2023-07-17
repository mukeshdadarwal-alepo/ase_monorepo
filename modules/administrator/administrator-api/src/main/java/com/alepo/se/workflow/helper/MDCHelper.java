package com.alepo.se.workflow.helper;

import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Map;
import java.util.UUID;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.MDC;


public class MDCHelper
{

    public static String SUBSCRIBER_INDEX = "subscriberIndex";
    public static String SUBSCRIBER_ID = "subscriberId";
    public static String REQUEST_ID = "RequestId";
    //
    private static String USER_INDEX = "userIndex";
    private static String USER_ID = "userId";
    private static String TRANSACTION_ID = "transactionId";


    public static void putMDCValuesInContext(Map<String, Object> context)
    {
        String subscriberIndex = GetterUtil.getString(context.get(SUBSCRIBER_INDEX), GetterUtil.getString(context.get(USER_INDEX), StringPool.BLANK));
        String subscriberId = GetterUtil.get(context.get(SUBSCRIBER_ID), GetterUtil.getString(context.get(USER_ID), StringPool.BLANK));
        MDC.put(SUBSCRIBER_INDEX, subscriberIndex);
        MDC.put(SUBSCRIBER_ID, subscriberId);
        MDC.put(REQUEST_ID, getRequestId(context));
    }


    public static String getRequestId(Map<String, Object> context)
    {
        String transactionId = GetterUtil.get(MDC.get(REQUEST_ID), GetterUtil.getString(context.get(TRANSACTION_ID), UUID.randomUUID().toString()));
        return StringUtils.isNotEmpty(transactionId) ? transactionId : UUID.randomUUID().toString();
    }


    public static String getRequestId(DelegateContext context)
    {
        String transactionId = GetterUtil.get(MDC.get(REQUEST_ID),
                GetterUtil.getString(context.getValue(TRANSACTION_ID), UUID.randomUUID().toString()));
        return StringUtils.isNotEmpty(transactionId) ? transactionId : UUID.randomUUID().toString();
    }


    public static void removeMDCValuesFromContext()
    {
        MDC.remove(SUBSCRIBER_INDEX);
        MDC.remove(SUBSCRIBER_ID);
        MDC.remove(REQUEST_ID);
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