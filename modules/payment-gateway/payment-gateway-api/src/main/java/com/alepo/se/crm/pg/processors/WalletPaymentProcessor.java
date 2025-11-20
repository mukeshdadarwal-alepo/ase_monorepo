/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pg.processors;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.utils.RestHttpClient;
import com.alepo.se.crm.pg.errorcodes.PaymentGatewayCodes;
import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.pg.model.PaymentGatewayParameters;
import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.pg.response.S2STransactionResponse;
import com.alepo.se.crm.pg.service.PaymentGatewayConfigLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentLogsLocalServiceUtil;
import com.alepo.se.crm.pg.util.PaymentGatewayUtil;
import com.alepo.se.crm.pg.util.WalletGatewayParameterUtil;
import com.alepo.se.crm.pg.util.WalletPaymentPersistenceUtil;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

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
            long companyId = GetterUtil.getLong(ctx.getKeyparamMap().get("companyId"));
            PaymentGatewayConfig gatewayConfig = null;
            try
            {
                gatewayConfig = PaymentGatewayConfigLocalServiceUtil.findByName(gatewayIdentifier, companyId);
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
            // Validate gateway type is wallet
            if (gatewayConfig.getGatewayType() != PaymentGatewayCodes.GATEWAY_TYPE_WALLET)
            {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_GATEWAY_CONFIG_INCOMPLETE);
                return response;
            }
            List<PaymentGatewayParameters> gatewayParameters = WalletGatewayParameterUtil.getParameters(gatewayConfig.getGatewayIndex());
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
                logger_.debug("Creating payment log with params: " + paymentLogParams);
                paymentLog = PaymentGatewayUtil.getInstance().createPaymentLog(paymentLogParams);
                // Update with our transaction reference
                paymentLog.setTxn_ref(txnRef);
                paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.NOTPROCESSED.getValue()); // NOTPROCESSED - same as hosted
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
            JSONObject paymentResponse = initiatePayment(gatewayConfig, gatewayParameters, subscriber, subscriberDetail, mobileNumber, amount, txnRef,
                    companyId, token, paymentLog);
            // Save response parameters for audit trail
            WalletPaymentPersistenceUtil.saveResponseDetails(paymentLog, paymentResponse);
            // Extract transaction ID for status checking
            String transactionId = paymentLog.getTxn_ref();
            response.setValue("httpResponseCode", paymentResponse.getString("httpResponseCode"));
            response.setValue("transactionId", transactionId);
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
            logger_.debug("response.getKeyparamMap() Map : " + response.getKeyparamMap());
            // gatewayConfig.setResponseStatusKey(httpCode);
            Map<String, String> requestMap = WalletPaymentPersistenceUtil.loadRequestParameters(paymentLog.getPaymentLogIndex());
            logger_.debug("response.getKeyparamMap() Map : " + response.getKeyparamMap());
            final Map<String, String> responseParams = PaymentGatewayUtil.getInstance().fetchContextParams(response.getKeyparamMap());
            logger_.debug("responseParams Map : " + responseParams);
            // Check if retry processing is enabled and we have a transaction ID for
            // status checking
            boolean shouldCheckStatus = false;
            String initialStatus = PaymentGatewayCodes.PAYMENT_STATUS_UNKNOWN;
            if (gatewayConfig.isRetryProcessingEnabled() && StringUtils.isNotEmpty(transactionId))
            {
                // Check initial payment status to determine if we need to poll
                initialStatus = WalletPaymentStatusHandler.determineInitialPaymentStatus(responseBodyJson, gatewayConfig);
                logger_.info("Initial payment status: " + initialStatus);
                // For wallet payments, always treat initial response as PENDING if status
                // check is enabled
                // The actual success/failure will be determined by the status check API
                if (S2STransactionResponse.PAYMENT_STATUS.PENDING.name().equalsIgnoreCase(initialStatus) || PaymentGatewayCodes.PAYMENT_STATUS_SUCCESS.equalsIgnoreCase(initialStatus))
                {
                    shouldCheckStatus = true;
                    // Always set as PENDING initially for wallet payments with status
                    // check
                    paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.PENDING.getValue()); // PENDING
                    paymentLog.setPaymentGatewayMessage("Payment initiated, awaiting confirmation");
                    // Update the payment log immediately with initial response
                    try
                    {
                        // Store the initial response parameters but don't process payment
                        // yet
                        // Save transaction ID as response parameter
                        WebPaymentLogsLocalServiceUtil.updateWebPaymentLogs(paymentLog);
                        logger_.info("Payment log updated with initial PENDING status");
                    }
                    catch (Exception e)
                    {
                        logger_.error("Error updating payment log with initial status", e);
                    }
                }
                else if (S2STransactionResponse.PAYMENT_STATUS.FAILED.name().equalsIgnoreCase(initialStatus))
                {
                    // Only if explicitly failed, don't check status
                    shouldCheckStatus = false;
                    paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.FAILED.getValue()); // FAILED
                    paymentLog.setPaymentGatewayMessage("Payment initiation failed");
                    WebPaymentLogsLocalServiceUtil.updateWebPaymentLogs(paymentLog);
                }
            }
            // If status checking is needed, perform retry logic
            if (shouldCheckStatus)
            {
                logger_.info("Payment is pending; scheduling asynchronous status check for transaction: " + transactionId);
                WalletPaymentStatusHandler.scheduleStatusCheck(gatewayConfig, transactionId, paymentLog, subscriber, subscriberDetail);
            }
            else if (!S2STransactionResponse.PAYMENT_STATUS.FAILED.name().equalsIgnoreCase(initialStatus))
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
    private JSONObject initiatePayment(PaymentGatewayConfig gatewayConfig, List<PaymentGatewayParameters> gatewayParameters, Subscriber subscriber,
            SubscriberDetail subscriberDetail, String mobileNumber, String amount, String txnRef, long companyId, String token,
            WebPaymentLogs paymentLog) throws Exception
    {
        String paymentEndpoint = WalletGatewayParameterUtil.getParameterValue(gatewayParameters, "payment_endpoint", "paiement/now");
        String url = gatewayConfig.getGatewayURL() + paymentEndpoint;
        // Build request body using configured parameters
        JSONObject requestBody = JSONFactoryUtil.createJSONObject();
        // Build a generic placeholder map that can be extended via configuration
        Map<String, String> placeholderValues = WalletGatewayParameterUtil.buildPlaceholderValues(subscriber, subscriberDetail, mobileNumber, amount,
                txnRef);
        // Process each configured parameter
        for (PaymentGatewayParameters param : gatewayParameters)
        {
            if (param.isRequestParam())
            {
                String paramName = param.getParameterName();
                String paramTemplateValue = param.getParameterValue();
                String resolvedValue = WalletGatewayParameterUtil.resolveTemplate(paramTemplateValue, placeholderValues, gatewayParameters,
                        gatewayConfig);
                requestBody.put(paramName, resolvedValue);
            }
        }
        // Add authentication header
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("x-access-tokens", token);
        // Save the actual request parameters being sent to gateway
        WalletPaymentPersistenceUtil.saveRequestDetails(paymentLog, requestBody, url, headers);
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
}