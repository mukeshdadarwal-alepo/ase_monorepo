/*
 * Alepo Copyright
 */
package com.alepo.se.crm.pg.processors;

import com.alepo.se.crm.pg.errorcodes.PaymentGatewayCodes;
import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.pg.model.WebPaymentLogs;
import com.alepo.se.crm.pg.service.PaymentGatewayConfigLocalServiceUtil;
import com.alepo.se.crm.pg.service.WebPaymentLogsLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;

/**
 * Generic Wallet Callback Processor for handling payment callbacks
 * 
 * @author Alepo
 */
@Component(service = RequestProcessorAbstract.class)
public class GenericWalletCallbackProcessor extends RequestProcessorAbstract {
    
    public GenericWalletCallbackProcessor() throws Exception {
        super(null, false);
    }
    
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx) {
        DelegateResponse response = new DelegateResponse();
        
        try {
            // Extract callback parameters - these will vary by wallet provider
            String transactionId = ctx.getStringValue("transaction_id");
            String status = ctx.getStringValue("status");
            String amount = ctx.getStringValue("amount");
            String currency = ctx.getStringValue("currency");
            String reference = ctx.getStringValue("reference");
            String mobileNumber = ctx.getStringValue("mobile_number");
            String signature = ctx.getStringValue("signature");
            String rawPayload = ctx.getStringValue("raw_payload");
            
            // Try alternative parameter names that might be used by different providers
            if (StringUtils.isEmpty(transactionId)) {
                transactionId = ctx.getStringValue("txn_ref");
            }
            if (StringUtils.isEmpty(transactionId)) {
                transactionId = ctx.getStringValue("code_paiement");
            }
            if (StringUtils.isEmpty(transactionId)) {
                transactionId = ctx.getStringValue("payment_id");
            }
            
            if (StringUtils.isEmpty(status)) {
                status = ctx.getStringValue("payment_status");
            }
            if (StringUtils.isEmpty(status)) {
                status = ctx.getStringValue("result");
            }
            
            if (StringUtils.isEmpty(amount)) {
                amount = ctx.getStringValue("montant");
            }
            
            if (StringUtils.isEmpty(mobileNumber)) {
                mobileNumber = ctx.getStringValue("tel_paid");
            }
            
            if (StringUtils.isEmpty(transactionId)) {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_CALLBACK_TRANSACTION_ID_MISSING);
                return response;
            }
            
            // Find payment log by transaction number
            DynamicQuery dynamicQuery = WebPaymentLogsLocalServiceUtil.dynamicQuery();
            dynamicQuery.add(RestrictionsFactoryUtil.eq("txn_ref", transactionId));
            List<WebPaymentLogs> paymentLogs = WebPaymentLogsLocalServiceUtil.dynamicQuery(dynamicQuery);
            
            if (paymentLogs.isEmpty()) {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_TRANSACTION_NOT_FOUND);
                return response;
            }
            
            WebPaymentLogs paymentLog = paymentLogs.get(0);
            PaymentGatewayConfig gatewayConfig = PaymentGatewayConfigLocalServiceUtil
                    .getPaymentGatewayConfig(paymentLog.getGatewayIndex());
            
            // Validate gateway type is wallet (3)
            if (gatewayConfig.getGatewayType() != 3) {
                response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_CALLBACK_PROCESSING_FAILED);
                response.setValue("message", "Invalid gateway type for wallet callback");
                return response;
            }
            
            // Security: Check for duplicate callback processing (idempotency)
            if (paymentLog.getPaymentStatus() == 2) {
                // Payment already processed successfully - prevent duplicate processing
                logger_.warn("Duplicate callback received for already successful payment: " + transactionId);
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                response.setValue("message", "Payment already processed");
                response.setValue("transactionId", transactionId);
                response.setValue("duplicate", "true");
                return response;
            }
            
            // Process the callback based on status
            if (isSuccessfulStatus(status)) {
                // Use synchronized block to prevent race conditions in payment processing
                synchronized(("payment_" + transactionId).intern()) {
                    // Re-check status after acquiring lock to prevent duplicate processing
                    paymentLog = WebPaymentLogsLocalServiceUtil.getWebPaymentLogs(paymentLog.getPaymentLogIndex());
                    if (paymentLog.getPaymentStatus() == 2) {
                        logger_.warn("Payment already processed during lock acquisition: " + transactionId);
                        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                        response.setValue("message", "Payment already processed");
                        response.setValue("transactionId", transactionId);
                        return response;
                    }
                    
                    paymentLog.setPaymentStatus(2); // SUCCESS
                    paymentLog.setModifiedDate(new Date());
                    WebPaymentLogsLocalServiceUtil.updateWebPaymentLogs(paymentLog);
                    
                    processSuccessfulPayment(paymentLog, gatewayConfig, GetterUtil.getDouble(amount));
                }
                
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                response.setValue("message", "Payment processed successfully");
                response.setValue("transactionId", transactionId);
            } else if (isFailedStatus(status)) {
                paymentLog.setPaymentStatus(3); // FAILED
                paymentLog.setPaymentGatewayMessage("Payment failed: " + ctx.getStringValue("failure_reason"));
                WebPaymentLogsLocalServiceUtil.updateWebPaymentLogs(paymentLog);
                
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                response.setValue("message", "Payment failed");
                response.setValue("transactionId", transactionId);
            } else {
                // Unknown status - log but don't fail
                logger_.info("Received callback with unknown status: " + status + " for transaction: " + transactionId);
                
                response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
                response.setValue("message", "Callback received");
                response.setValue("transactionId", transactionId);
            }
            
        } catch (Exception e) {
            logger_.error("Error processing generic wallet callback: " + e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), PaymentGatewayCodes.CODE_WALLETPAY_CALLBACK_PROCESSING_FAILED, e.getMessage());
        }
        
        return response;
    }
    
    /**
     * Determines if the status indicates a successful payment
     */
    private boolean isSuccessfulStatus(String status) {
        if (StringUtils.isEmpty(status)) {
            return false;
        }
        
        String lowerStatus = status.toLowerCase();
        return lowerStatus.contains("success") || 
               lowerStatus.contains("successful") || 
               lowerStatus.contains("completed") ||
               lowerStatus.contains("approved") ||
               lowerStatus.equals("200") ||
               lowerStatus.equals("00");
    }
    
    /**
     * Determines if the status indicates a failed payment
     */
    private boolean isFailedStatus(String status) {
        if (StringUtils.isEmpty(status)) {
            return false;
        }
        
        String lowerStatus = status.toLowerCase();
        return lowerStatus.contains("fail") || 
               lowerStatus.contains("failed") || 
               lowerStatus.contains("cancelled") ||
               lowerStatus.contains("canceled") ||
               lowerStatus.contains("declined") ||
               lowerStatus.contains("rejected") ||
               lowerStatus.equals("400") ||
               lowerStatus.equals("500") ||
               lowerStatus.equals("99");
    }
    
    /**
     * Processes successful payment by posting amount to subscriber account
     */
    private void processSuccessfulPayment(WebPaymentLogs paymentLog, PaymentGatewayConfig gatewayConfig, double amount) {
        try {
            // Get subscriber
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(paymentLog.getUserIndex());
            
            if (subscriber != null) {
                // Update subscriber balance or process payment
                double currentBalance = subscriber.getUserPaymentBalance();
                subscriber.setUserPaymentBalance(currentBalance + amount);
                SubscriberLocalServiceUtil.updateSubscriber(subscriber);
                
                logger_.info("Payment processed successfully for subscriber: " + subscriber.getSubscriberId() + 
                           ", Amount: " + amount + ", New Balance: " + subscriber.getUserPaymentBalance());
                
            } else {
                logger_.warn("Subscriber not found for payment processing");
            }
            
        } catch (Exception e) {
            logger_.error("Error processing successful payment: " + e.getMessage());
        }
    }
} 