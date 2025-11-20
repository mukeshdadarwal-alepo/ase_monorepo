/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pg.processors;

import com.alepo.se.administrator.utils.RestHttpClient;
import com.alepo.se.crm.pg.errorcodes.PaymentGatewayCodes;
import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.pg.model.PaymentGatewayParameters;
import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.pg.model.WebPaymentResponseParams;
import com.alepo.se.crm.pg.response.S2STransactionResponse;
import com.alepo.se.crm.pg.service.WebPaymentLogsLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentResponseParamsLocalServiceUtil;
import com.alepo.se.crm.pg.util.PaymentGatewayUtil;
import com.alepo.se.crm.pg.util.WalletGatewayParameterUtil;
import com.alepo.se.crm.pg.util.WalletPaymentPersistenceUtil;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang.StringUtils;


/**
 * Handles wallet payment status determination and polling logic that can be reused across
 * processors.
 *
 * This helper centralizes the retry based status polling flow so that wallet payment
 * initiation, callback handlers, or any other API can reuse the same rules for evaluating
 * transaction state, updating payment logs, and notifying downstream systems.
 *
 * All methods are static to keep usage simple from existing processors.
 *
 * @author Alepo
 */
public final class WalletPaymentStatusHandler
{

    private static final Log logger = LogFactoryUtil.getLog(WalletPaymentStatusHandler.class);
    private static final ExecutorService STATUS_CHECK_EXECUTOR = Executors.newCachedThreadPool(new ThreadFactory()
    {

        private final ThreadFactory defaultFactory = Executors.defaultThreadFactory();


        @Override
        public Thread newThread(Runnable runnable)
        {
            Thread thread = defaultFactory.newThread(runnable);
            thread.setName("WalletStatusCheck-" + thread.getId());
            thread.setDaemon(true);
            return thread;
        }
    });
    private static final int DEFAULT_POLLING_INTERVAL_SECONDS = 30;
    private static final int DEFAULT_TOKEN_EXPIRY_SECONDS = 290;
    private static final int HTTP_STATUS_OK = 200;
    private static final int HTTP_STATUS_CREATED = 201;
    private static final int MAX_RESPONSE_BODY_LENGTH = 4000;
    private static final long MILLIS_TO_SECONDS = 1000;


    private WalletPaymentStatusHandler()
    {
        // Utility class
    }


    /**
     * Determines the initial payment status from the response body using configured
     * mappings.
     */
    public static String determineInitialPaymentStatus(JSONObject responseBody, PaymentGatewayConfig gatewayConfig)
    {
        try
        {
            String statusField = gatewayConfig.getResponseStatusKey();
            if (StringUtils.isEmpty(statusField))
            {
                statusField = "status";
            }
            String statusValue = "";
            if (responseBody.has(statusField))
            {
                statusValue = responseBody.getString(statusField);
            }
            else if (responseBody.has("msg"))
            {
                statusValue = responseBody.getString("msg");
            }
            else if (responseBody.has("status"))
            {
                statusValue = responseBody.getString("status");
            }
            else if (responseBody.has("httpResponseCode"))
            {
                statusValue = responseBody.getString("httpResponseCode");
            }
            return mapStatusToInternal(statusValue, gatewayConfig);
        }
        catch (Exception e)
        {
            logger.error("Error determining initial payment status", e);
            return S2STransactionResponse.PAYMENT_STATUS.NOTPROCESSED.name();
        }
    }


    /**
     * Performs status check with retry logic based on gateway configuration.
     */
    public static void performStatusCheckWithRetry(PaymentGatewayConfig gatewayConfig, WebPaymentLogs paymentLog, Subscriber subscriber,
            SubscriberDetail subscriberDetail, String transactionId)
    {
        try
        {
            if (StringUtils.isEmpty(transactionId))
            {
                logger.warn("Cannot perform status check because transactionId is empty for payment log: " + paymentLog.getPaymentLogIndex());
                return;
            }
            int maxRetries = GetterUtil.getInteger(gatewayConfig.getNumberOfRetries(), 0);
            List<PaymentGatewayParameters> gatewayParameters = WalletGatewayParameterUtil.getParameters(gatewayConfig.getGatewayIndex());
            int pollingInterval = DEFAULT_POLLING_INTERVAL_SECONDS;
            String intervalStr = WalletGatewayParameterUtil.getParameterValue(gatewayParameters, "status_check_interval");
            if (StringUtils.isNotEmpty(intervalStr))
            {
                try
                {
                    pollingInterval = Integer.parseInt(intervalStr);
                }
                catch (NumberFormatException e)
                {
                    logger.warn("Invalid status_check_interval value: " + intervalStr + ", using default " + DEFAULT_POLLING_INTERVAL_SECONDS + " seconds");
                }
            }
            logger.info("Starting status check for transaction: " + transactionId + " with max retries: " + maxRetries + ", interval: "
                    + pollingInterval + "s");
            int retryCount = 0;
            String finalStatus = S2STransactionResponse.PAYMENT_STATUS.PENDING.name();
            JSONObject statusResponse = null;
            if (pollingInterval > 0)
            {
                logger.info("Waiting " + pollingInterval + " seconds before first status check attempt.");
                try
                {
                    TimeUnit.SECONDS.sleep(pollingInterval);
                }
                catch (InterruptedException ie)
                {
                    Thread.currentThread().interrupt();
                    logger.warn("Initial wait before status check was interrupted", ie);
                }
            }
            while (retryCount < maxRetries && S2STransactionResponse.PAYMENT_STATUS.PENDING.name().equalsIgnoreCase(finalStatus))
            {
                try
                {
                    if (retryCount > 0 && pollingInterval > 0)
                    {
                        logger.info("Waiting " + pollingInterval + " seconds before retry " + retryCount + " of " + maxRetries);
                        TimeUnit.SECONDS.sleep(pollingInterval);
                    }
                    statusResponse = performSingleStatusCheck(gatewayConfig, transactionId, paymentLog, gatewayParameters);
                    finalStatus = determinePaymentStatusFromResponse(statusResponse, gatewayConfig, gatewayParameters, paymentLog);
                    logger.info("Status check attempt " + (retryCount + 1) + " returned status: " + finalStatus);
                    paymentLog.setRetryCount(retryCount + 1);
                    paymentLog.setLastProcessingDate(new Date());
                    WebPaymentLogsLocalServiceUtil.updateWebPaymentLogs(paymentLog);
                    retryCount++;
                }
                catch (Exception e)
                {
                    logger.error("Error during status check attempt " + (retryCount + 1), e);
                    retryCount++;
                    if (retryCount >= maxRetries)
                    {
                        finalStatus = S2STransactionResponse.PAYMENT_STATUS.FAILED.name();
                        break;
                    }
                }
            }
            processFinalPaymentStatus(finalStatus, statusResponse, paymentLog, subscriber, subscriberDetail, gatewayConfig);
        }
        catch (Exception e)
        {
            logger.error("Error in status check retry logic", e);
            paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.FAILED.getValue());
            paymentLog.setFailureReason("Status check failed: " + e.getMessage());
            try
            {
                WebPaymentLogsLocalServiceUtil.updateWebPaymentLogs(paymentLog);
            }
            catch (Exception ex)
            {
                logger.error("Error updating payment log", ex);
            }
        }
    }


    public static JSONObject performSingleStatusCheck(PaymentGatewayConfig gatewayConfig, String transactionId, WebPaymentLogs paymentLog,
            List<PaymentGatewayParameters> gatewayParameters) throws Exception
    {
        String statusUrl = gatewayConfig.getRetryQueryURL();
        if (StringUtils.isEmpty(statusUrl))
        {
            throw new Exception("Status check URL not configured");
        }
        statusUrl = statusUrl.replace("{transactionId}", transactionId);
        statusUrl = statusUrl.replace("{txnId}", transactionId);
        statusUrl = statusUrl.replace("[transactionId]", transactionId);
        String method = gatewayConfig.getRetryRequestType();
        if (StringUtils.isEmpty(method))
        {
            method = "POST";
        }
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        String token = getAuthenticationToken(gatewayConfig, paymentLog, gatewayParameters);
        if (StringUtils.isNotEmpty(token))
        {
            String tokenHeaderName = WalletGatewayParameterUtil.getParameterValue(gatewayParameters, "TOKEN_HEADER_NAME", "x-access-tokens");
            headers.put(tokenHeaderName, token);
        }
        else
        {
            logger.warn("No authentication token available for status check, attempting without authentication");
        }
        logger.info("Calling status check API: " + statusUrl + " with method: " + method);
        JSONObject response;
        if ("POST".equalsIgnoreCase(method))
        {
            String statusCheckFieldName = WalletGatewayParameterUtil.getParameterValue(gatewayParameters, "STATUS_CHECK_REQUEST_FIELD",
                    "code_paiement");
            JSONObject requestBody = JSONFactoryUtil.createJSONObject();
            requestBody.put(statusCheckFieldName, transactionId);
            logger.info("Status check request body: " + requestBody);
            response = RestHttpClient.invokeRestAPI(statusUrl, requestBody.toString(), "POST", headers);
        }
        else
        {
            response = RestHttpClient.invokeRestAPI(statusUrl, null, "GET", headers);
        }
        logger.debug("Status check response: " + response.toString());
        saveStatusCheckResponse(paymentLog, response);
        return response;
    }


    private static String determinePaymentStatusFromResponse(JSONObject response, PaymentGatewayConfig gatewayConfig,
            List<PaymentGatewayParameters> gatewayParameters, WebPaymentLogs paymentLog)
    {
        try
        {
            int statusCode = response.getInt("statusCode");
            String responseBody = response.getString("responseBody");
            if (statusCode != HTTP_STATUS_OK)
            {
                logger.warn("Status check returned non-200 code: " + statusCode);
                return S2STransactionResponse.PAYMENT_STATUS.PENDING.name();
            }
            logger.debug("status check response body: " + responseBody);
            JSONObject jsonResponse = JSONFactoryUtil.createJSONObject(responseBody);
            String statusField = WalletGatewayParameterUtil.getParameterValue(gatewayParameters, "STATUS_FIELD", "status");
            String statusValue = extractStatusValue(jsonResponse, statusField);
            if (StringUtils.isEmpty(statusValue) && jsonResponse.has("data"))
            {
                Object dataObject = jsonResponse.get("data");
                logger.info("data object: " + dataObject);
                if (dataObject instanceof JSONObject)
                {
                    JSONObject dataJson = (JSONObject) dataObject;
                    statusValue = extractStatusValue(dataJson, statusField);
                    paymentLog.setPaymentGatewayCode(statusValue);
                    if (statusValue.equalsIgnoreCase(String.valueOf(HTTP_STATUS_OK)))
                    {
                        return PaymentGatewayCodes.PAYMENT_STATUS_SUCCESS;
                    }
                    else
                    {
                        statusValue = extractStatusValue(dataJson, "status");
                    }
                }
            }
            if (StringUtils.isEmpty(statusValue))
            {
                statusValue = extractStatusValue(jsonResponse, "msg");
            }
            return mapStatusToInternal(statusValue, gatewayConfig);
        }
        catch (Exception e)
        {
            logger.error("Error determining status from response", e);
            return S2STransactionResponse.PAYMENT_STATUS.PENDING.name();
        }
    }


    private static void saveStatusCheckResponse(WebPaymentLogs paymentLog, JSONObject response)
    {
        try
        {
            int statusCode = response.getInt("statusCode");
            String responseBody = response.getString("responseBody");
            if (responseBody != null && responseBody.length() > MAX_RESPONSE_BODY_LENGTH)
            {
                responseBody = responseBody.substring(0, MAX_RESPONSE_BODY_LENGTH - 3) + "...";
            }
            WalletPaymentPersistenceUtil.saveResponseParam(paymentLog, "retry_attempt_" + paymentLog.getRetryCount() + "_response", responseBody);
            WalletPaymentPersistenceUtil.saveResponseParam(paymentLog, "retry_attempt_" + paymentLog.getRetryCount() + "_timestamp",
                    String.valueOf(System.currentTimeMillis()));
        }
        catch (Exception e)
        {
            logger.error("Error saving status check response", e);
        }
    }


    public static void processFinalPaymentStatus(String finalStatus, JSONObject statusResponse, WebPaymentLogs paymentLog, Subscriber subscriber,
            SubscriberDetail subscriberDetail, PaymentGatewayConfig gatewayConfig)
    {
        try
        {
            logger.info("Processing final payment status: " + finalStatus + " for transaction: " + paymentLog.getTxn_ref());
            if (PaymentGatewayCodes.PAYMENT_STATUS_SUCCESS.equals(finalStatus))
            {
                paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.APPROVED.getValue());
                paymentLog.setPaymentGatewayMessage(PaymentGatewayUtil.getMessage("wallet-payment-status-success"));
                try
                {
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
                        statusResponseParams.put("httpResponseCode", finalStatus);
                    }
                    Map<String, String> requestMap = WalletPaymentPersistenceUtil.loadRequestParameters(paymentLog.getPaymentLogIndex());
                    PaymentGatewayUtil.getInstance().processResponse(gatewayConfig, statusResponseParams, subscriber, subscriberDetail, paymentLog,
                            requestMap);
                    if (subscriber != null && subscriber.getState().equals(SubscriberState.PAYMENTPENDING) && subscriber.getUserPaymentBalance() >= 0)
                    {
                        subscriber.updatePaymentStatus();
                        SubscriberLocalServiceUtil.updateSubscriber(subscriber);
                    }
                    PaymentGatewayUtil.getInstance().setNotifications(gatewayConfig.getPaymentSuccessNotifications(), paymentLog, subscriber);
                }
                catch (Exception e)
                {
                    logger.error("Error processing successful payment response", e);
                }
            }
            else if (S2STransactionResponse.PAYMENT_STATUS.FAILED.name().equalsIgnoreCase(finalStatus))
            {
                paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.FAILED.getValue());
                paymentLog.setPaymentGatewayMessage(PaymentGatewayUtil.getMessage("wallet-payment-status-failure"));
                paymentLog.setFailureReason(PaymentGatewayUtil.getMessage("wallet-payment-status-failure-reason"));
                PaymentGatewayUtil.getInstance().setNotifications(gatewayConfig.getPaymentFailedNotifications(), paymentLog, subscriber);
            }
            else
            {
                paymentLog.setPaymentStatus(S2STransactionResponse.PAYMENT_STATUS.FAILED.getValue());
                paymentLog.setPaymentGatewayMessage(PaymentGatewayUtil.getMessage("wallet-payment-status-timeout"));
                paymentLog.setFailureReason(PaymentGatewayUtil.getMessage("wallet-payment-status-timeout-reason"));
                PaymentGatewayUtil.getInstance().setNotifications(gatewayConfig.getPaymentFailedNotifications(), paymentLog, subscriber);
            }
            WebPaymentLogsLocalServiceUtil.updateWebPaymentLogs(paymentLog);
        }
        catch (Exception e)
        {
            logger.error("Error processing final payment status", e);
        }
    }


    private static String getAuthenticationToken(PaymentGatewayConfig gatewayConfig, WebPaymentLogs paymentLog,
            List<PaymentGatewayParameters> gatewayParameters)
    {
        try
        {
            DynamicQuery dynamicQuery = WebPaymentResponseParamsLocalServiceUtil.dynamicQuery();
            dynamicQuery.add(RestrictionsFactoryUtil.eq("paymentLogIndex", paymentLog.getPaymentLogIndex()));
            dynamicQuery.add(RestrictionsFactoryUtil.eq("parameterName", "access_token"));
            List<WebPaymentResponseParams> tokenParams = WebPaymentResponseParamsLocalServiceUtil.dynamicQuery(dynamicQuery);
            if (!tokenParams.isEmpty())
            {
                String savedToken = tokenParams.get(0).getParameterValue();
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
                        long timeDiff = (currentTime - tokenTimestamp) / MILLIS_TO_SECONDS;
                        String tokenExpiryStr = WalletGatewayParameterUtil.getParameterValue(gatewayParameters, "TOKEN_EXPIRY_SECONDS");
                        int tokenExpirySeconds = DEFAULT_TOKEN_EXPIRY_SECONDS;
                        if (StringUtils.isNotEmpty(tokenExpiryStr))
                        {
                            try
                            {
                                tokenExpirySeconds = Integer.parseInt(tokenExpiryStr);
                            }
                            catch (NumberFormatException e)
                            {
                                logger.warn("Invalid TOKEN_EXPIRY_SECONDS value: " + tokenExpiryStr);
                            }
                        }
                        if (timeDiff < tokenExpirySeconds)
                        {
                            logger.debug("Using saved authentication token for status check");
                            return savedToken;
                        }
                        logger.debug("Saved token expired, regenerating new token");
                    }
                    catch (NumberFormatException e)
                    {
                        logger.warn("Invalid token timestamp, regenerating token");
                    }
                }
                else
                {
                    Date paymentDate = paymentLog.getLastProcessingDate();
                    if (paymentDate != null)
                    {
                        long timeDiff = (System.currentTimeMillis() - paymentDate.getTime()) / MILLIS_TO_SECONDS;
                        String tokenExpiryStr2 = WalletGatewayParameterUtil.getParameterValue(gatewayParameters, "TOKEN_EXPIRY_SECONDS");
                        int tokenExpirySeconds2 = DEFAULT_TOKEN_EXPIRY_SECONDS;
                        if (StringUtils.isNotEmpty(tokenExpiryStr2))
                        {
                            try
                            {
                                tokenExpirySeconds2 = Integer.parseInt(tokenExpiryStr2);
                            }
                            catch (NumberFormatException e)
                            {
                                logger.warn("Invalid TOKEN_EXPIRY_SECONDS value while using payment time fallback: " + tokenExpiryStr2);
                            }
                        }
                        if (timeDiff < tokenExpirySeconds2)
                        {
                            logger.debug("Using saved authentication token based on payment time");
                            return savedToken;
                        }
                    }
                }
            }
            return regenerateToken(gatewayConfig, paymentLog, gatewayParameters);
        }
        catch (Exception e)
        {
            logger.error("Error getting authentication token for status check", e);
            return null;
        }
    }


    private static String regenerateToken(PaymentGatewayConfig gatewayConfig, WebPaymentLogs paymentLog,
            List<PaymentGatewayParameters> gatewayParameters)
    {
        try
        {
            String tokenEndpoint = WalletGatewayParameterUtil.getParameterValue(gatewayParameters, "token_endpoint", "token");
            String url = gatewayConfig.getGatewayURL() + tokenEndpoint;
            String clientId = gatewayConfig.getClientId();
            String secretKey = gatewayConfig.getSecretkey();
            Map<String, String> headers = new HashMap<>();
            String clientIdHeader = WalletGatewayParameterUtil.getParameterValue(gatewayParameters, "CLIENT_ID_HEADER");
            if (StringUtils.isNotEmpty(clientIdHeader))
            {
                headers.put(clientIdHeader, clientId);
            }
            String secretKeyHeader = WalletGatewayParameterUtil.getParameterValue(gatewayParameters, "SECRET_KEY_HEADER");
            if (StringUtils.isNotEmpty(secretKeyHeader))
            {
                headers.put(secretKeyHeader, secretKey);
            }
            for (PaymentGatewayParameters headerParam : gatewayParameters)
            {
                String parameterName = headerParam.getParameterName();
                if (StringUtils.endsWithIgnoreCase(parameterName, "_HEADER") && !StringUtils.equalsIgnoreCase(parameterName, "CLIENT_ID_HEADER")
                        && !StringUtils.equalsIgnoreCase(parameterName, "SECRET_KEY_HEADER"))
                {
                    String headerName = parameterName.substring(0, parameterName.length() - "_HEADER".length());
                    String headerValue = headerParam.getParameterValue();
                    if (StringUtils.isNotEmpty(headerName) && StringUtils.isNotEmpty(headerValue))
                    {
                        headers.put(headerName, headerValue);
                    }
                }
            }
            logger.debug("Regenerating token from: " + url);
            JSONObject response = RestHttpClient.invokeRestAPI(url, StringPoolExt.BLANK, "POST", headers);
            int statusCode = response.getInt("statusCode");
            String responseBody = response.getString("responseBody");
            if (statusCode == HTTP_STATUS_OK || statusCode == HTTP_STATUS_CREATED)
            {
                JSONObject jsonResponse = JSONFactoryUtil.createJSONObject(responseBody);
                String tokenFieldName = WalletGatewayParameterUtil.getParameterValue(gatewayParameters, "TOKEN_RESPONSE_FIELD");
                String accessToken = null;
                if (StringUtils.isNotEmpty(tokenFieldName))
                {
                    accessToken = jsonResponse.getString(tokenFieldName);
                }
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
                    WalletPaymentPersistenceUtil.saveResponseParam(paymentLog, "access_token", accessToken);
                    WalletPaymentPersistenceUtil.saveResponseParam(paymentLog, "access_token_timestamp", String.valueOf(System.currentTimeMillis()));
                    logger.debug("Token regenerated successfully");
                    return accessToken;
                }
            }
            logger.error("Failed to regenerate token. Status: " + statusCode + ", Response: " + responseBody);
            return null;
        }
        catch (Exception e)
        {
            logger.error("Error regenerating token", e);
            return null;
        }
    }


    private static String mapStatusToInternal(String externalStatus, PaymentGatewayConfig gatewayConfig)
    {
        if (StringUtils.isEmpty(externalStatus))
        {
            return S2STransactionResponse.PAYMENT_STATUS.NOTPROCESSED.name();
        }
        String upperStatus = externalStatus.toUpperCase().trim();
        String successCodes = gatewayConfig.getResponseSuccessCodes();
        String pendingCodes = gatewayConfig.getResponsePendingCodes();
        String failedCodes = gatewayConfig.getResponseCancelCodes();
        if (StringUtils.isNotEmpty(successCodes) && isStatusInList(upperStatus, successCodes))
        {
            return PaymentGatewayCodes.PAYMENT_STATUS_SUCCESS;
        }
        if (StringUtils.isNotEmpty(pendingCodes) && isStatusInList(upperStatus, pendingCodes))
        {
            return S2STransactionResponse.PAYMENT_STATUS.PENDING.name();
        }
        if (StringUtils.isNotEmpty(failedCodes) && isStatusInList(upperStatus, failedCodes))
        {
            return S2STransactionResponse.PAYMENT_STATUS.FAILED.name();
        }
        return S2STransactionResponse.PAYMENT_STATUS.PENDING.name();
    }


    private static boolean isStatusInList(String status, String codeList)
    {
        if (StringUtils.isEmpty(codeList))
        {
            return false;
        }
        String[] codes = codeList.split(StringPoolExt.COMMA);
        for (String code : codes)
        {
            if (status.equalsIgnoreCase(code.trim()))
            {
                return true;
            }
        }
        return false;
    }


    private static String extractStatusValue(JSONObject jsonObject, String fieldName)
    {
        if (jsonObject == null || StringUtils.isEmpty(fieldName))
        {
            return StringPoolExt.BLANK;
        }
        if (!jsonObject.has(fieldName))
        {
            return StringPoolExt.BLANK;
        }
        Object value = jsonObject.get(fieldName);
        if (value == null)
        {
            return StringPoolExt.BLANK;
        }
        return String.valueOf(value);
    }


    /**
     * Schedules the status check execution on a background executor so the caller can
     * return immediately.
     */
    public static void scheduleStatusCheck(PaymentGatewayConfig gatewayConfig, String transactionId, WebPaymentLogs paymentLog, Subscriber subscriber,
            SubscriberDetail subscriberDetail)
    {
        long companyId = paymentLog.getCompanyId();
        String logTransactionId = paymentLog.getTxn_ref();
        CompletableFuture.runAsync(() -> {
            long previousCompanyId = CompanyThreadLocal.getCompanyId();
            try
            {
                CompanyThreadLocal.setCompanyId(companyId);
                performStatusCheckWithRetry(gatewayConfig, paymentLog, subscriber, subscriberDetail, logTransactionId);
            }
            finally
            {
                CompanyThreadLocal.setCompanyId(previousCompanyId);
            }
        }, STATUS_CHECK_EXECUTOR).exceptionally(throwable -> {
            logger.error("Asynchronous status check failed for transaction: " + logTransactionId, throwable);
            return null;
        });
    }
}
