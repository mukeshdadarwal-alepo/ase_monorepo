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
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;
import com.alepo.se.crm.subscriber.enums.SubscriberState;

import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Wallet Payment Processor for initiating mobile money payments
 * 
 * @author Alepo
 */
@Component(service = RequestProcessorAbstract.class)
public class WalletPaymentProcessor extends RequestProcessorAbstract
{

    public WalletPaymentProcessor() throws Exception
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            // Get required parameters
            String subscriberId = ctx.getStringValue("subscriberId");
            String mobileNumber = ctx.getStringValue("mobileNumber");
            String amount = ctx.getStringValue("amount");
            String token = ctx.getStringValue("token");
            // Get subscriber details
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            if (subscriber == null)
            {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_SUBSCRIBER_NOT_FOUND);
                return response;
            }
            SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriber.getSubscriberIndex());
            if (subscriberDetail == null)
            {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_SUBSCRIBER_NOT_FOUND);
                return response;
            }
            // Get gateway configuration
            String gatewayIdentifier = ctx.getStringValue("gatewayIdentifier");
            if (StringUtils.isEmpty(gatewayIdentifier))
            {
                gatewayIdentifier = "WALLETPAY";
            }
            long companyId = GetterUtil.getLong(ctx.getKeyparamMap().get("companyId"));
            PaymentGatewayConfig gatewayConfig = null;
            try
            {
                gatewayConfig = PaymentGatewayConfigLocalServiceUtil.findByName(gatewayIdentifier);
            }
            catch (Exception e)
            {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_GATEWAY_NOT_CONFIGURED);
                return response;
            }
            if (!gatewayConfig.isIsEnabled())
            {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_GATEWAY_DISABLED);
                return response;
            }
            // Validate gateway type is wallet (3)
            if (gatewayConfig.getGatewayType() != 3)
            {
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
            if (StringUtils.isEmpty(ipAddress))
            {
                ipAddress = "127.0.0.1"; // Default IP if not provided
            }
            paymentLogParams.put("ipAddress", ipAddress);
            paymentLogParams.put("subscriberIndex", String.valueOf(subscriber.getSubscriberIndex()));
            paymentLogParams.put("subscriberId", subscriberId);
            paymentLogParams.put("gatewayIndex", String.valueOf(gatewayConfig.getGatewayIndex()));
            paymentLogParams.put("companyId", String.valueOf(companyId));
            // Create payment log using existing utility
            WebPaymentLogs paymentLog = null;
            try
            {
                logger_.info("Creating payment log with params: " + paymentLogParams);
                paymentLog = PaymentGatewayUtil.getInstance().createPaymentLog(paymentLogParams);
                // Update with our transaction reference
                paymentLog.setTxn_ref(txnRef);
                paymentLog.setPaymentStatus(-1); // NOTPROCESSED - same as hosted
                PaymentGatewayUtil.getInstance().savePaymentLog(paymentLog);
                logger_.info("Payment log created successfully with index: " + paymentLog.getPaymentLogIndex());
            }
            catch (AlepoCustomException e)
            {
                logger_.error("Failed to create payment log: " + e.getMessage(), e);
                logger_.error("Payment log params were: " + paymentLogParams);
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_PAYMENTLOG_NOT_CREATED);
                return response;
            }
            long paymentLogIndex = paymentLog.getPaymentLogIndex();
            // Initiate payment using configured parameters
            JSONObject paymentResponse = initiatePayment(gatewayConfig, subscriber, subscriberDetail, mobileNumber, amount, txnRef, companyId, token,
                    paymentLog);
            // Save response parameters for audit trail
            saveResponseParameters(paymentLog, paymentResponse);
            response.setValue("httpResponseCode", paymentResponse.getString("httpResponseCode"));
            String responseBody = paymentResponse.getString("responseBody");
            // responseBody is a json object, now need to iterate json object and set it
            // in response
            JSONObject responseBodyJson = JSONFactoryUtil.createJSONObject(responseBody);
            Iterator<String> keys = responseBodyJson.keys();
            while (keys.hasNext())
            {
                String key = keys.next();
                Object value = responseBodyJson.get(key);
                response.setValue(key, value.toString());
            }
            // Extract transaction ID for status checking
            String transactionId = null;
            String transactionIdField = findParameterValue(
                    PaymentGatewayParametersLocalServiceUtil.getPaymentGatewayParameterses(0, Integer.MAX_VALUE), gatewayConfig.getGatewayIndex(),
                    "TRANSACTION_ID_FIELD");
            if (StringUtils.isEmpty(transactionIdField))
            {
                transactionIdField = "id_paiement"; // Default field
            }
            if (responseBodyJson.has(transactionIdField))
            {
                transactionId = responseBodyJson.getString(transactionIdField);
                logger_.info("Extracted transaction ID: " + transactionId + " from field: " + transactionIdField);
                // Store transaction ID in payment log for future reference
                if (StringUtils.isNotEmpty(transactionId))
                {
                    // Save transaction ID as response parameter
                    saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), "gateway_transaction_id", transactionId);
                }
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
            // Check if retry processing is enabled and we have a transaction ID for
            // status checking
            boolean shouldCheckStatus = false;
            String initialStatus = "UNKNOWN";
            
            if (gatewayConfig.isRetryProcessingEnabled() && StringUtils.isNotEmpty(transactionId))
            {
                // Check initial payment status to determine if we need to poll
                initialStatus = determineInitialPaymentStatus(responseBodyJson, gatewayConfig);
                logger_.info("Initial payment status: " + initialStatus);
                
                // For wallet payments, always treat initial response as PENDING if status check is enabled
                // The actual success/failure will be determined by the status check API
                if ("PENDING".equalsIgnoreCase(initialStatus) || "SUCCESS".equalsIgnoreCase(initialStatus))
                {
                    shouldCheckStatus = true;
                    // Always set as PENDING initially for wallet payments with status check
                    paymentLog.setPaymentStatus(5); // PENDING (correct value)
                    paymentLog.setPaymentGatewayMessage("Payment initiated, awaiting confirmation");
                    
                    // Update the payment log immediately with initial response
                    try
                    {
                        // Store the initial response parameters but don't process payment yet
                        // Save transaction ID as response parameter
                        saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), "gateway_transaction_id", transactionId);
                        WebPaymentLogsLocalServiceUtil.updateWebPaymentLogs(paymentLog);
                        logger_.info("Payment log updated with initial PENDING status");
                    }
                    catch (Exception e)
                    {
                        logger_.error("Error updating payment log with initial status", e);
                    }
                }
                else if ("FAILED".equalsIgnoreCase(initialStatus))
                {
                    // Only if explicitly failed, don't check status
                    shouldCheckStatus = false;
                    paymentLog.setPaymentStatus(2); // FAILED (correct value)
                    paymentLog.setPaymentGatewayMessage("Payment initiation failed");
                    WebPaymentLogsLocalServiceUtil.updateWebPaymentLogs(paymentLog);
                }
            }
            
            // If status checking is needed, perform retry logic
            if (shouldCheckStatus)
            {
                logger_.info("Payment is pending, starting status check for transaction: " + transactionId);
                // Status check will handle all post-payment processing based on final status
                performStatusCheckWithRetry(gatewayConfig, transactionId, paymentLog, subscriber, subscriberDetail, ctx, response);
                // DO NOT process payment here - it will be done in performStatusCheckWithRetry
            }
            else if (!"FAILED".equalsIgnoreCase(initialStatus))
            {
                // Only for non-wallet payments or when status check is disabled
                // This block should rarely execute for wallet payments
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
            }
            Map<String, Object> responseKeyparamMap = response.getKeyparamMap();
            logger_.debug("Before change Response Key param Map : " + responseKeyparamMap);
            responseKeyparamMap.putAll(responseParams);
            response.putKeyparamMap(responseKeyparamMap);
            logger_.debug("After change Response Key param Map : " + responseKeyparamMap);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (Exception e)
        {
            logger_.error("Error initiating generic wallet payment: " + e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_PAYMENT_INITIATION_FAILED, e.getMessage());
        }
        return response;
    }


    /**
     * Initiates payment using configured parameters from the database
     */
    private JSONObject initiatePayment(PaymentGatewayConfig gatewayConfig, Subscriber subscriber, SubscriberDetail subscriberDetail,
            String mobileNumber, String amount, String txnRef, long companyId, String token, WebPaymentLogs paymentLog) throws Exception
    {
        // Get configured parameters
        List<PaymentGatewayParameters> parameters = PaymentGatewayParametersLocalServiceUtil.getPaymentGatewayParameterses(0, Integer.MAX_VALUE);
        // Find payment endpoint from parameters
        String paymentEndpoint = findParameterValue(parameters, gatewayConfig.getGatewayIndex(), "PAYMENT_ENDPOINT");
        if (StringUtils.isEmpty(paymentEndpoint))
        {
            paymentEndpoint = "paiement/now"; // Default fallback
        }
        String url = gatewayConfig.getGatewayURL() + paymentEndpoint;
        // Build request body using configured parameters
        JSONObject requestBody = JSONFactoryUtil.createJSONObject();
        // Build a generic placeholder map that can be extended via configuration
        Map<String, String> placeholderValues = buildBasePlaceholderMap(subscriber, subscriberDetail, mobileNumber, amount, txnRef);
        // Process each configured parameter
        for (PaymentGatewayParameters param : parameters)
        {
            if (param.getGatewayIndex() == gatewayConfig.getGatewayIndex() && param.isRequestParam())
            {
                String paramName = param.getParameterName();
                String paramTemplateValue = param.getParameterValue();
                // Replace placeholders generically using base values and any configured
                // constants
                String resolvedValue = replacePlaceholdersGenerically(paramTemplateValue, placeholderValues, parameters,
                        gatewayConfig.getGatewayIndex(), gatewayConfig);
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
        logger_.info("Payment request headers: " + headers.toString());
        JSONObject response = RestHttpClient.invokeRestAPI(url, requestBody.toString(), "POST", headers);
        int statusCode = response.getInt("statusCode");
        String responseBody = response.getString("responseBody");
        logger_.info("Payment initiation response status: " + statusCode);
        logger_.debug("Payment initiation response body: " + responseBody);
        // handle the case is resposebody returns the value like sample response <!DOCTYPE
        // HTML PUBLIC "-//W3C//DTD HTML 3.2 Final//EN"><title>500 Internal Server
        // Error</title><h1>Internal Server Error</h1><p>The server encountered an
        // internal error and was unable to complete your request. Either the server is
        // overloaded or there is an error in the application.</p>
        if (responseBody.contains("<!DOCTYPE HTML PUBLIC"))
        {
            // insted of hard code use statuscode and read message from response html
            String message = responseBody.substring(responseBody.indexOf("<title>") + 7, responseBody.indexOf("</title>"));
            responseBody = "{\"httpResponseCode\":500,\"msg\":\"" + message + "\"}";
        }
        else
        {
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
    private Map<String, String> buildBasePlaceholderMap(Subscriber subscriber, SubscriberDetail subscriberDetail, String mobileNumber, String amount,
            String txnRef)
    {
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
     * Generic placeholder replacement that supports any [key] present in either the base
     * map or in configured parameters (non-request params can act as constants). Unknown
     * placeholders are left as-is. Also supports resolving config fields: [clientId],
     * [secretKey], [gatewayIdentifier], [gatewayName], [gatewayURL]
     */
    private String replacePlaceholdersGenerically(String template, Map<String, String> baseValues, List<PaymentGatewayParameters> allParameters,
            long gatewayIndex, PaymentGatewayConfig config)
    {
        if (StringUtils.isEmpty(template))
        {
            return template;
        }
        Pattern p = Pattern.compile("\\[([a-zA-Z0-9_]+)\\]");
        Matcher m = p.matcher(template);
        StringBuffer result = new StringBuffer();
        while (m.find())
        {
            String rawKey = m.group(1); // as in [key]
            String key = rawKey.toLowerCase();
            String replacement = null;
            // 1) From base values
            if (baseValues.containsKey(key))
            {
                replacement = baseValues.get(key);
            }
            // 2) From configured parameters (treat non-request params as constants;
            // fallback to any match)
            if (replacement == null)
            {
                for (PaymentGatewayParameters param : allParameters)
                {
                    if (param.getGatewayIndex() == gatewayIndex && rawKey.equalsIgnoreCase(param.getParameterName()))
                    {
                        replacement = param.getParameterValue();
                        if (!param.isRequestParam())
                        {
                            break;
                        }
                    }
                }
            }
            // 3) From gateway config fields
            if (replacement == null && config != null)
            {
                if (rawKey.equalsIgnoreCase("clientId"))
                {
                    replacement = StringUtils.defaultString(config.getClientId());
                }
                else if (rawKey.equalsIgnoreCase("secretKey"))
                {
                    replacement = StringUtils.defaultString(config.getSecretkey());
                }
                else if (rawKey.equalsIgnoreCase("gatewayIdentifier"))
                {
                    replacement = StringUtils.defaultString(config.getGatewayIdentifier());
                }
                else if (rawKey.equalsIgnoreCase("gatewayName"))
                {
                    replacement = StringUtils.defaultString(config.getGatewayName());
                }
                else if (rawKey.equalsIgnoreCase("gatewayURL"))
                {
                    replacement = StringUtils.defaultString(config.getGatewayURL());
                }
            }
            if (replacement == null)
            {
                // Leave unknown placeholder untouched
                replacement = m.group(0);
            }
            else
            {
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
    private String replacePlaceholders(String paramValue, Subscriber subscriber, SubscriberDetail subscriberDetail, String mobileNumber,
            String amount, String txnRef)
    {
        // Deprecated: kept for backward compatibility; now delegates to generic method
        Map<String, String> base = buildBasePlaceholderMap(subscriber, subscriberDetail, mobileNumber, amount, txnRef);
        List<PaymentGatewayParameters> parameters = PaymentGatewayParametersLocalServiceUtil.getPaymentGatewayParameterses(0, Integer.MAX_VALUE);
        return replacePlaceholdersGenerically(paramValue, base, parameters, 0, null); // Pass
                                                                                      // null
                                                                                      // for
                                                                                      // config
                                                                                      // as
                                                                                      // it's
                                                                                      // not
                                                                                      // a
                                                                                      // parameter
    }


    /**
     * Finds a parameter value by name from the list of parameters
     */
    private String findParameterValue(List<PaymentGatewayParameters> parameters, long gatewayIndex, String paramName)
    {
        for (PaymentGatewayParameters param : parameters)
        {
            if (param.getGatewayIndex() == gatewayIndex && paramName.equals(param.getParameterName()))
            {
                return param.getParameterValue();
            }
        }
        return null;
    }


    /**
     * Save the actual request parameters being sent to gateway
     */
    private void saveActualRequestParameters(WebPaymentLogs paymentLog, JSONObject requestBody, String url, Map<String, String> headers)
    {
        try
        {
            // Save the request URL
            saveRequestParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), "request_url", url);
            // Save the request method
            saveRequestParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), "request_method", "POST");
            // Save each request body parameter
            Iterator<String> keys = requestBody.keys();
            while (keys.hasNext())
            {
                String key = keys.next();
                Object value = requestBody.get(key);
                // Handle nested objects by converting to string
                String valueStr;
                if (value instanceof JSONObject || value instanceof JSONArray)
                {
                    valueStr = value.toString();
                }
                else
                {
                    valueStr = String.valueOf(value);
                }
                saveRequestParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), key, valueStr);
            }
            // Save relevant headers (excluding sensitive auth token)
            for (Map.Entry<String, String> header : headers.entrySet())
            {
                if (!"x-access-tokens".equalsIgnoreCase(header.getKey()))
                {
                    saveRequestParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), "header_" + header.getKey(), header.getValue());
                }
            }
            // Save the complete request body as JSON for reference
            String fullRequestBody = requestBody.toString();
            if (fullRequestBody.length() > 4000)
            {
                fullRequestBody = fullRequestBody.substring(0, 3997) + "...";
            }
            saveRequestParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), "request_body_json", fullRequestBody);
        }
        catch (Exception e)
        {
            logger_.error("Error saving actual request parameters", e);
        }
    }


    /**
     * Save individual request parameter
     */
    private void saveRequestParam(long paymentLogIndex, long companyId, String name, String value)
    {
        try
        {
            if (StringUtils.isNotEmpty(value))
            {
                long paramIndex = CounterLocalServiceUtil.increment(WebPaymentRequestParams.class.getName());
                WebPaymentRequestParams param = WebPaymentRequestParamsLocalServiceUtil.createWebPaymentRequestParams(paramIndex);
                param.setCompanyId(companyId);
                param.setPaymentLogIndex(paymentLogIndex);
                param.setParameterName(name);
                param.setParameterValue(value);
                WebPaymentRequestParamsLocalServiceUtil.updateWebPaymentRequestParams(param);
            }
        }
        catch (Exception e)
        {
            logger_.error("Error saving request param: " + name, e);
        }
    }


    /**
     * Save response parameters for audit trail
     */
    private void saveResponseParameters(WebPaymentLogs paymentLog, JSONObject paymentResponse)
    {
        try
        {
            // Save HTTP response code
            int httpCode = paymentResponse.getInt("httpResponseCode");
            saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), "http_response_code", String.valueOf(httpCode));
            // Save response body (truncate if too long)
            String responseBody = paymentResponse.getString("responseBody");
            if (StringUtils.isNotEmpty(responseBody))
            {
                if (responseBody.length() > 4000)
                {
                    responseBody = responseBody.substring(0, 3997) + "...";
                }
                saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), "response_body", responseBody);
            }
            // Try to parse and save individual response fields
            try
            {
                if (StringUtils.isNotEmpty(responseBody))
                {
                    JSONObject jsonResponse = JSONFactoryUtil.createJSONObject(responseBody);
                    // Save common fields
                    saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), "status", jsonResponse.getString("status"));
                    saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), "message", jsonResponse.getString("message"));
                    saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), "transaction_id",
                            jsonResponse.getString("transaction_id"));
                    // Save any other fields that are strings and not too long
                    for (String key : jsonResponse.keySet())
                    {
                        if (!key.equals("status") && !key.equals("message") && !key.equals("transaction_id"))
                        {
                            Object value = jsonResponse.get(key);
                            if (value instanceof String && value.toString().length() <= 255)
                            {
                                saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), key, value.toString());
                            }
                        }
                    }
                }
            }
            catch (Exception e)
            {
                // Response may not be JSON, ignore
                logger_.debug("Unable to parse response as JSON: " + e.getMessage());
            }
        }
        catch (Exception e)
        {
            logger_.error("Error saving response parameters", e);
        }
    }


    /**
     * Save individual response parameter
     */
    private void saveResponseParam(long paymentLogIndex, long companyId, String name, String value)
    {
        try
        {
            if (StringUtils.isNotEmpty(value))
            {
                long paramIndex = CounterLocalServiceUtil.increment(WebPaymentResponseParams.class.getName());
                WebPaymentResponseParams param = WebPaymentResponseParamsLocalServiceUtil.createWebPaymentResponseParams(paramIndex);
                param.setCompanyId(companyId);
                param.setPaymentLogIndex(paymentLogIndex);
                param.setParameterName(name);
                param.setParameterValue(value);
                WebPaymentResponseParamsLocalServiceUtil.updateWebPaymentResponseParams(param);
            }
        }
        catch (Exception e)
        {
            logger_.error("Error saving response param: " + name, e);
        }
    }


    /**
     * Determines the initial payment status from the response
     */
    private String determineInitialPaymentStatus(JSONObject responseBody, PaymentGatewayConfig gatewayConfig)
    {
        try
        {
            // Get the status field name from configuration or use default
            String statusField = gatewayConfig.getResponseStatusKey();
            if (StringUtils.isEmpty(statusField))
            {
                statusField = "status";
            }
            // Get status value from response
            String statusValue = "";
            if (responseBody.has(statusField))
            {
                statusValue = responseBody.getString(statusField);
            }
            else if (responseBody.has("msg"))
            {
                // For Wortispay, check the msg field
                statusValue = responseBody.getString("msg");
            }
            else if (responseBody.has("message"))
            {
                // Alternative message field
                statusValue = responseBody.getString("message");
            }
            else if (responseBody.has("httpResponseCode"))
            {
                // Fallback to HTTP response code
                statusValue = responseBody.getString("httpResponseCode");
            }
            // Map status to internal status using configuration
            return mapStatusToInternal(statusValue, gatewayConfig);
        }
        catch (Exception e)
        {
            logger_.error("Error determining initial payment status", e);
            return "UNKNOWN";
        }
    }


    /**
     * Maps external status to internal status based on gateway configuration
     */
    private String mapStatusToInternal(String externalStatus, PaymentGatewayConfig gatewayConfig)
    {
        if (StringUtils.isEmpty(externalStatus))
        {
            return "UNKNOWN";
        }
        String upperStatus = externalStatus.toUpperCase().trim();
        // Get status codes from gateway config
        String successCodes = gatewayConfig.getResponseSuccessCodes();
        String pendingCodes = gatewayConfig.getResponsePendingCodes();
        String failedCodes = gatewayConfig.getResponseCancelCodes();
        // Check success codes
        if (StringUtils.isNotEmpty(successCodes) && isStatusInList(upperStatus, successCodes))
        {
            return "SUCCESS";
        }
        // Check pending codes
        if (StringUtils.isNotEmpty(pendingCodes) && isStatusInList(upperStatus, pendingCodes))
        {
            return "PENDING";
        }
        // Check failed codes
        if (StringUtils.isNotEmpty(failedCodes) && isStatusInList(upperStatus, failedCodes))
        {
            return "FAILED";
        }
        // Default to pending if not clearly success or failure
        return "PENDING";
    }


    /**
     * Checks if a status is in a comma-separated list of codes
     */
    private boolean isStatusInList(String status, String codeList)
    {
        if (StringUtils.isEmpty(codeList))
        {
            return false;
        }
        String[] codes = codeList.split(",");
        for (String code : codes)
        {
            if (status.equalsIgnoreCase(code.trim()))
            {
                return true;
            }
        }
        return false;
    }


    /**
     * Performs status check with retry logic based on gateway configuration
     */
    private void performStatusCheckWithRetry(PaymentGatewayConfig gatewayConfig, String transactionId, WebPaymentLogs paymentLog,
            Subscriber subscriber, SubscriberDetail subscriberDetail, DelegateContext ctx, DelegateResponse response)
    {
        try
        {
            // Get configuration parameters
            int maxRetries = gatewayConfig.getNumberOfRetries();
            if (maxRetries <= 0)
            {
                maxRetries = 10; // Default
            }
            // Get polling interval from parameters
            int pollingInterval = 30; // Default 30 seconds
            List<PaymentGatewayParameters> parameters = PaymentGatewayParametersLocalServiceUtil.getPaymentGatewayParameterses(0, Integer.MAX_VALUE);
            String intervalStr = findParameterValue(parameters, gatewayConfig.getGatewayIndex(), "STATUS_CHECK_INTERVAL");
            if (StringUtils.isNotEmpty(intervalStr))
            {
                try
                {
                    pollingInterval = Integer.parseInt(intervalStr);
                }
                catch (NumberFormatException e)
                {
                    logger_.warn("Invalid STATUS_CHECK_INTERVAL value: " + intervalStr + ", using default 30 seconds");
                }
            }
            logger_.info("Starting status check for transaction: " + transactionId + " with max retries: " + maxRetries + ", interval: "
                    + pollingInterval + "s");
            int retryCount = 0;
            String finalStatus = "PENDING";
            JSONObject statusResponse = null;
            while (retryCount < maxRetries && "PENDING".equals(finalStatus))
            {
                try
                {
                    // Wait before checking (except for first attempt)
                    if (retryCount > 0)
                    {
                        logger_.info("Waiting " + pollingInterval + " seconds before retry " + retryCount + " of " + maxRetries);
                        TimeUnit.SECONDS.sleep(pollingInterval);
                    }
                    // Perform status check
                    statusResponse = performSingleStatusCheck(gatewayConfig, transactionId, paymentLog);
                    // Determine status from response
                    finalStatus = determinePaymentStatusFromResponse(statusResponse, gatewayConfig);
                    logger_.info("Status check attempt " + (retryCount + 1) + " returned status: " + finalStatus);
                    // Update retry count in payment log
                    paymentLog.setRetryCount(retryCount + 1);
                    paymentLog.setLastProcessingDate(new Date());
                    WebPaymentLogsLocalServiceUtil.updateWebPaymentLogs(paymentLog);
                    retryCount++;
                }
                catch (Exception e)
                {
                    logger_.error("Error during status check attempt " + (retryCount + 1), e);
                    retryCount++;
                    if (retryCount >= maxRetries)
                    {
                        finalStatus = "FAILED";
                        break;
                    }
                }
            }
            // Process final status
            processFinalPaymentStatus(finalStatus, statusResponse, paymentLog, subscriber, subscriberDetail, gatewayConfig, ctx, response);
        }
        catch (Exception e)
        {
            logger_.error("Error in status check retry logic", e);
            paymentLog.setPaymentStatus(2); // FAILED (correct value)
            paymentLog.setFailureReason("Status check failed: " + e.getMessage());
            try
            {
                WebPaymentLogsLocalServiceUtil.updateWebPaymentLogs(paymentLog);
            }
            catch (Exception ex)
            {
                logger_.error("Error updating payment log", ex);
            }
        }
    }


    /**
     * Performs a single status check API call
     */
    private JSONObject performSingleStatusCheck(PaymentGatewayConfig gatewayConfig, String transactionId, WebPaymentLogs paymentLog) throws Exception
    {
        // Get status check URL from configuration
        String statusUrl = gatewayConfig.getRetryQueryURL();
        if (StringUtils.isEmpty(statusUrl))
        {
            throw new Exception("Status check URL not configured");
        }
        // Replace transaction ID placeholder if present
        statusUrl = statusUrl.replace("{transactionId}", transactionId);
        statusUrl = statusUrl.replace("{txnId}", transactionId);
        statusUrl = statusUrl.replace("[transactionId]", transactionId);
        // Get request method from configuration
        String method = gatewayConfig.getRetryRequestType();
        if (StringUtils.isEmpty(method))
        {
            method = "POST";  // Default to POST for Wortispay
        }
        // Prepare headers
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        
        // Get authentication token for status check
        String token = getAuthenticationToken(gatewayConfig, paymentLog);
        if (StringUtils.isNotEmpty(token))
        {
            // Add token to header - get header name from configuration
            List<PaymentGatewayParameters> headerParams = PaymentGatewayParametersLocalServiceUtil.getPaymentGatewayParameterses(0, Integer.MAX_VALUE);
            String tokenHeaderName = findParameterValue(headerParams, gatewayConfig.getGatewayIndex(), "TOKEN_HEADER_NAME");
            if (StringUtils.isEmpty(tokenHeaderName))
            {
                tokenHeaderName = "x-access-tokens"; // Default for Wortispay
            }
            headers.put(tokenHeaderName, token);
        }
        else
        {
            logger_.warn("No authentication token available for status check, attempting without authentication");
        }
        
        logger_.info("Calling status check API: " + statusUrl + " with method: " + method);
        JSONObject response;
        if ("POST".equalsIgnoreCase(method))
        {
            // Get configurable field name for status check request body
            List<PaymentGatewayParameters> parameters = PaymentGatewayParametersLocalServiceUtil.getPaymentGatewayParameterses(0, Integer.MAX_VALUE);
            String statusCheckFieldName = findParameterValue(parameters, gatewayConfig.getGatewayIndex(), "STATUS_CHECK_REQUEST_FIELD");
            if (StringUtils.isEmpty(statusCheckFieldName))
            {
                statusCheckFieldName = "code_paiement"; // Default for Wortispay
            }
            
            // Build request body with configurable field name
            JSONObject requestBody = JSONFactoryUtil.createJSONObject();
            requestBody.put(statusCheckFieldName, transactionId);
            
            logger_.info("Status check request body: " + requestBody.toString());
            response = RestHttpClient.invokeRestAPI(statusUrl, requestBody.toString(), "POST", headers);
        }
        else
        {
            // For GET, transaction ID is already in URL
            response = RestHttpClient.invokeRestAPI(statusUrl, null, "GET", headers);
        }
        // Save status check response
        saveStatusCheckResponse(paymentLog, response);
        return response;
    }


    /**
     * Determines payment status from status check response
     */
    private String determinePaymentStatusFromResponse(JSONObject response, PaymentGatewayConfig gatewayConfig)
    {
        try
        {
            int statusCode = response.getInt("statusCode");
            String responseBody = response.getString("responseBody");
            if (statusCode != 200)
            {
                logger_.warn("Status check returned non-200 code: " + statusCode);
                return "PENDING"; // Continue checking
            }
            JSONObject jsonResponse = JSONFactoryUtil.createJSONObject(responseBody);
            // Get status field from parameters or use default
            String statusField = findParameterValue(PaymentGatewayParametersLocalServiceUtil.getPaymentGatewayParameterses(0, Integer.MAX_VALUE),
                    gatewayConfig.getGatewayIndex(), "STATUS_FIELD");
            if (StringUtils.isEmpty(statusField))
            {
                statusField = "status";
            }
            String statusValue = jsonResponse.getString(statusField);
            return mapStatusToInternal(statusValue, gatewayConfig);
        }
        catch (Exception e)
        {
            logger_.error("Error determining status from response", e);
            return "PENDING";
        }
    }


    /**
     * Saves status check response for audit
     */
    private void saveStatusCheckResponse(WebPaymentLogs paymentLog, JSONObject response)
    {
        try
        {
            int statusCode = response.getInt("statusCode");
            String responseBody = response.getString("responseBody");
            saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), "status_check_http_code_" + paymentLog.getRetryCount(),
                    String.valueOf(statusCode));
            if (responseBody != null && responseBody.length() > 4000)
            {
                responseBody = responseBody.substring(0, 3997) + "...";
            }
            saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), "status_check_response_" + paymentLog.getRetryCount(),
                    responseBody);
            saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), "status_check_timestamp_" + paymentLog.getRetryCount(),
                    String.valueOf(System.currentTimeMillis()));
        }
        catch (Exception e)
        {
            logger_.error("Error saving status check response", e);
        }
    }


    /**
     * Processes the final payment status and updates accordingly
     */
    private void processFinalPaymentStatus(String finalStatus, JSONObject statusResponse, WebPaymentLogs paymentLog, Subscriber subscriber,
            SubscriberDetail subscriberDetail, PaymentGatewayConfig gatewayConfig, DelegateContext ctx, DelegateResponse response)
    {
        try
        {
            logger_.info("Processing final payment status: " + finalStatus + " for transaction: " + paymentLog.getTxn_ref());
            if ("SUCCESS".equals(finalStatus))
            {
                // Payment successful - confirmed by status check API
                paymentLog.setPaymentStatus(0); // APPROVED/SUCCESS (correct value)
                paymentLog.setPaymentGatewayMessage("Payment completed successfully after status check");
                
                // Process the successful payment using the status check response
                try
                {
                    // Build response params from status check response
                    Map<String, String> statusResponseParams = new HashMap<>();
                    if (statusResponse != null)
                    {
                        String statusResponseBody = statusResponse.getString("responseBody");
                        if (StringUtils.isNotEmpty(statusResponseBody))
                        {
                            JSONObject statusJson = JSONFactoryUtil.createJSONObject(statusResponseBody);
                            Iterator<String> keys = statusJson.keys();
                            while (keys.hasNext())
                            {
                                String key = keys.next();
                                statusResponseParams.put(key, statusJson.getString(key));
                            }
                        }
                        // Use HTTP response code from status check, not from payment initiation
                        statusResponseParams.put("httpResponseCode", String.valueOf(statusResponse.getInt("statusCode")));
                    }
                    
                    // Get request parameters
                    Map<String, String> requestMap = new HashMap<>();
                    List<WebPaymentRequestParams> requestParams = WebPaymentRequestParamsLocalServiceUtil.findByPaymentLogIndex(paymentLog.getPaymentLogIndex());
                    for (WebPaymentRequestParams param : requestParams)
                    {
                        requestMap.put(param.getParameterName(), param.getParameterValue());
                    }
                    
                    // Process the payment response with status check results
                    PaymentGatewayUtil.getInstance().processResponse(gatewayConfig, statusResponseParams, subscriber, subscriberDetail, paymentLog, requestMap);
                    
                    // Update subscriber payment status if needed
                    if (subscriber != null && subscriber.getState().equals(SubscriberState.PAYMENTPENDING) && subscriber.getUserPaymentBalance() >= 0)
                    {
                        subscriber.updatePaymentStatus();
                        SubscriberLocalServiceUtil.updateSubscriber(subscriber);
                    }
                    
                    // Execute post-payment operations if configured
                    String postPaymentOp = gatewayConfig.getHostedPostPaymentOperation();
                    if (StringUtils.isNotEmpty(postPaymentOp))
                    {
                        logger_.info("Executing post-payment operation: " + postPaymentOp);
                        // This will be handled by PaymentGatewayUtil.processResponse
                    }
                    
                    // Set success notifications
                    PaymentGatewayUtil.getInstance().setNotifications(gatewayConfig.getPaymentSuccessNotifications(), paymentLog, subscriber);
                }
                catch (Exception e)
                {
                    logger_.error("Error processing successful payment response", e);
                }
            }
            else if ("FAILED".equals(finalStatus))
            {
                // Payment failed
                paymentLog.setPaymentStatus(2); // FAILED (correct value)
                paymentLog.setPaymentGatewayMessage("Payment failed after status check");
                paymentLog.setFailureReason("Payment was rejected or failed at gateway");
                // Set failure notifications
                PaymentGatewayUtil.getInstance().setNotifications(gatewayConfig.getPaymentFailedNotifications(), paymentLog, subscriber);
            }
            else
            {
                // Still pending after max retries - mark as FAILED
                paymentLog.setPaymentStatus(2); // FAILED (correct value)
                paymentLog.setPaymentGatewayMessage("Payment failed - status check timeout after maximum retries");
                paymentLog.setFailureReason("Maximum status check retries exceeded - payment status could not be confirmed");
                // Set failure notifications
                PaymentGatewayUtil.getInstance().setNotifications(gatewayConfig.getPaymentFailedNotifications(), paymentLog, subscriber);
            }
            // Update payment log
            WebPaymentLogsLocalServiceUtil.updateWebPaymentLogs(paymentLog);
            // Update response
            response.setValue("finalPaymentStatus", finalStatus);
            response.setValue("paymentLogIndex", String.valueOf(paymentLog.getPaymentLogIndex()));
        }
        catch (Exception e)
        {
            logger_.error("Error processing final payment status", e);
        }
    }


    /**
     * Gets authentication token for status check API calls
     * First tries to retrieve saved token, then regenerates if needed
     */
    private String getAuthenticationToken(PaymentGatewayConfig gatewayConfig, WebPaymentLogs paymentLog)
    {
        try
        {
            // First try to get saved token from payment response params
            DynamicQuery dynamicQuery = WebPaymentResponseParamsLocalServiceUtil.dynamicQuery();
            dynamicQuery.add(RestrictionsFactoryUtil.eq("paymentLogIndex", paymentLog.getPaymentLogIndex()));
            dynamicQuery.add(RestrictionsFactoryUtil.eq("parameterName", "access_token"));
            List<WebPaymentResponseParams> tokenParams = WebPaymentResponseParamsLocalServiceUtil.dynamicQuery(dynamicQuery);
            
            if (!tokenParams.isEmpty())
            {
                String savedToken = tokenParams.get(0).getParameterValue();
                // Check if we have a timestamp saved for the token
                DynamicQuery timestampQuery = WebPaymentResponseParamsLocalServiceUtil.dynamicQuery();
                timestampQuery.add(RestrictionsFactoryUtil.eq("paymentLogIndex", paymentLog.getPaymentLogIndex()));
                timestampQuery.add(RestrictionsFactoryUtil.eq("parameterName", "access_token_timestamp"));
                List<WebPaymentResponseParams> timestampParams = WebPaymentResponseParamsLocalServiceUtil.dynamicQuery(timestampQuery);
                
                if (!timestampParams.isEmpty())
                {
                    try
                    {
                        long tokenTimestamp = Long.parseLong(timestampParams.get(0).getParameterValue());
                        long currentTime = System.currentTimeMillis();
                        long timeDiff = (currentTime - tokenTimestamp) / 1000; // Convert to seconds
                        
                        // Get token expiry time from configuration
                        List<PaymentGatewayParameters> params = PaymentGatewayParametersLocalServiceUtil.getPaymentGatewayParameterses(0, Integer.MAX_VALUE);
                        String tokenExpiryStr = findParameterValue(params, gatewayConfig.getGatewayIndex(), "TOKEN_EXPIRY_SECONDS");
                        int tokenExpirySeconds = 290; // Default 4 minutes 50 seconds
                        if (StringUtils.isNotEmpty(tokenExpiryStr))
                        {
                            try
                            {
                                tokenExpirySeconds = Integer.parseInt(tokenExpiryStr);
                            }
                            catch (NumberFormatException e)
                            {
                                logger_.warn("Invalid TOKEN_EXPIRY_SECONDS value: " + tokenExpiryStr);
                            }
                        }
                        
                        if (timeDiff < tokenExpirySeconds)
                        {
                            logger_.info("Using saved authentication token for status check");
                            return savedToken;
                        }
                        else
                        {
                            logger_.info("Saved token expired, regenerating new token");
                        }
                    }
                    catch (NumberFormatException e)
                    {
                        logger_.warn("Invalid token timestamp, regenerating token");
                    }
                }
                else
                {
                    // No timestamp found, assume token is fresh if payment is recent
                    Date paymentDate = paymentLog.getLastProcessingDate();
                    if (paymentDate != null)
                    {
                        long timeDiff = (System.currentTimeMillis() - paymentDate.getTime()) / 1000;
                        // Use same token expiry configuration
                        List<PaymentGatewayParameters> params2 = PaymentGatewayParametersLocalServiceUtil.getPaymentGatewayParameterses(0, Integer.MAX_VALUE);
                        String tokenExpiryStr2 = findParameterValue(params2, gatewayConfig.getGatewayIndex(), "TOKEN_EXPIRY_SECONDS");
                        int tokenExpirySeconds2 = 290;
                        if (StringUtils.isNotEmpty(tokenExpiryStr2))
                        {
                            try
                            {
                                tokenExpirySeconds2 = Integer.parseInt(tokenExpiryStr2);
                            }
                            catch (NumberFormatException e)
                            {
                                // Use default
                            }
                        }
                        if (timeDiff < tokenExpirySeconds2)
                        {
                            logger_.info("Using saved authentication token based on payment time");
                            return savedToken;
                        }
                    }
                }
            }
            
            // If no saved token or expired, generate new one
            return regenerateToken(gatewayConfig, paymentLog);
        }
        catch (Exception e)
        {
            logger_.error("Error getting authentication token for status check", e);
            return null;
        }
    }


    /**
     * Regenerates authentication token for status check
     */
    private String regenerateToken(PaymentGatewayConfig gatewayConfig, WebPaymentLogs paymentLog)
    {
        try
        {
            // Get token endpoint from parameters
            List<PaymentGatewayParameters> parameters = PaymentGatewayParametersLocalServiceUtil.getPaymentGatewayParameterses(0, Integer.MAX_VALUE);
            String tokenEndpoint = findParameterValue(parameters, gatewayConfig.getGatewayIndex(), "TOKEN_ENDPOINT");
            if (StringUtils.isEmpty(tokenEndpoint))
            {
                tokenEndpoint = "token"; // Default fallback
            }
            
            String url = gatewayConfig.getGatewayURL() + tokenEndpoint;
            
            // Get client credentials
            String clientId = gatewayConfig.getClientId();
            String secretKey = gatewayConfig.getSecretkey();
            
            if (StringUtils.isEmpty(clientId) || StringUtils.isEmpty(secretKey))
            {
                logger_.error("Gateway configuration incomplete: clientId or secretKey missing");
                return null;
            }
            
            // Prepare headers for token request - get header names from configuration
            Map<String, String> headers = new HashMap<>();
            List<PaymentGatewayParameters> params = PaymentGatewayParametersLocalServiceUtil.getPaymentGatewayParameterses(0, Integer.MAX_VALUE);
            
            String clientIdHeader = findParameterValue(params, gatewayConfig.getGatewayIndex(), "CLIENT_ID_HEADER");
            if (StringUtils.isEmpty(clientIdHeader))
            {
                clientIdHeader = "user-key-api"; // Default for Wortispay
            }
            
            String secretKeyHeader = findParameterValue(params, gatewayConfig.getGatewayIndex(), "SECRET_KEY_HEADER");
            if (StringUtils.isEmpty(secretKeyHeader))
            {
                secretKeyHeader = "user-numc-key"; // Default for Wortispay
            }
            
            headers.put(clientIdHeader, clientId);
            headers.put(secretKeyHeader, secretKey);
            
            // Empty body for Wortispay token request
            String requestBody = "";
            
            logger_.info("Regenerating token from: " + url);
            JSONObject response = RestHttpClient.invokeRestAPI(url, requestBody, "POST", headers);
            
            int statusCode = response.getInt("statusCode");
            String responseBody = response.getString("responseBody");
            
            if (statusCode == 200 || statusCode == 201)
            {
                JSONObject jsonResponse = JSONFactoryUtil.createJSONObject(responseBody);
                
                // Get token field name from configuration
                String tokenFieldName = findParameterValue(parameters, gatewayConfig.getGatewayIndex(), "TOKEN_RESPONSE_FIELD");
                String accessToken = null;
                
                if (StringUtils.isNotEmpty(tokenFieldName))
                {
                    accessToken = jsonResponse.getString(tokenFieldName);
                }
                
                // Fallback to common field names if not configured or empty
                if (StringUtils.isEmpty(accessToken))
                {
                    accessToken = jsonResponse.getString("access_token");
                }
                if (StringUtils.isEmpty(accessToken))
                {
                    accessToken = jsonResponse.getString("token");
                }
                if (StringUtils.isEmpty(accessToken))
                {
                    accessToken = jsonResponse.getString("accessToken");
                }
                
                if (StringUtils.isNotEmpty(accessToken))
                {
                    // Save the new token and timestamp in response params for future use
                    saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), "access_token", accessToken);
                    saveResponseParam(paymentLog.getPaymentLogIndex(), paymentLog.getCompanyId(), "access_token_timestamp", String.valueOf(System.currentTimeMillis()));
                    logger_.info("Token regenerated successfully");
                    return accessToken;
                }
            }
            
            logger_.error("Failed to regenerate token. Status: " + statusCode + ", Response: " + responseBody);
            return null;
        }
        catch (Exception e)
        {
            logger_.error("Error regenerating token", e);
            return null;
        }
    }
}