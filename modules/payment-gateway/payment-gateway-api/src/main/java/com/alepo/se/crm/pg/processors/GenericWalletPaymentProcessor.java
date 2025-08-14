/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pg.processors;

import com.alepo.se.administrator.utils.RestHttpClient;
import com.alepo.se.crm.pg.errorcodes.PaymentGatewayCodes;
import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.pg.model.PaymentGatewayParameters;
import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.pg.model.WebPaymentRequestParams;
import com.alepo.se.crm.pg.model.WebPaymentResponseParams;
import com.alepo.se.crm.pg.service.PaymentGatewayConfigLocalServiceUtil;
import com.alepo.se.crm.pg.service.PaymentGatewayParametersLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentLogsLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentRequestParamsLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentResponseParamsLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.pg.util.PaymentGatewayUtil;
import com.alepo.se.crm.pg.util.PaymentSecurityUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;
import com.alepo.se.crm.subscriber.enums.SubscriberState;

import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;

/**
 * Generic Wallet Payment Processor for initiating mobile money payments
 * 
 * @author Alepo
 */
@Component(service = RequestProcessorAbstract.class)
public class GenericWalletPaymentProcessor extends RequestProcessorAbstract {
    
    // Security: Whitelist of headers that are safe to log (non-sensitive)
    private static final Set<String> SAFE_HEADERS_TO_LOG = new HashSet<>();
    static {
        SAFE_HEADERS_TO_LOG.add("content-type");
        SAFE_HEADERS_TO_LOG.add("accept");
        SAFE_HEADERS_TO_LOG.add("accept-language");
        SAFE_HEADERS_TO_LOG.add("user-agent");
        SAFE_HEADERS_TO_LOG.add("cache-control");
        SAFE_HEADERS_TO_LOG.add("content-length");
        // Explicitly exclude: x-access-tokens, authorization, x-api-key, etc.
    }
    
    public GenericWalletPaymentProcessor() throws Exception {
        super(null, false);
    }
    
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        DelegateResponse response = new DelegateResponse();
        
        try {
            // Get required parameters with security validation
            String subscriberId = ctx.getStringValue("subscriberId");
            String mobileNumber = ctx.getStringValue("mobileNumber");
            String amount = ctx.getStringValue("amount");
            String token = ctx.getStringValue("token");
            
            // Input validation - Subscriber ID
            if (StringUtils.isEmpty(subscriberId)) {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_SUBSCRIBER_ID_REQUIRED);
                return response;
            }
            if (!PaymentSecurityUtil.isValidSubscriberId(subscriberId)) {
                logger_.error("Invalid subscriber ID format: " + PaymentSecurityUtil.maskSensitiveData(subscriberId));
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_SUBSCRIBER_NOT_FOUND);
                return response;
            }
            
            // Input validation - Mobile Number
            if (StringUtils.isEmpty(mobileNumber)) {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_MOBILE_NUMBER_REQUIRED);
                return response;
            }
            if (!PaymentSecurityUtil.isValidMobileNumber(mobileNumber)) {
                logger_.error("Invalid mobile number format: " + PaymentSecurityUtil.maskSensitiveData(mobileNumber));
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_MOBILE_NUMBER_REQUIRED);
                return response;
            }
            
            // Input validation - Amount
            if (StringUtils.isEmpty(amount)) {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_AMOUNT_INVALID);
                return response;
            }
            if (!PaymentSecurityUtil.isValidAmount(amount)) {
                logger_.error("Invalid amount format or value out of range: " + amount);
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_AMOUNT_INVALID);
                return response;
            }
            
            // Input validation - Token (if provided)
            if (StringUtils.isNotEmpty(token) && !PaymentSecurityUtil.isValidToken(token)) {
                logger_.error("Invalid token format detected");
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_TOKEN_RETRIEVAL_FAILED);
                return response;
            }
            
            // Get subscriber details
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            if (subscriber == null) {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_SUBSCRIBER_NOT_FOUND);
                return response;
            }
            
            SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
            if (subscriberDetail == null) {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_SUBSCRIBER_NOT_FOUND);
                return response;
            }
            
            // Get gateway configuration with validation
            String gatewayIdentifier = ctx.getStringValue("gatewayIdentifier");
            if (StringUtils.isEmpty(gatewayIdentifier)) {
                gatewayIdentifier = "WALLETPAY";
            }
            
            // Validate gateway identifier format
            if (!PaymentSecurityUtil.isValidGatewayIdentifier(gatewayIdentifier)) {
                logger_.error("Invalid gateway identifier format: " + gatewayIdentifier);
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_GATEWAY_CONFIG_INCOMPLETE);
                return response;
            }
            
            long companyId = GetterUtil.getLong(ctx.getKeyparamMap().get("companyId"));
            
            PaymentGatewayConfig gatewayConfig = null;
            try {
                gatewayConfig = PaymentGatewayConfigLocalServiceUtil.findByName(gatewayIdentifier);
            } catch (Exception e) {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_GATEWAY_NOT_CONFIGURED);
                return response;
            }
            
            if (!gatewayConfig.isIsEnabled()) {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_GATEWAY_DISABLED);
                return response;
            }
            
            // Validate gateway type is wallet (3)
            if (gatewayConfig.getGatewayType() != 3) {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_GATEWAY_CONFIG_INCOMPLETE);
                return response;
            }
            
            // Generate transaction reference
            String txnRef = "TXN_" + UUID.randomUUID().toString().replace("-", "").substring(0, 16);
            
            // Prepare parameters for payment log creation
            Map<String, String> paymentLogParams = new HashMap<>();
            paymentLogParams.put("paymentAmount", amount);
            
            // Get IP address with fallback
            String ipAddress = ctx.getStringValue("ipAddress");
            if (StringUtils.isEmpty(ipAddress)) {
                ipAddress = "127.0.0.1"; // Default IP if not provided
            }
            paymentLogParams.put("ipAddress", ipAddress);
            
            paymentLogParams.put("subscriberIndex", String.valueOf(subscriber.getSubscriberIndex()));
            paymentLogParams.put("subscriberId", subscriberId);
            paymentLogParams.put("gatewayIndex", String.valueOf(gatewayConfig.getGatewayIndex()));
            paymentLogParams.put("companyId", String.valueOf(companyId));
            
            // Create payment log using existing utility
            WebPaymentLogs paymentLog = null;
            try {
                logger_.info("Creating payment log with params: " + paymentLogParams);
                paymentLog = PaymentGatewayUtil.getInstance().createPaymentLog(paymentLogParams);
                // Update with our transaction reference
                paymentLog.setTxn_ref(txnRef);
                paymentLog.setPaymentStatus(-1); // NOTPROCESSED - same as hosted
                PaymentGatewayUtil.getInstance().savePaymentLog(paymentLog);
                logger_.info("Payment log created successfully with index: " + paymentLog.getPaymentLogIndex());
            } catch (AlepoCustomException e) {
                logger_.error("Failed to create payment log: " + e.getMessage(), e);
                logger_.error("Payment log params were: " + paymentLogParams);
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_PAYMENTLOG_NOT_CREATED);
                return response;
            }
            
            long paymentLogIndex = paymentLog.getPaymentLogIndex();
            
            // Initiate payment using configured parameters
            JSONObject paymentResponse = initiatePayment(gatewayConfig, subscriber, subscriberDetail,
                    mobileNumber, amount, txnRef, companyId, token, paymentLog);
            
            // Save response parameters for audit trail
            saveResponseParameters(paymentLog, paymentResponse);
            
            response.setValue("httpResponseCode",paymentResponse.getString("httpResponseCode"));
            String responseBody = paymentResponse.getString("responseBody");
            // responseBody is a json object, now need to iterate json object and set it in response
            JSONObject responseBodyJson = JSONFactoryUtil.createJSONObject(responseBody);
            Iterator<String> keys = responseBodyJson.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                Object value = responseBodyJson.get(key);
                response.setValue(key, value.toString());
            }
            logger_.info("response.getKeyparamMap() Map : " + response.getKeyparamMap());
           // gatewayConfig.setResponseStatusKey(httpCode);
           Map<String, String> requestMap = new HashMap<String, String>();
            List<WebPaymentRequestParams> requestParma = WebPaymentRequestParamsLocalServiceUtil
                    .findByPaymentLogIndex(paymentLog.getPaymentLogIndex());
            for (WebPaymentRequestParams param : requestParma)
            {
                requestMap.put(param.getParameterName(), param.getParameterValue());
            }
            logger_.info("response.getKeyparamMap() Map : " + response.getKeyparamMap());

            final Map<String, String> responseParams = PaymentGatewayUtil.getInstance().fetchContextParams(response.getKeyparamMap());
            logger_.info("responseParams Map : " + responseParams);
            ctx.setValue("subscriberIndex", subscriber.getSubscriberIndex());
            SubscriberDetail SubscriberDetailObj = SubscriberDetailLocalServiceUtil.getSubscriberDetail(paymentLog.getUserIndex());
            // validate response...
            if (gatewayConfig.isResponseValidationEnabled())
            {
                PaymentGatewayUtil.getInstance().validateResponse(gatewayConfig, responseParams, subscriber, SubscriberDetailObj, paymentLog,
                        requestMap);
            }
            PaymentGatewayUtil.getInstance().processResponse(gatewayConfig, responseParams, subscriber, SubscriberDetailObj, paymentLog,
                    requestMap);
            if (subscriber.getState().equals(SubscriberState.PAYMENTPENDING) && subscriber.getUserPaymentBalance() >= 0)
            {
                subscriber.updatePaymentStatus();
                SubscriberLocalServiceUtil.updateSubscriber(subscriber);
            }
            PaymentGatewayUtil.getInstance().setNotifications(gatewayConfig.getPaymentSuccessNotifications(), paymentLog, subscriber);
            Map<String, Object> responseKeyparamMap = response.getKeyparamMap();
            logger_.debug("Before change Response Key param Map : " + responseKeyparamMap);
            responseKeyparamMap.putAll(responseParams);
            response.putKeyparamMap(responseKeyparamMap);
            logger_.debug("After change Response Key param Map : " + responseKeyparamMap);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
          
            
        } catch (Exception e) {
            logger_.error("Error initiating generic wallet payment: " + e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_PAYMENT_INITIATION_FAILED, e.getMessage());
        }
        
        return response;
    }
    
    /**
     * Initiates payment using configured parameters from the database
     */
    private JSONObject initiatePayment(PaymentGatewayConfig gatewayConfig, Subscriber subscriber, SubscriberDetail subscriberDetail,
            String mobileNumber, String amount, String txnRef, long companyId , String token, WebPaymentLogs paymentLog) throws Exception {
        
        // Get configured parameters
        List<PaymentGatewayParameters> parameters = PaymentGatewayParametersLocalServiceUtil
                .getPaymentGatewayParameterses(0, Integer.MAX_VALUE);
        
        // Find payment endpoint from parameters
        String paymentEndpoint = findParameterValue(parameters, gatewayConfig.getGatewayIndex(), "PAYMENT_ENDPOINT");
        if (StringUtils.isEmpty(paymentEndpoint)) {
            paymentEndpoint = "paiement/now"; // Default fallback
        }
        
        String url = gatewayConfig.getGatewayURL() + paymentEndpoint;
        
        // Build request body using configured parameters
        JSONObject requestBody = JSONFactoryUtil.createJSONObject();
        
        // Build a generic placeholder map that can be extended via configuration
        Map<String, String> placeholderValues = buildBasePlaceholderMap(subscriber, subscriberDetail, mobileNumber, amount, txnRef);
        
        // Process each configured parameter
        for (PaymentGatewayParameters param : parameters) {
            if (param.getGatewayIndex() == gatewayConfig.getGatewayIndex() && param.isRequestParam()) {
                String paramName = param.getParameterName();
                String paramTemplateValue = param.getParameterValue();
                
                // Replace placeholders generically using base values and any configured constants
                String resolvedValue = replacePlaceholdersGenerically(
                    paramTemplateValue,
                    placeholderValues,
                    parameters,
                    gatewayConfig.getGatewayIndex(),
                    gatewayConfig
                );
                
                requestBody.put(paramName, resolvedValue);
            }
        }
        
        // Add authentication header
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("x-access-tokens", token);
        
        // Save the actual request parameters being sent to gateway
        saveActualRequestParameters(paymentLog, requestBody, url, headers);
        
        logger_.info("Initiating generic wallet payment with URL: " + url);
        logger_.debug("Payment request body: " + requestBody.toString());
        // Mask sensitive headers in logs
        Map<String, String> safeHeaders = new HashMap<>();
        for (Map.Entry<String, String> header : headers.entrySet()) {
            String headerKey = header.getKey().toLowerCase();
            if (SAFE_HEADERS_TO_LOG.contains(headerKey)) {
                safeHeaders.put(header.getKey(), header.getValue());
            } else {
                safeHeaders.put(header.getKey(), "***MASKED***");
            }
        }
        logger_.info("Payment request headers: " + safeHeaders.toString());
        
        JSONObject response = RestHttpClient.invokeRestAPI(url, requestBody.toString(), "POST", headers);
        
        int statusCode = response.getInt("statusCode");
        String responseBody = response.getString("responseBody");
        
        logger_.info("Payment initiation response status: " + statusCode);
        logger_.debug("Payment initiation response body: " + responseBody);
        //handle the case is resposebody returns the value like sample response  <!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 3.2 Final//EN"><title>500 Internal Server Error</title><h1>Internal Server Error</h1><p>The server encountered an internal error and was unable to complete your request. Either the server is overloaded or there is an error in the application.</p>
        if (responseBody.contains("<!DOCTYPE HTML PUBLIC")) {
            // Safely extract error message from HTML response with proper bounds checking and sanitization
            String message = "Server Error";
            try {
                int titleStart = responseBody.indexOf("<title>");
                int titleEnd = responseBody.indexOf("</title>");
                if (titleStart != -1 && titleEnd != -1 && titleEnd > titleStart + 7) {
                    message = responseBody.substring(titleStart + 7, titleEnd);
                    // Sanitize the message to prevent JSON injection using Liferay's utilities
                    message = com.liferay.portal.kernel.util.HtmlUtil.escape(message);
                    // Additional safety: limit message length
                    if (message.length() > 100) {
                        message = message.substring(0, 100);
                    }
                }
            } catch (Exception e) {
                logger_.error("Error parsing HTML error response", e);
                message = "Server Error";
            }
            // Use JSONFactoryUtil to properly create JSON response instead of string concatenation
            JSONObject errorResponse = JSONFactoryUtil.createJSONObject();
            errorResponse.put("httpResponseCode", statusCode);
            errorResponse.put("msg", message);
            responseBody = errorResponse.toString();
        }
        else{
            responseBody = response.getString("responseBody");
        }
        
        JSONObject jsonResponse = JSONFactoryUtil.createJSONObject(responseBody);
        jsonResponse.put("httpResponseCode", statusCode);
        jsonResponse.put("responseBody", responseBody);
        
        return jsonResponse;
    }
    
    /**
     * Builds a base placeholder map with common tokens. Keys are stored in lowercase.
     */
    private Map<String, String> buildBasePlaceholderMap(Subscriber subscriber, SubscriberDetail subscriberDetail,
                                                        String mobileNumber, String amount, String txnRef) {
        Map<String, String> values = new HashMap<>();
        values.put("txn_ref", StringUtils.defaultString(txnRef));
        values.put("mobile", StringUtils.defaultString(mobileNumber));
        values.put("amount", StringUtils.defaultString(amount));
        values.put("subscriberid", subscriber != null ? StringUtils.defaultString(subscriber.getSubscriberId()) : "");
        values.put("subscriberindex", subscriber != null ? String.valueOf(subscriber.getSubscriberIndex()) : "");
        
        String firstName = subscriberDetail != null ? StringUtils.defaultString(subscriberDetail.getFirstName()) : "";
        String lastName = subscriberDetail != null ? StringUtils.defaultString(subscriberDetail.getLastName()) : "";
        String fullName = (firstName + " " + lastName).trim();
        
        values.put("firstname", firstName);
        values.put("lastname", lastName);
        values.put("fullname", fullName);
        
        // Do NOT hardcode mode; take from configured parameters if provided
        return values;
    }
    
    /**
     * Generic placeholder replacement that supports any [key] present in either the base map or
     * in configured parameters (non-request params can act as constants). Unknown placeholders are left as-is.
     * Also supports resolving config fields: [clientId], [secretKey], [gatewayIdentifier], [gatewayName], [gatewayURL]
     */
    private String replacePlaceholdersGenerically(String template,
                                                  Map<String, String> baseValues,
                                                  List<PaymentGatewayParameters> allParameters,
                                                  long gatewayIndex,
                                                  PaymentGatewayConfig config) {
        if (StringUtils.isEmpty(template)) {
            return template;
        }
        
        Pattern p = Pattern.compile("\\[([a-zA-Z0-9_]+)\\]");
        Matcher m = p.matcher(template);
        StringBuffer result = new StringBuffer();
        
        while (m.find()) {
            String rawKey = m.group(1); // as in [key]
            String key = rawKey.toLowerCase();
            String replacement = null;
            
            // 1) From base values
            if (baseValues.containsKey(key)) {
                replacement = baseValues.get(key);
            }
            
            // 2) From configured parameters (treat non-request params as constants; fallback to any match)
            if (replacement == null) {
                for (PaymentGatewayParameters param : allParameters) {
                    if (param.getGatewayIndex() == gatewayIndex &&
                        rawKey.equalsIgnoreCase(param.getParameterName())) {
                        replacement = param.getParameterValue();
                        if (!param.isRequestParam()) {
                            break;
                        }
                    }
                }
            }
            
            // 3) From gateway config fields
            if (replacement == null && config != null) {
                if (rawKey.equalsIgnoreCase("clientId")) {
                    replacement = StringUtils.defaultString(config.getClientId());
                } else if (rawKey.equalsIgnoreCase("secretKey")) {
                    replacement = StringUtils.defaultString(config.getSecretkey());
                } else if (rawKey.equalsIgnoreCase("gatewayIdentifier")) {
                    replacement = StringUtils.defaultString(config.getGatewayIdentifier());
                } else if (rawKey.equalsIgnoreCase("gatewayName")) {
                    replacement = StringUtils.defaultString(config.getGatewayName());
                } else if (rawKey.equalsIgnoreCase("gatewayURL")) {
                    replacement = StringUtils.defaultString(config.getGatewayURL());
                }
            }
            
            if (replacement == null) {
                // Leave unknown placeholder untouched
                replacement = m.group(0);
            } else {
                replacement = Matcher.quoteReplacement(replacement);
            }
            m.appendReplacement(result, replacement);
        }
        m.appendTail(result);
        return result.toString();
    }
    
    /**
     * Replaces placeholders in parameter values with actual data
     */
    private String replacePlaceholders(String paramValue, Subscriber subscriber, SubscriberDetail subscriberDetail,
            String mobileNumber, String amount, String txnRef) {
        
        // Deprecated: kept for backward compatibility; now delegates to generic method
        Map<String, String> base = buildBasePlaceholderMap(subscriber, subscriberDetail, mobileNumber, amount, txnRef);
        List<PaymentGatewayParameters> parameters = PaymentGatewayParametersLocalServiceUtil.getPaymentGatewayParameterses(0, Integer.MAX_VALUE);
        return replacePlaceholdersGenerically(paramValue, base, parameters, 0, null); // Pass null for config as it's not a parameter
    }
    
    /**
     * Finds a parameter value by name from the list of parameters
     */
    private String findParameterValue(List<PaymentGatewayParameters> parameters, long gatewayIndex, String paramName) {
        for (PaymentGatewayParameters param : parameters) {
            if (param.getGatewayIndex() == gatewayIndex && paramName.equals(param.getParameterName())) {
                return param.getParameterValue();
            }
        }
        return null;
    }
    
    /**
     * Save the actual request parameters being sent to gateway
     */
    private void saveActualRequestParameters(WebPaymentLogs paymentLog, JSONObject requestBody, String url, Map<String, String> headers) {
        try {
            // Save the request URL
            saveRequestParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), 
                    "request_url", url);
            
            // Save the request method
            saveRequestParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), 
                    "request_method", "POST");
            
            // Save each request body parameter
            Iterator<String> keys = requestBody.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                Object value = requestBody.get(key);
                
                // Handle nested objects by converting to string
                String valueStr;
                if (value instanceof JSONObject || value instanceof JSONArray) {
                    valueStr = value.toString();
                } else {
                    valueStr = String.valueOf(value);
                }
                
                saveRequestParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), 
                         key, valueStr);
            }
            
            // Save only whitelisted headers to prevent sensitive data exposure
            for (Map.Entry<String, String> header : headers.entrySet()) {
                String headerKey = header.getKey().toLowerCase();
                if (SAFE_HEADERS_TO_LOG.contains(headerKey)) {
                    saveRequestParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), 
                            "header_" + header.getKey(), header.getValue());
                } else {
                    // Log that a header was masked but don't log its value
                    saveRequestParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), 
                            "header_" + header.getKey() + "_masked", "***SENSITIVE***");
                }
            }
            
            // Save the complete request body as JSON for reference
            String fullRequestBody = requestBody.toString();
            if (fullRequestBody.length() > 4000) {
                fullRequestBody = fullRequestBody.substring(0, 3997) + "...";
            }
            saveRequestParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), 
                    "request_body_json", fullRequestBody);
            
        } catch (Exception e) {
            logger_.error("Error saving actual request parameters", e);
        }
    }
    
    /**
     * Save individual request parameter
     */
    private void saveRequestParam(long paymentLogIndex, long companyId, String name, String value) {
        try {
            if (StringUtils.isNotEmpty(value)) {
                long paramIndex = CounterLocalServiceUtil.increment(WebPaymentRequestParams.class.getName());
                WebPaymentRequestParams param = WebPaymentRequestParamsLocalServiceUtil
                        .createWebPaymentRequestParams(paramIndex);
                param.setCompanyId(companyId);
                param.setPaymentLogIndex(paymentLogIndex);
                param.setParameterName(name);
                param.setParameterValue(value);
                WebPaymentRequestParamsLocalServiceUtil.updateWebPaymentRequestParams(param);
            }
        } catch (Exception e) {
            logger_.error("Error saving request param: " + name, e);
        }
    }
    
    /**
     * Save response parameters for audit trail
     */
    private void saveResponseParameters(WebPaymentLogs paymentLog, JSONObject paymentResponse) {
        try {
            // Save HTTP response code
            int httpCode = paymentResponse.getInt("httpResponseCode");
            saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), 
                    "http_response_code", String.valueOf(httpCode));
            
            // Save response body (truncate if too long)
            String responseBody = paymentResponse.getString("responseBody");
            if (StringUtils.isNotEmpty(responseBody)) {
                if (responseBody.length() > 4000) {
                    responseBody = responseBody.substring(0, 3997) + "...";
                }
                saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), 
                        "response_body", responseBody);
            }
            
            // Try to parse and save individual response fields
            try {
                if (StringUtils.isNotEmpty(responseBody)) {
                    JSONObject jsonResponse = JSONFactoryUtil.createJSONObject(responseBody);
                    
                    // Save common fields
                    saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), 
                            "status", jsonResponse.getString("status"));
                    saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), 
                            "message", jsonResponse.getString("message"));
                    saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), 
                            "transaction_id", jsonResponse.getString("transaction_id"));
                    
                    // Save any other fields that are strings and not too long
                    for (String key : jsonResponse.keySet()) {
                        if (!key.equals("status") && !key.equals("message") && !key.equals("transaction_id")) {
                            Object value = jsonResponse.get(key);
                            if (value instanceof String && value.toString().length() <= 255) {
                                saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), 
                                        key, value.toString());
                            }
                        }
                    }
                }
            } catch (Exception e) {
                // Response may not be JSON, ignore
                logger_.debug("Unable to parse response as JSON: " + e.getMessage());
            }
            
        } catch (Exception e) {
            logger_.error("Error saving response parameters", e);
        }
    }
    
    /**
     * Save individual response parameter
     */
    private void saveResponseParam(long paymentLogIndex, long companyId, String name, String value) {
        try {
            if (StringUtils.isNotEmpty(value)) {
                long paramIndex = CounterLocalServiceUtil.increment(WebPaymentResponseParams.class.getName());
                WebPaymentResponseParams param = WebPaymentResponseParamsLocalServiceUtil
                        .createWebPaymentResponseParams(paramIndex);
                param.setCompanyId(companyId);
                param.setPaymentLogIndex(paymentLogIndex);
                param.setParameterName(name);
                param.setParameterValue(value);
                WebPaymentResponseParamsLocalServiceUtil.updateWebPaymentResponseParams(param);
            }
        } catch (Exception e) {
            logger_.error("Error saving response param: " + name, e);
        }
    }
} 