package com.alepo.se.crm.pg.util;

import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.pg.model.WebPaymentRequestParams;
import com.alepo.se.crm.pg.model.WebPaymentResponseParams;
import com.alepo.se.crm.pg.service.WebPaymentRequestParamsLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentResponseParamsLocalServiceUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;

/**
 * Utility methods for persisting wallet payment request/response diagnostic data.
 */
public final class WalletPaymentPersistenceUtil
{

    private static final Log _log = LogFactoryUtil.getLog(WalletPaymentPersistenceUtil.class);

    private WalletPaymentPersistenceUtil()
    {
    }


    public static void saveRequestDetails(WebPaymentLogs paymentLog, JSONObject requestBody, String url, Map<String, String> headers)
    {
        saveRequestParam(paymentLog, "request_url", url);
        saveRequestParam(paymentLog, "request_method", "POST");

        Iterator<String> keys = requestBody.keys();
        while (keys.hasNext())
        {
            String key = keys.next();
            Object value = requestBody.get(key);
            String valueStr;
            if (value instanceof JSONObject || value instanceof JSONArray)
            {
                valueStr = value.toString();
            }
            else
            {
                valueStr = String.valueOf(value);
            }
            saveRequestParam(paymentLog, key, valueStr);
        }

        for (Map.Entry<String, String> header : headers.entrySet())
        {
            if (!"x-access-tokens".equalsIgnoreCase(header.getKey()))
            {
                saveRequestParam(paymentLog, "header_" + header.getKey(), header.getValue());
            }
        }

        String fullRequestBody = requestBody.toString();
        if (fullRequestBody.length() > 4000)
        {
            fullRequestBody = fullRequestBody.substring(0, 3997) + "...";
        }
        saveRequestParam(paymentLog, "request_body_json", fullRequestBody);
    }


    public static void saveResponseDetails(WebPaymentLogs paymentLog, JSONObject paymentResponse)
    {
        int httpCode = paymentResponse.getInt("httpResponseCode");
        saveResponseParam(paymentLog, "http_response_code", String.valueOf(httpCode));

        String responseBody = paymentResponse.getString("responseBody");
        if (StringUtils.isNotEmpty(responseBody))
        {
            if (responseBody.length() > 4000)
            {
                responseBody = responseBody.substring(0, 3997) + "...";
            }
            saveResponseParam(paymentLog, "response_body", responseBody);

            try
            {
                JSONObject jsonResponse = JSONFactoryUtil.createJSONObject(responseBody);
                Iterator<String> keys = jsonResponse.keys();
                while (keys.hasNext())
                {
                    String key = keys.next();
                    Object value = jsonResponse.get(key);
                    if (value instanceof String && ((String) value).length() <= 255)
                    {
                        saveResponseParam(paymentLog, key, (String) value);
                    }
                }
            }
            catch (Exception e)
            {
                // ignore non JSON responses
            }
        }
    }


    public static Map<String, String> loadRequestParameters(long paymentLogIndex)
    {
        Map<String, String> requestMap = new HashMap<>();
        List<WebPaymentRequestParams> requestParams = WebPaymentRequestParamsLocalServiceUtil.findByPaymentLogIndex(paymentLogIndex);
        for (WebPaymentRequestParams param : requestParams)
        {
            requestMap.put(param.getParameterName(), param.getParameterValue());
        }
        return requestMap;
    }


    public static void saveRequestParam(WebPaymentLogs paymentLog, String name, String value)
    {
        if (StringUtils.isEmpty(value))
        {
            return;
        }
        try
        {
            long paramIndex = CounterLocalServiceUtil.increment(WebPaymentRequestParams.class.getName());
            WebPaymentRequestParams param = WebPaymentRequestParamsLocalServiceUtil.createWebPaymentRequestParams(paramIndex);
            param.setCompanyId(paymentLog.getCompanyId());
            param.setPaymentLogIndex(paymentLog.getPaymentLogIndex());
            param.setParameterName(name);
            param.setParameterValue(value);
            WebPaymentRequestParamsLocalServiceUtil.updateWebPaymentRequestParams(param);
        }
        catch (Exception e)
        {
            _log.error("Error saving request param: " + name, e);
        }
    }


    public static void saveResponseParam(WebPaymentLogs paymentLog, String name, String value)
    {
        if (StringUtils.isEmpty(value))
        {
            return;
        }
        try
        {
            long paramIndex = CounterLocalServiceUtil.increment(WebPaymentResponseParams.class.getName());
            WebPaymentResponseParams param = WebPaymentResponseParamsLocalServiceUtil.createWebPaymentResponseParams(paramIndex);
            param.setCompanyId(paymentLog.getCompanyId());
            param.setPaymentLogIndex(paymentLog.getPaymentLogIndex());
            param.setParameterName(name);
            param.setParameterValue(value);
            WebPaymentResponseParamsLocalServiceUtil.updateWebPaymentResponseParams(param);
        }
        catch (Exception e)
        {
            _log.error("Error saving response param: " + name, e);
        }
    }
}


