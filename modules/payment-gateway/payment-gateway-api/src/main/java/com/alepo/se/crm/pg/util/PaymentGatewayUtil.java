/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pg.util;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.utils.StatusCodeUtil;
import com.alepo.se.crm.pg.errorcodes.PaymentGatewayCodes;
import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.pg.model.WebPaymentRetryResponse;
import com.alepo.se.crm.pg.response.S2STransactionResponse;
import com.alepo.se.crm.pg.service.WebPaymentLogsLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentRetryResponseLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.notification.service.NotificationServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.LocaleUtil;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.X509TrustManager;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpException;
import org.apache.commons.httpclient.HttpMethodBase;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.lang.StringUtils;

import bsh.Interpreter;


public class PaymentGatewayUtil
{

    private static final Log logger_ = LogFactoryUtil.getLog(PaymentGatewayUtil.class);


    private PaymentGatewayUtil()
    {
    }

    private static class PaymentGatewayUtilSingletonHelper
    {

        private static final PaymentGatewayUtil INSTANCE = new PaymentGatewayUtil();
    }


    public static PaymentGatewayUtil getInstance()
    {
        return PaymentGatewayUtilSingletonHelper.INSTANCE;
    }


    public Map<String, String> decryptMap(Map<String, Object> data)
    {
        Map<String, String> processedMap = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
        for (Map.Entry<String, Object> entry : data.entrySet())
        {
            if (entry.getValue() instanceof String)
            {
                processedMap.put(entry.getKey(), decryptValue((String) entry.getValue()));
            }
        }
        return processedMap;
    }


    public Map<String, String> fetchContextParams(Map<String, Object> data)
    {
        Map<String, String> processedMap = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
        for (Map.Entry<String, Object> entry : data.entrySet())
        {
            if (entry.getValue() instanceof String)
            {
                processedMap.put(entry.getKey(), ((String) entry.getValue()));
            }
        }
        return processedMap;
    }


    public static String getMessage(String key, Object... args)
    {
        try
        {
            if (args != null && args.length > 0)
            {
                return LanguageUtil.format(LocaleUtil.getDefault(), key, args, false);
            }
            return LanguageUtil.get(LocaleUtil.getDefault(), key);
        }
        catch (Exception e)
        {
            logger_.warn("Missing language key: " + key, e);
            return key;
        }
    }


    public String decryptValue(String value)
    {
        logger_.debug("Decrypting value ::" + value);
        String encryptionKey = ConfUtil.getInstance().getKeyValue("PaymentGatewayConfig", "RequestEncryptionKey", "");
        PaymentGatewayEncoder encoder = new PaymentGatewayDESDecrypter(encryptionKey);
        return encoder.decrypt(value);
    }


    public String encryptValue(String value)
    {
        logger_.debug("Encrypting value ::" + value);
        String encryptionKey = ConfUtil.getInstance().getKeyValue("PaymentGatewayConfig", "RequestEncryptionKey", "");
        PaymentGatewayEncoder encoder = new PaymentGatewayDESDecrypter(encryptionKey);
        return encoder.encrypt(value);
    }


    public WebPaymentLogs createPaymentLog(Map<String, String> _processedKeyParams) throws AlepoCustomException
    {
        // parse parameters...
        try
        {
            long paymentLogIndex = CounterLocalServiceUtil.increment(WebPaymentLogs.class.getName());
            WebPaymentLogs paymentLog = WebPaymentLogsLocalServiceUtil.createWebPaymentLogs(paymentLogIndex);
            String parametersRequired[] = {"paymentAmount", "ipAddress", "subscriberIndex", "subscriberId", "gatewayIndex"};
            Map<String, String> processedKeyParams = setSubscriberParameters(_processedKeyParams);
            checkParametersPresentInContext(parametersRequired, processedKeyParams);
            double amount = GetterUtil.getDouble(processedKeyParams.get("paymentAmount"));
            if (amount < 0)
            {
                throw new AlepoCustomException("", BasicErrorCodes.KEY_INVALID_PARAMETER_VALUE, amount + "," + "Amount");
            }
            float trasactionFee = 0;
            if (processedKeyParams.get("transactionFee") != null)
            {
                trasactionFee = GetterUtil.getFloat(processedKeyParams.get("transactionFee"));
            }
            long currentLongTime = new Date().getTime();
            String uniqueId = currentLongTime + "" + processedKeyParams.get("subscriberIndex");
            StringBuilder expressPaymentComments = new StringBuilder();
            try
            {
                if (!StringUtils.isEmpty(processedKeyParams.get("loggedInUser")))
                {
                    String loggedinUser = processedKeyParams.get("loggedInUser");
                    expressPaymentComments.append("[Payment By--" + loggedinUser + "]");
                }
                if (!StringUtils.isEmpty(processedKeyParams.get("email")))
                {
                    String loggedInEmailId = processedKeyParams.get("email");
                    expressPaymentComments.append("[Payment By EmailID--" + loggedInEmailId + "]");
                }
                if (!StringUtils.isEmpty(processedKeyParams.get("transactionFee")))
                {
                    String transactionFeeComm = processedKeyParams.get("transactionFee");
                    expressPaymentComments.append("[Transaction Fee = " + transactionFeeComm + "]");
                }
                if (!StringUtils.isEmpty(processedKeyParams.get("expressComments")))
                {
                    String comments = processedKeyParams.get("expressComments");
                    expressPaymentComments.append("[comments--" + comments + "]");
                }
            }
            catch (Exception e)
            {
                logger_.info("Error while setting postPayment comments");
                expressPaymentComments.append("External");
            }
            Date createDate = new Date();
            paymentLog.setPostAmountMessage(expressPaymentComments.toString());
            paymentLog.setGatewayIndex(GetterUtil.getLong(processedKeyParams.get("gatewayIndex")));
            paymentLog.setAmount(amount);
            paymentLog.setUserIndex(GetterUtil.getLong(processedKeyParams.get("subscriberIndex")));
            paymentLog.setPaymentDate(createDate);
            paymentLog.setLastProcessingDate(createDate);
            paymentLog.setRetryCount(0);
            paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.NOTPROCESSED.getValue());
            paymentLog.setUserIpAddress(processedKeyParams.get("ipAddress"));
            paymentLog.setTxn_ref(uniqueId);
            paymentLog.setTransactionFee(trasactionFee);
            paymentLog.setInvoiceNumber(GetterUtil.getString(processedKeyParams.get("invoiceNumber"), null));
            return WebPaymentLogsLocalServiceUtil.addWebPaymentLogs(paymentLog);
        }
        catch (AlepoCustomException ex)
        {
            throw ex;
        }
        catch (Exception ex)
        {
            throw new AlepoCustomException("", BasicErrorCodes.KEY_UNKNOWN_ERROR, ex, ex.getMessage());
        }
    }


    public Map<String, String> setSubscriberParameters(Map<String, String> processedKeyParams)
            throws NoSuchSubscriberException, SystemException, PortalException
    {
        if (StringUtils.isEmpty(processedKeyParams.get("subscriberIndex")))
        {
            if (!StringUtils.isEmpty(processedKeyParams.get("subscriberId")))
            {
                String subscriberIndex = String
                        .valueOf(SubscriberLocalServiceUtil.getSubscriber(processedKeyParams.get("subscriberId")).getSubscriberIndex());
                processedKeyParams.put("subscriberIndex", subscriberIndex);
            }
            else
            {
                if (!StringUtils.isEmpty(processedKeyParams.get("msisdn")))
                {
                    SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                            .getSubscriptionIdentifierByIdentifierKeyAndValue("msisdn", (String) processedKeyParams.get("msisdn"));
                    if (subscriptionIdentifier != null)
                    {
                        processedKeyParams.put("subscriberIndex", subscriptionIdentifier.getSubscriberIndex() + "");
                        processedKeyParams.put("subscriberId",
                                SubscriberLocalServiceUtil.getSubscriber(subscriptionIdentifier.getSubscriberIndex()).getSubscriberId());
                    }
                }
            }
        }
        return processedKeyParams;
    }


    public void checkParametersPresentInContext(String[] parameters, Map processedKeyParams) throws AlepoCustomException
    {
        for (String parameterName : parameters)
        {
            if (StringUtils.isEmpty((String) processedKeyParams.get(parameterName)))
            {
                throw new AlepoCustomException("", BasicErrorCodes.KEY_MANDATORY_PARAMETER_MISSING, parameterName);
            }
        }
    }


    public S2STransactionResponse processS2SPayment(WebPaymentLogs paymentLog, PaymentGatewayConfig gatewayConfig, Map<String, String> parameterMap,
            Subscriber userObj, SubscriberDetail SubscriberDetailObj)
    {
        S2STransactionResponse response = new S2STransactionResponse(S2STransactionResponse.PAYMENT_STATUS.FAILED, "-1", "Payment Failed");
        if (!StringUtils.isEmpty(gatewayConfig.getS2sBeanShell()))
        {
            logger_.trace("===================== Processing S2S beanshell ========================");
            logger_.trace(gatewayConfig.getS2sBeanShell());
            logger_.trace("=======================================================================");
            try
            {
                Interpreter interpreter = new Interpreter();
                interpreter.set("User", userObj);
                interpreter.set("logger_", logger_);
                interpreter.set("SubscriberDetail", SubscriberDetailObj);
                interpreter.set("response", response);
                interpreter.set("paymentLog", paymentLog);
                interpreter.set("FAILED", S2STransactionResponse.PAYMENT_STATUS.FAILED);
                interpreter.set("APPROVED", S2STransactionResponse.PAYMENT_STATUS.APPROVED);
                interpreter.set("DECLINED", S2STransactionResponse.PAYMENT_STATUS.DECLINED);
                interpreter.set("TXN_REF", paymentLog.getTxn_ref());
                interpreter.set("PAYMENTDATE", paymentLog.getPaymentDate());
                interpreter.set("GATEWAYURL", gatewayConfig.getGatewayURL());
                interpreter.set("PAYMENT_INDEX", paymentLog.getPaymentLogIndex());
                for (Map.Entry<String, String> entry : parameterMap.entrySet())
                {
                    interpreter.set(entry.getKey().toUpperCase(), entry.getValue());
                }
                interpreter.eval(gatewayConfig.getS2sBeanShell());
                response = (S2STransactionResponse) interpreter.get("response");
            }
            catch (Exception e)
            {
                logger_.error("Error executing beanshell", e);
                response.setGatewayStatusMessage(e.getMessage());
            }
        }
        return response;
    }


    public Map<String, String> processPaymentParameters(WebPaymentLogs paymentLog, PaymentGatewayConfig gatewayConfig,
            Map<String, String> parameterMap, Subscriber userObj, SubscriberDetail SubscriberDetailObj)
    {
        Map<String, Object> processingData = new HashMap<String, Object>();
        processingData.put("User", userObj);
        processingData.put("logger_", logger_);
        processingData.put("SubscriberDetail", SubscriberDetailObj);
        processingData.put("Params", parameterMap);
        processingData.put("PaymentLog", paymentLog);
        processingData.put("GatewayConfig", gatewayConfig);
        return (Map<String, String>) processBeanshell(gatewayConfig.getParametersBeanshell(), "Params", processingData);
    }


    public Object processBeanshell(String beanShell, String returnParameter, Map<String, Object> processingData)
    {
        if (!StringUtils.isEmpty(beanShell))
        {
            logger_.trace("===================== Processing beanshell ========================");
            logger_.trace(beanShell);
            logger_.trace("=======================================================================");
            try
            {
                Interpreter interpreter = new Interpreter();
                for (Entry<String, Object> entry : processingData.entrySet())
                {
                    interpreter.set(entry.getKey(), entry.getValue());
                }
                interpreter.eval(beanShell);
                return interpreter.get(returnParameter);
            }
            catch (Exception e)
            {
                logger_.error("Error executing beanshell", e);
            }
        }
        return processingData.get(returnParameter);
    }


    public void validateResponse(PaymentGatewayConfig gatewayConfig, Map<String, String> responseParams, Subscriber userObj,
            SubscriberDetail SubscriberDetailObj, WebPaymentLogs paymentLog, Map<String, String> requestMap) throws AlepoCustomException
    {
        if (gatewayConfig.getResponseValidationType() == 1)
        {
            String responseHashKey = gatewayConfig.getResponseHashKey();
            if (!responseParams.containsKey(responseHashKey))
            {
                throw new AlepoCustomException("", PaymentGatewayCodes.CODE_RESPONSE_VALIDATION_FAILED);
            }
            String responseHash = responseParams.get(responseHashKey);
            GatewayParameterParser parser = new GatewayParameterParser(gatewayConfig, requestMap, userObj, SubscriberDetailObj, paymentLog,
                    responseParams);
            String configHashValue = parser.parseParameterValue(gatewayConfig.getResponseHashParameters());
            if (!StringUtils.isEmpty(gatewayConfig.getResponseHashMethod()))
            {
                configHashValue = EncryptUtil.encryptValue(gatewayConfig.getResponseHashMethod(), configHashValue);
            }
            if (!GetterUtil.getString(responseHash).equalsIgnoreCase(configHashValue))
            {
                throw new AlepoCustomException("", PaymentGatewayCodes.CODE_RESPONSE_VALIDATION_FAILED, "Faild to validate response");
            }
        }
        if (gatewayConfig.getResponseValidationType() == 2)
        {
            Map<String, Object> processingData = new HashMap<String, Object>();
            processingData.put("User", userObj);
            processingData.put("logger_", logger_);
            processingData.put("SubscriberDetail", SubscriberDetailObj);
            processingData.put("ResponseParam", responseParams);
            processingData.put("RequestParams", requestMap);
            processingData.put("PaymentLog", paymentLog);
            processingData.put("GatewayConfig", gatewayConfig);
            processingData.put("isValidResponse", true);
            boolean isValidResponse = (Boolean) processBeanshell(gatewayConfig.getResponseBeanShell(), "isValidResponse", processingData);
            if (!isValidResponse)
            {
                throw new AlepoCustomException("", PaymentGatewayCodes.CODE_RESPONSE_VALIDATION_FAILED, "Faild to validate response");
            }
        }
    }


    public void processResponse(PaymentGatewayConfig gatewayConfig, Map<String, String> responseParams, Subscriber userObj,
            SubscriberDetail SubscriberDetailObj, WebPaymentLogs paymentLog, Map<String, String> requestMap) throws AlepoCustomException
    {
        if (StringUtils.isEmpty(gatewayConfig.getResponseStatusKey()))
        {
            logger_.info("WebpaymentLog ::" + paymentLog.getPaymentLogIndex() + ", No response key configured, payment considered for processing...");
            processPayment(gatewayConfig, responseParams, userObj, SubscriberDetailObj, paymentLog, requestMap);
            return;
        }
        if (!responseParams.containsKey(gatewayConfig.getResponseStatusKey()))
        {
            logger_.error("WebpaymentLog ::" + paymentLog.getPaymentLogIndex() + ", Status key " + gatewayConfig.getResponseStatusKey()
                    + "not received in payment response");
            throw new AlepoCustomException("", PaymentGatewayCodes.CODE_PAYMENT_FAILED, "Status key not received in payment response");
        }
        Set<String> successCodes = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
        Collections.addAll(successCodes, GetterUtil.getString(gatewayConfig.getResponseSuccessCodes()).split(","));
        Set<String> cancelCodes = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
        Collections.addAll(cancelCodes, GetterUtil.getString(gatewayConfig.getResponseCancelCodes()).split(","));
        Set<String> pendingCodes = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
        Collections.addAll(pendingCodes, GetterUtil.getString(gatewayConfig.getResponsePendingCodes()).split(","));
        String paymentResponseValue = responseParams.get(gatewayConfig.getResponseStatusKey());
        if (cancelCodes.contains(paymentResponseValue))
        {
            throw new AlepoCustomException("", PaymentGatewayCodes.CODE_PAYMENT_CANCELLED, "Payment cancelled by user");
        }
        if (successCodes.contains(paymentResponseValue))
        {
            processPayment(gatewayConfig, responseParams, userObj, SubscriberDetailObj, paymentLog, requestMap);
            return;
        }
        if (pendingCodes.contains(paymentResponseValue) && !gatewayConfig.getRetryProcessingEnabled())
        {
            throw new AlepoCustomException("", PaymentGatewayCodes.CODE_PAYMENT_FAILED, "Retry processing is not configured");
        }
        if ((StringUtils.isEmpty(paymentResponseValue) && gatewayConfig.getRetryProcessingEnabled()) || pendingCodes.contains(paymentResponseValue))
        {
            processRetryPayment(gatewayConfig, responseParams, userObj, SubscriberDetailObj, paymentLog, requestMap);
            return;
        }
        logger_.error("WebpaymentLog ::" + paymentLog.getPaymentLogIndex() + ", Status value parameter " + gatewayConfig.getResponseStatusKey()
                + " is empty.");
        throw new AlepoCustomException("", PaymentGatewayCodes.CODE_PAYMENT_FAILED, "Status key not received in payment response");
    }


    public String calculateRetryHash(PaymentGatewayConfig gatewayConfig, Map<String, String> responseParams, Subscriber userObj,
            SubscriberDetail SubscriberDetailObj, WebPaymentLogs paymentLog, Map<String, String> requestMap) throws AlepoCustomException
    {
        String hashValue = "";
        if (gatewayConfig.getQueryHashCalculationType() == 1)
        {
            GatewayParameterParser parser = new GatewayParameterParser(gatewayConfig, requestMap, userObj, SubscriberDetailObj, paymentLog,
                    responseParams);
            hashValue = parser.parseParameterValue(gatewayConfig.getQueryHashParamData());
        }
        else
        {
            Map<String, Object> processingData = new HashMap<String, Object>();
            processingData.put("User", userObj);
            processingData.put("logger_", logger_);
            processingData.put("SubscriberDetail", SubscriberDetailObj);
            processingData.put("ResponseParam", responseParams);
            processingData.put("RequestParams", requestMap);
            processingData.put("PaymentLog", paymentLog);
            processingData.put("GatewayConfig", gatewayConfig);
            processingData.put("hashValue ", hashValue);
            hashValue = (String) processBeanshell(gatewayConfig.getParametersBeanshell(), "hashValue", processingData);
        }
        if (!StringUtils.isEmpty(gatewayConfig.getQueryHashMethod()))
        {
            hashValue = EncryptUtil.encryptValue(gatewayConfig.getQueryHashMethod(), hashValue);
        }
        return hashValue;
    }


    public void processRetryPayment(PaymentGatewayConfig gatewayConfig, Map<String, String> responseParams, Subscriber userObj,
            SubscriberDetail SubscriberDetailObj, WebPaymentLogs paymentLog, Map<String, String> requestMap) throws AlepoCustomException
    {
        GatewayParameterParser parser = new GatewayParameterParser(gatewayConfig, requestMap, userObj, SubscriberDetailObj, paymentLog,
                responseParams);
        String retryQueryURL = parser.parseParameterValue(gatewayConfig.getRetryQueryURL());
        if (!StringUtils.isEmpty(retryQueryURL))
        {
            HttpMethodBase method = null;
            try
            {
                trustEveryone();
                HttpClient client = new HttpClient();
                URI uri = new URI(retryQueryURL);
                String queryHashRequestKey = null;
                String requestHashValue = null;
                if (gatewayConfig.getRetryRequestType().toUpperCase().equals("POST"))
                {
                    List<NameValuePair> parameters = URLEncodedUtils.parse(uri, "UTF-8");
                    UrlEncodedQueryString urlString = UrlEncodedQueryString.parse(uri);
                    String urlWithoutParams = (uri.toString().replace("?" + urlString.toString(), ""));
                    method = new PostMethod(urlWithoutParams);
                    if (gatewayConfig.isQueryHashEnabled())
                    {
                        queryHashRequestKey = gatewayConfig.getQueryHashRequestKey();
                        requestHashValue = calculateRetryHash(gatewayConfig, responseParams, userObj, SubscriberDetailObj, paymentLog, requestMap);
                        if (!gatewayConfig.isQueryHashInHeader())
                        {
                            parameters.add(new NameValuePair(queryHashRequestKey, requestHashValue));
                        }
                    }
                    ((PostMethod) method).setRequestBody(parameters.toArray(new NameValuePair[parameters.size()]));
                    if (gatewayConfig.isQueryHashEnabled())
                    {
                        if (gatewayConfig.isQueryHashInHeader())
                        {
                            method.addRequestHeader(queryHashRequestKey, requestHashValue);
                        }
                    }
                }
                else
                {
                    UrlEncodedQueryString urlString = UrlEncodedQueryString.parse(uri);
                    String urlWithoutParams = (uri.toString().replace("?" + urlString.toString(), ""));
                    if (gatewayConfig.isQueryHashEnabled())
                    {
                        queryHashRequestKey = gatewayConfig.getQueryHashRequestKey();
                        requestHashValue = calculateRetryHash(gatewayConfig, responseParams, userObj, SubscriberDetailObj, paymentLog, requestMap);
                        if (!gatewayConfig.isQueryHashInHeader())
                        {
                            urlString.append(queryHashRequestKey, requestHashValue);
                        }
                    }
                    method = new GetMethod(urlWithoutParams + "?" + urlString.toString());
                    if (gatewayConfig.isQueryHashEnabled())
                    {
                        if (gatewayConfig.isQueryHashInHeader())
                        {
                            method.addRequestHeader(queryHashRequestKey, requestHashValue);
                        }
                    }
                }
                String requestTimeout = ConfUtil.getInstance().getKeyValue("PaymentGatewayConfig", "RequestTimeout", "");
                client.getParams().setParameter("http.socket.timeout", GetterUtil.getInteger(requestTimeout, 5000));
                client.getParams().setParameter("http.useragent", "Mozilla/5.0");
                int statusCode = client.executeMethod(method);
                if (statusCode != HttpStatus.SC_OK)
                {
                    logger_.error("Method failed: " + method.getStatusLine());
                    throw new AlepoCustomException(StringPoolExt.BLANK, PaymentGatewayCodes.CODE_PAYMENT_FAILED, method.getStatusLine().toString());
                }
                String response = new String(method.getResponseBody(), Charset.defaultCharset());
                logger_.debug("Payment Retry Response " + response);
                try
                {
                    WebPaymentRetryResponse retryResponse = WebPaymentRetryResponseLocalServiceUtil
                            .createWebPaymentRetryResponse(CounterLocalServiceUtil.increment(WebPaymentRetryResponse.class.getName()));
                    retryResponse.setPaymentLogIndex(paymentLog.getPaymentLogIndex());
                    retryResponse.setProcessingDate(new Date());
                    retryResponse.setResponseString(response);
                    WebPaymentRetryResponseLocalServiceUtil.addWebPaymentRetryResponse(retryResponse);
                }
                catch (Exception ex)
                {
                    logger_.error("WebpaymentLog ::" + paymentLog.getPaymentLogIndex() + ", " + ex.getMessage(), ex);
                    throw new AlepoCustomException(PaymentGatewayCodes.CODE_PAYMENT_FAILED, ex.getMessage(), ex);
                }
                Map<String, String> queryResponseMap = ResponseParserUtil.getInstance().parseResponse(gatewayConfig.getRetryResponseType(), response);
                logger_.debug("Payment Retry Response Map" + queryResponseMap);
                if (!queryResponseMap.isEmpty())
                {
                    String responseCodeStructure = gatewayConfig.getResponseCodeStructure();
                    if (queryResponseMap.containsKey(responseCodeStructure))
                    {
                        String paymentResponseValue = queryResponseMap.get(responseCodeStructure);
                        String paymentResponseMessage = queryResponseMap.get(gatewayConfig.getResponseMessageStructure());
                        Set<String> successCodes = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
                        Collections.addAll(successCodes, GetterUtil.getString(gatewayConfig.getResponseSuccessCodes()).split(","));
                        Set<String> cancelCodes = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
                        Collections.addAll(cancelCodes, GetterUtil.getString(gatewayConfig.getResponseCancelCodes()).split(","));
                        Set<String> pendingCodes = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
                        Collections.addAll(pendingCodes, GetterUtil.getString(gatewayConfig.getResponsePendingCodes()).split(","));
                        if (cancelCodes.contains(paymentResponseValue))
                        {
                            throw new AlepoCustomException(StringPoolExt.BLANK, PaymentGatewayCodes.CODE_PAYMENT_CANCELLED, "Payment cancelled by user");
                        }
                        paymentLog.setPaymentGatewayCode(paymentResponseValue);
                        paymentLog.setPaymentGatewayMessage(paymentResponseMessage);
                        if (successCodes.contains(paymentResponseValue))
                        {
                            processPayment(gatewayConfig, responseParams, userObj, SubscriberDetailObj, paymentLog, requestMap);
                            return;
                        }
                        else if (pendingCodes.contains(paymentResponseValue))
                        {
                            // update pending in log...
                            paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.PENDING.getValue());
                            paymentLog.setLastProcessingDate(new Date());
                            savePaymentLog(paymentLog);
                            return;
                        }
                        else
                        {
                            throw new AlepoCustomException(StringPoolExt.BLANK, PaymentGatewayCodes.CODE_PAYMENT_FAILED,
                                    paymentResponseValue + " :: failed to process payment, please try again.");
                        }
                    }
                    else
                    {
                        throw new AlepoCustomException(StringPoolExt.BLANK, PaymentGatewayCodes.CODE_PAYMENT_FAILED,
                                responseCodeStructure + " not present in response");
                    }
                }
                else
                {
                    throw new AlepoCustomException(StringPoolExt.BLANK, PaymentGatewayCodes.CODE_PAYMENT_FAILED, "Response Map is empty.");
                }
            }
            catch (URISyntaxException ex)
            {
                logger_.error("WebpaymentLog ::" + paymentLog.getPaymentLogIndex() + ", Failed to parse retry uri.");
                throw new AlepoCustomException(PaymentGatewayCodes.CODE_PAYMENT_FAILED, "Failed to parse retry uri.", ex);
            }
            catch (IOException ex)
            {
                logger_.error("WebpaymentLog ::" + paymentLog.getPaymentLogIndex() + ", Connection exception", ex);
                throw new AlepoCustomException(PaymentGatewayCodes.CODE_PAYMENT_FAILED, ex.getMessage(), ex);
            }
            catch (IllegalArgumentException ex)
            {
                logger_.error("WebpaymentLog ::" + paymentLog.getPaymentLogIndex() + ", " + ex.getMessage(), ex);
                throw new AlepoCustomException(PaymentGatewayCodes.CODE_PAYMENT_FAILED, ex.getMessage(), ex);
            }
            finally
            {
                if (method != null)
                {
                    method.releaseConnection();
                }
            }
        }
        else
        {
            logger_.error("WebpaymentLog ::" + paymentLog.getPaymentLogIndex() + ", Retry URL is empty.");
            throw new AlepoCustomException(PaymentGatewayCodes.CODE_PAYMENT_FAILED, "Retry URL is empty.");
        }
    }


    public void savePaymentLog(WebPaymentLogs paymentLog) throws AlepoCustomException
    {
        try
        {
            WebPaymentLogsLocalServiceUtil.updateWebPaymentLogs(paymentLog);
        }
        catch (Exception ex)
        {
            throw new AlepoCustomException(PaymentGatewayCodes.CODE_RESPONSE_PROCESSING, ex.getMessage(), ex);
        }
    }


    private void processPayment(PaymentGatewayConfig gatewayConfig, Map<String, String> responseParams, Subscriber userObj,
            SubscriberDetail subscriberDetailObj, WebPaymentLogs paymentLog, Map<String, String> requestMap) throws AlepoCustomException
    {
        // initiate post payment here...
        DelegateContext context = getContext(paymentLog, gatewayConfig, userObj, subscriberDetailObj);
        context.setValue("operationComment", paymentLog.getPostAmountMessage());
        DelegateResponse delegateResponse = DelegateHandler.getInstance().process(context, gatewayConfig.getHostedPostPaymentOperation());
        paymentLog.setPostAmountStatusCode(delegateResponse.getStatusCode() + "");
        paymentLog.setPostAmountMessage(delegateResponse.getStatusMessage());
        // saving webpayment log
        paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.APPROVED.getValue());
        paymentLog.setLastProcessingDate(new Date());
        paymentLog.setRetryCount(paymentLog.getRetryCount() + 1);
        savePaymentLog(paymentLog);
        if (delegateResponse.getStatusCode().intValue() == StatusCodeUtil.getInstance().getStatusCode("", BasicErrorCodes.KEY_SUCCESS).intValue())
        {
            Map<String, Object> keyparamMap = delegateResponse.getKeyparamMap();
            for (Map.Entry<String, Object> entry : keyparamMap.entrySet())
            {
                responseParams.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        if (delegateResponse.getStatusCode().intValue() != StatusCodeUtil.getInstance().getStatusCode("", BasicErrorCodes.KEY_SUCCESS).intValue())
        {
            if ("900100198".equals(String.valueOf(delegateResponse.getStatusCode())))
            {
                throw new AlepoCustomException(SubscriberActivityErrorKeys.KEY_FAILED_TO_PROCESS_PAYMENT_PROMOTION,
                        delegateResponse.getStatusCode() + "::" + delegateResponse.getStatusMessage());
            }
            else
            {
                throw new AlepoCustomException(PaymentGatewayCodes.CODE_PAYMENT_POST_PROCESSING_FAILED,
                        delegateResponse.getStatusCode() + "::" + delegateResponse.getStatusMessage());
            }
        }
    }


    public void processManuallyPayment(PaymentGatewayConfig gatewayConfig, Subscriber userObj, SubscriberDetail subscriberDetailObj,
            WebPaymentLogs paymentLog) throws AlepoCustomException
    {
        // initiate post payment here...
        DelegateContext context = getContext(paymentLog, gatewayConfig, userObj, subscriberDetailObj);
        DelegateResponse delegateResponse = DelegateHandler.getInstance().process(context, gatewayConfig.getHostedPostPaymentOperation());
        paymentLog.setPostAmountStatusCode(delegateResponse.getStatusCode() + "");
        paymentLog.setPostAmountMessage(delegateResponse.getStatusMessage());
        // saving webpayment log
        paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.MANUALLYPROCESSED.getValue());
        paymentLog.setLastProcessingDate(new Date());
        paymentLog.setRetryCount(paymentLog.getRetryCount() + 1);
        savePaymentLog(paymentLog);
        if (delegateResponse.getStatusCode().intValue() != StatusCodeUtil.getInstance().getStatusCode("", BasicErrorCodes.KEY_SUCCESS).intValue())
        {
            throw new AlepoCustomException("", PaymentGatewayCodes.CODE_PAYMENT_POST_PROCESSING_FAILED,
                    delegateResponse.getStatusCode() + "::" + delegateResponse.getStatusMessage());
        }
    }


    private DelegateContext getContext(WebPaymentLogs paymentLog, PaymentGatewayConfig gatewayConfig, Subscriber userObj,
            SubscriberDetail subscriberDetailObj)
    {
        DelegateContext context = new DelegateContext();
        context.setValue("paymentId", paymentLog.getPaymentLogIndex());
        context.setValue("amount", paymentLog.getAmount() + "");
        context.setValue("transactionFee", paymentLog.getTransactionFee() + "");
        context.setOperationCode(gatewayConfig.getHostedPostPaymentOperation());
        context.setValue(Subscriber.class.getName(), userObj);
        context.setValue(SubscriberDetail.class.getName(), subscriberDetailObj);
        context.setValue("subscriberIndex", paymentLog.getUserIndex() + "");
        context.setValue("subscriberId", userObj.getSubscriberId());
        context.setValue("transactionType", "Credit");
        context.setValue("postType", "Total");
        context.setValue("paymentMethod", "7");
        context.setValue("paymentInfo10", gatewayConfig.getGatewayIndex());
        context.setValue("paymentInfo9", gatewayConfig.getGatewayName());
        context.setValue("paymentInfo8", paymentLog.getTxn_ref());
        context.setValue("remark", "Online payment posted by customer throught payment gateway " + gatewayConfig.getGatewayName());
        context.setValue("description", "Online payment posted by customer throught payment gateway " + gatewayConfig.getGatewayName());
        context.setValue("gatewayConfig", gatewayConfig);
        if (StringUtils.isNotBlank(paymentLog.getInvoiceNumber()))
        {
            logger_.info("Invoice number is present, So we remove amount from Context.");
            context.setValue("invoiceNumber", paymentLog.getInvoiceNumber());
            context.setValue("amount", "0");
        }
        context.setValue("paymentLog", paymentLog);
        return context;
    }


    private void trustEveryone()
    {
        try
        {
            HttpsURLConnection.setDefaultHostnameVerifier(new HostnameVerifier()
            {

                public boolean verify(String hostname, SSLSession session)
                {
                    return true;
                }
            });
            SSLContext context = SSLContext.getInstance("TLS");
            context.init(null, new X509TrustManager[]{new X509TrustManager()
            {

                public void checkClientTrusted(X509Certificate[] chain, String authType) throws CertificateException
                {
                }


                public void checkServerTrusted(X509Certificate[] chain, String authType) throws CertificateException
                {
                }


                public X509Certificate[] getAcceptedIssuers()
                {
                    return new X509Certificate[0];
                }
            }}, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(context.getSocketFactory());
        }
        catch (Exception e)
        {
            logger_.error(e);
        }
    }


    public void setNotifications(String notifications, WebPaymentLogs paymentLog, Subscriber userObj)
    {
        try
        {
            if (!StringUtils.isEmpty(notifications))
            {
                Set<String> gatewayNotifications = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
                Collections.addAll(gatewayNotifications, StringUtils.split(notifications, ","));
                List<DataItem> dataItems = new ArrayList<DataItem>();
                DataItem initiator = new DataItem();
                initiator.setKey("Initiator");
                initiator.setValue(userObj.getSubscriberId());
                dataItems.add(initiator);
                DataItem subscriberIndex = new DataItem();
                subscriberIndex.setKey("subscriberIndex");
                subscriberIndex.setValue(userObj.getSubscriberId());
                dataItems.add(subscriberIndex);
                Map<String, Object> map = UIHelper.getObjectPropertiesAsMap(paymentLog);
                for (Entry<String, Object> entry : map.entrySet())
                {
                    DataItem item = new DataItem();
                    item.setKey(entry.getKey());
                    item.setValue(String.valueOf(entry.getValue()));
                    dataItems.add(item);
                }
                TriggerRequest[] request = new TriggerRequest[gatewayNotifications.size()];
                int i = 0;
                for (String event : gatewayNotifications)
                {
                    TriggerRequest notif = new TriggerRequest();
                    notif.setEventName(event);
                    notif.setPriority(4);
                    notif.setTimeToLive(0);
                    notif.setSync(false);
                    notif.setDataItems(dataItems.toArray(new DataItem[dataItems.size()]));
                    request[i++] = notif;
                }
                TriggerResponse[] respArray = NotificationServiceUtil.trigger(request);
                if (respArray != null)
                {
                    logger_.debug("Response array lenght is: " + respArray.length);
                    if (respArray.length > 0)
                    {
                        for (TriggerResponse resp : respArray)
                        {
                            logger_.info("Response code from notification is: " + resp.getStatusCode());
                        }
                    }
                }
            }
        }
        catch (Exception ex)
        {
            logger_.error(ex.getMessage());
        }
    }


    /**
     * This method is invoked when response validation type is "Using Transaction URL".
     * 
     * @param gatewayConfig
     * @param responseParams
     * @param paymentLog
     * @param requestMap
     * @throws AlepoCustomException
     */
    public void validateResponse(PaymentGatewayConfig gatewayConfig, Map<String, String> responseParams, WebPaymentLogs paymentLog,
            Map<String, String> requestMap) throws AlepoCustomException
    {
        if (gatewayConfig.getResponseValidationType() == 3)
        {
            if (isSuccessResponse(gatewayConfig, responseParams))
            {
                logger_.info("Successsus code found in response. So validate the transaction.");
                if (!isValidPaymentTransaction(gatewayConfig, responseParams, paymentLog, requestMap))
                {
                    throw new AlepoCustomException(PaymentGatewayCodes.CODE_RESPONSE_VALIDATION_FAILED, "Faild to validate response");
                }
            }
        }
    }


    /**
     * Before validating the transaction from payment gateway. First we need to check the
     * actual transaction is success or not. If success code is 0 then only we validate
     * the same transaction from payment gateway.
     * 
     * @param gatewayConfig
     * @param responseParams
     * @return
     */
    public boolean isSuccessResponse(PaymentGatewayConfig gatewayConfig, Map<String, String> responseParams)
    {
        try
        {
            String status = responseParams.get(gatewayConfig.getResponseStatusKey());
            String statusCodes = gatewayConfig.getResponseSuccessCodes();
            return Arrays.toString(statusCodes.split(",")).contains(status);
        }
        catch (Exception e)
        {
            logger_.error(e);
        }
        return false;
    }


    /**
     * This method validate the same transaction from payment gateway using validation
     * URL.
     * 
     * @param gatewayConfig
     * @param responseParams
     * @param paymentLog
     * @param requestMap
     * @return
     * @throws AlepoCustomException
     */
    public boolean isValidPaymentTransaction(PaymentGatewayConfig gatewayConfig, Map<String, String> responseParams, WebPaymentLogs paymentLog,
            Map<String, String> requestMap) throws AlepoCustomException
    {
        boolean valid = false;
        try
        {
            String transactionURL = getParsedTransactionURL(gatewayConfig, responseParams);
            trustEveryone();
            HttpClient client = new HttpClient();
            HttpMethodBase method = new GetMethod(transactionURL);
            GatewayParameterParser parser = new GatewayParameterParser(gatewayConfig, responseParams, paymentLog, requestMap);
            String hashKeyName = gatewayConfig.getResponseValidHashKey();
            String hashValue = parser.parseParameterValue(gatewayConfig.getResponseValidHashParameters());
            if (StringUtils.isNotBlank(gatewayConfig.getResponseValidHashMethod()))
            {
                logger_.info("HASH param key name " + hashKeyName);
                hashValue = EncryptUtil.encryptValue(gatewayConfig.getResponseValidHashMethod(), hashValue);
                logger_.info("Calculated HASH :" + hashValue);
            }
            method.addRequestHeader(hashKeyName, hashValue);
            String requestTimeout = ConfUtil.getInstance().getKeyValue("PaymentGatewayConfig", "RequestTimeout", "");
            client.getParams().setParameter("http.socket.timeout", GetterUtil.getInteger(requestTimeout, 5000));
            client.getParams().setParameter("http.useragent", "Mozilla/5.0");
            setAdditionalRequestProperty(client, gatewayConfig, responseParams, paymentLog, requestMap);
            int statusCode = client.executeMethod(method);
            if (statusCode != HttpStatus.SC_OK)
            {
                logger_.error("Method failed: " + method.getStatusLine());
                throw new AlepoCustomException(PaymentGatewayCodes.CODE_PAYMENT_FAILED, method.getStatusLine().toString());
            }
            if (statusCode == HttpStatus.SC_OK)
            {
                String response = new String(method.getResponseBody(), Charset.defaultCharset());
                logger_.debug("Payment Retry Response " + response);
                valid = true;
            }
        }
        catch (HttpException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(PaymentGatewayCodes.CODE_RESPONSE_VALIDATION_FAILED);
        }
        catch (IOException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(PaymentGatewayCodes.CODE_RESPONSE_VALIDATION_FAILED);
        }
        return valid;
    }


    private void setAdditionalRequestProperty(HttpClient client, PaymentGatewayConfig gatewayConfig, Map<String, String> responseParams,
            WebPaymentLogs paymentLog, Map<String, String> requestMap)
    {
        if (StringUtils.isNotBlank(gatewayConfig.getResponseValidOtherParameters()))
        {
            final GatewayParameterParser parser = new GatewayParameterParser(gatewayConfig, responseParams, paymentLog, requestMap);
            List<String> varList = parser.extractVariables(gatewayConfig.getResponseValidOtherParameters());
            logger_.debug("Additional Request Property Var List :" + varList);
            for (String str : varList)
            {
                String propertyName = "";
                String propertyValue = "";
                int parameterType = str.split("\\.").length;
                if (parameterType == 1)
                    propertyName = str;
                else
                    propertyName = str.split("\\.")[1];
                propertyValue = parser.parseParameterValue("[" + str + "]");
                if (StringUtils.isNotBlank(propertyName) && StringUtils.isNotBlank(propertyValue))
                {
                    logger_.info("Additional Property " + propertyName + " and property value is " + propertyValue);
                    client.getParams().setParameter(propertyName, propertyValue);
                }
            }
        }
    }


    private String getParsedTransactionURL(PaymentGatewayConfig gatewayConfig, Map<String, String> responseParams) throws AlepoCustomException
    {
        String parsedURL = "";
        if (null == gatewayConfig.getResponseValidationURL())
        {
            throw new AlepoCustomException(PaymentGatewayCodes.CODE_RESPONSE_VALIDATION_FAILED);
        }
        else
        {
            String rawTransactionURL = gatewayConfig.getResponseValidationURL();
            if (StringUtils.isNotBlank(gatewayConfig.getResponseValidURLParameters()))
            {
                String[] transaciotnsParam = gatewayConfig.getResponseValidURLParameters().split(",");
                for (String str : transaciotnsParam)
                {
                    String parameter = "[" + str + "]";
                    logger_.debug("Parameter : " + parameter);
                    rawTransactionURL = rawTransactionURL.replace(parameter, responseParams.get(str));
                }
                parsedURL = rawTransactionURL;
            }
            else
                parsedURL = rawTransactionURL;
        }
        logger_.debug("Parsed URL : " + parsedURL);
        return parsedURL;
    }
}