/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pg.util;

import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.pg.model.PaymentGatewayParameters;
import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;


public class GatewayParameterParser
{

    private PaymentGatewayConfig gatewayConfig;
    private Map<String, String> requestParameters;
    private Subscriber userObj;
    private SubscriberDetail SubscriberDetailObj;
    private WebPaymentLogs paymentLog;
    private static Log logger_ = LogFactoryUtil.getLog(GatewayParameterParser.class);
    private Map<String, String> responseParameters;


    public GatewayParameterParser(PaymentGatewayConfig gatewayConfig, Map<String, String> requestParameters, Subscriber userObj,
            SubscriberDetail SubscriberDetailObj, WebPaymentLogs paymentLog)
    {
        this.gatewayConfig = gatewayConfig;
        this.requestParameters = requestParameters;
        this.userObj = userObj;
        this.SubscriberDetailObj = SubscriberDetailObj;
        this.paymentLog = paymentLog;
    }


    public GatewayParameterParser(PaymentGatewayConfig gatewayConfig, Map<String, String> requestParameters, Subscriber userObj,
            SubscriberDetail SubscriberDetailObj, WebPaymentLogs paymentLog, Map<String, String> responseParameters)
    {
        this(gatewayConfig, requestParameters, userObj, SubscriberDetailObj, paymentLog);
        this.responseParameters = responseParameters;
    }


    public GatewayParameterParser(PaymentGatewayConfig gatewayConfig, Map<String, String> responseParams, WebPaymentLogs paymentLog,
            Map<String, String> requestMap)
    {
        this.gatewayConfig = gatewayConfig;
        this.responseParameters = responseParams;
        this.paymentLog = paymentLog;
        this.requestParameters = requestMap;
    }


    public String parseParameterValue(String parameterValueRef)
    {
        String parameterValue = parameterValueRef;
        try
        {
            List<String> varList = extractVariables(parameterValue);
            for (String var : varList)
            {
                if (requestParameters.containsKey(var))
                {
                    String replaceValue = requestParameters.get(var);
                    parameterValue = java.util.regex.Matcher.quoteReplacement(parameterValue).replaceAll(
                            (new StringBuilder()).append("\\[").append(var).append("\\]").toString(),
                            java.util.regex.Matcher.quoteReplacement(replaceValue));
                }
                else if (var.toUpperCase().startsWith("RESPONSE."))
                {
                    if (responseParameters != null)
                    {
                        String replaceValue = responseParameters.get(var.toUpperCase().replace("RESPONSE.", ""));
                        parameterValue = java.util.regex.Matcher.quoteReplacement(parameterValue).replaceAll(
                                (new StringBuilder()).append("\\[").append(var).append("\\]").toString(),
                                java.util.regex.Matcher.quoteReplacement(replaceValue));
                    }
                }
                else if (var.toUpperCase().startsWith("SUBSCRIBER."))
                {
                    String temp[] = var.split("\\.");
                    if (temp.length > 1)
                    {
                        String value = UIHelper.invokeMethod(userObj, temp[1]);
                        if (value != null)
                        {
                            parameterValue = java.util.regex.Matcher.quoteReplacement(parameterValue).replaceAll(
                                    (new StringBuilder()).append("\\[").append(var).append("\\]").toString(),
                                    java.util.regex.Matcher.quoteReplacement(value));
                        }
                    }
                }
                else if (var.toUpperCase().startsWith("SUBSCRIBERDETAIL."))
                {
                    String temp[] = var.split("\\.");
                    if (temp.length > 1)
                    {
                        String value = UIHelper.invokeMethod(SubscriberDetailObj, temp[1]);
                        if (value != null)
                        {
                            parameterValue = java.util.regex.Matcher.quoteReplacement(parameterValue).replaceAll(
                                    (new StringBuilder()).append("\\[").append(var).append("\\]").toString(),
                                    java.util.regex.Matcher.quoteReplacement(value));
                        }
                    }
                }
                else if (var.toUpperCase().startsWith("PAYMENTLOG."))
                {
                    String temp[] = var.split("\\.");
                    if (temp.length > 1)
                    {
                        String value = UIHelper.invokeMethod(paymentLog, temp[1]);
                        if (value != null)
                        {
                            parameterValue = java.util.regex.Matcher.quoteReplacement(parameterValue).replaceAll(
                                    (new StringBuilder()).append("\\[").append(var).append("\\]").toString(),
                                    java.util.regex.Matcher.quoteReplacement(value));
                        }
                    }
                }
                else if (var.toUpperCase().startsWith("GATEWAYCONFIG."))
                {
                    logger_.info("Para config : GATEWAYCONFIG. " + var);
                    String temp[] = var.split("\\.");
                    if (temp.length > 1)
                    {
                        String value = UIHelper.invokeMethod(gatewayConfig, temp[1]);
                        logger_.info(temp[1] + " GATEWAYCONFIG. vall" + value);
                        if (value != null)
                        {
                            parameterValue = java.util.regex.Matcher.quoteReplacement(parameterValue).replaceAll(
                                    (new StringBuilder()).append("\\[").append(var).append("\\]").toString(),
                                    java.util.regex.Matcher.quoteReplacement(value));
                            logger_.info(temp[1] + " GATEWAYCONFIG. value " + value);
                        }
                    }
                }
            }
            return parameterValue;
        }
        catch (Exception ex)
        {
            logger_.error(ex);
        }
        logger_.debug("parameterValue : " + parameterValue);
        return parameterValue;
    }


    public List<String> extractVariables(String contents)
    {
        List<String> variables = new ArrayList<String>();
        Pattern p = Pattern.compile("\\[(.*?)\\]");
        for (Matcher m = p.matcher(contents); m.find(); variables.add(m.group(1)));
        return variables;
    }


    public Map<String, GatewayParameterVO> processParameters(List<PaymentGatewayParameters> parameters)
    {
        Map<String, String> processedMap = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
        Map<String, GatewayParameterVO> processedReturn = new TreeMap<String, GatewayParameterVO>(String.CASE_INSENSITIVE_ORDER);
        for (PaymentGatewayParameters parameter : parameters)
        {
            String value = parseParameterValue(parameter.getParameterValue());
            processedMap.put(parameter.getParameterName(), value);
            processedReturn.put(parameter.getParameterName(),
                    new GatewayParameterVO(parameter.getParameterName(), value, parameter.isRequestParam()));
        }
        // prosess with beenshell
        processedMap = PaymentGatewayUtil.getInstance().processPaymentParameters(paymentLog, gatewayConfig, processedMap, userObj,
                SubscriberDetailObj);
        if (gatewayConfig.isHashEnabled())
        {
            String hashKey = gatewayConfig.getHashRequestKey();
            String hashValue = null;
            // process hash parameter
            if (gatewayConfig.getHashCalculationType() == 1)
            {
                // process by parameters...
                hashValue = gatewayConfig.getHashParamData();
                List<String> hashParameters = extractVariables(hashValue);
                for (String var : hashParameters)
                {
                    if (processedMap.containsKey(var))
                    {
                        String replaceValue = processedMap.get(var);
                        hashValue = java.util.regex.Matcher.quoteReplacement(hashValue).replaceAll(
                                (new StringBuilder()).append("\\[").append(var).append("\\]").toString(),
                                java.util.regex.Matcher.quoteReplacement(replaceValue));
                    }
                }
                logger_.info("Hash value without encryption :" + hashValue);
            }
            else if (gatewayConfig.getHashCalculationType() == 2)
            {
                // process by beanshell...
                Map<String, Object> processingData = new HashMap<String, Object>();
                processingData.put("User", userObj);
                processingData.put("logger_", logger_);
                processingData.put("SubscriberDetail", SubscriberDetailObj);
                processingData.put("Params", processedMap);
                processingData.put("PaymentLog", paymentLog);
                processingData.put("GatewayConfig", gatewayConfig);
                processingData.put("hashValue", "");
                hashValue = (String) PaymentGatewayUtil.getInstance().processBeanshell(gatewayConfig.getHashBeanShell(), "hashValue", processingData);
            }
            // encrypt by type....
            if (!StringUtils.isEmpty(gatewayConfig.getHashMethod()))
            {
                hashValue = EncryptUtil.encryptValue(gatewayConfig.getHashMethod(), hashValue);
            }
            processedMap.put(hashKey, hashValue);
        }
        for (Entry<String, String> entry : processedMap.entrySet())
        {
            if (processedReturn.containsKey(entry.getKey()))
            {
                processedReturn.get(entry.getKey()).setParameterValue(processedMap.get(entry.getKey()));
            }
            else
            {
                processedReturn.put(entry.getKey(), new GatewayParameterVO(entry.getKey(), processedMap.get(entry.getKey()), true));
            }
        }
        return processedReturn;
    }
}