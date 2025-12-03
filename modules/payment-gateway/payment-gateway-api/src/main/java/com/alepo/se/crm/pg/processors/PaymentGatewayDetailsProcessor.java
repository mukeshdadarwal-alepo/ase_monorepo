package com.alepo.se.crm.pg.processors;

import com.alepo.se.crm.pg.model.PaymentGatewayConfig;
import com.alepo.se.crm.pg.service.PaymentGatewayConfigLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.util.GetterUtil;
import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The PaymentGatewayDetailsProcessor class is responsible for processing payment gateway
 * update requests for subscribers. It extends the functionality of
 * RequestProcessorAbstract to provide specific implementations for updating payment
 * gateway details in the system.
 *
 *
 * @author mukesh.dadarwal
 */
@Component(service = RequestProcessorAbstract.class)
public class PaymentGatewayDetailsProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for PaymentGatewayDetailsProcessor. It initializes the processor to
     * handle payment gateway update requests for subscribers.
     *
     * @throws Exception if there is an issue with the initialization of the processor.
     */
    public PaymentGatewayDetailsProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes a request to update payment gateway details based on the provided
     * delegate context. This method follows the standard pattern for processors, checking
     * for subscriberId, handling entity retrieval, and delegating to specific update
     * methods.
     *
     * @param ctx The delegate context containing all necessary information to process the
     *            request.
     * @return A DelegateResponse object encapsulating the outcome of the request
     *         processing.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getSuccessResponse();
        updatePaymentGatewayDetails(ctx, response);
        return response;
    }


    /**
     * Updates the payment gateway details for a subscriber. This method handles the
     * specific fields that this processor is designed to update.
     *
     * @param ctx The delegate context containing the update parameters
     * @param response The delegate response to update with status information
     */
    private void updatePaymentGatewayDetails(DelegateContext ctx, DelegateResponse response)
    {
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        if (subscriberDetail == null)
        {
            response.setStatusKey(operation, BasicErrorCodes.KEY_RECORD_NOT_FOUND);
            return;
        }
        ctx.setValue("oldSubscriberDetail", subscriberDetail);
        if (ctx.containsKey("paymentGatewayIndex") && StringUtils.isNotBlank(ctx.getStringValue("paymentGatewayIndex")))
        {
            Long paymentGatewayIndex = GetterUtil.getLong(ctx.getStringValue("paymentGatewayIndex"));
            try
            {
                PaymentGatewayConfigLocalServiceUtil.getPaymentGatewayConfig(paymentGatewayIndex);
                subscriberDetail.setPaymentGatewayIndex(paymentGatewayIndex);
            }
            catch (PortalException e)
            {
                logger_.error("Payment Gateway Config is not present for paymentGatewayIndex: " + paymentGatewayIndex, e);
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PAYMENT_GATEWAY_NOT_FOUND, String.valueOf(paymentGatewayIndex));
                return;
            }
        }
        else if (ctx.containsKey("paymentGatewayName") && StringUtils.isNotBlank(ctx.getStringValue("paymentGatewayName")))
        {
            String gatewayName = ctx.getStringValue("paymentGatewayName");
            try
            {
                PaymentGatewayConfig paymentGatewayConfig = PaymentGatewayConfigLocalServiceUtil.findByName(gatewayName);
                subscriberDetail.setPaymentGatewayIndex(paymentGatewayConfig.getGatewayIndex());
            }
            catch (Exception e)
            {
                logger_.error("Payment Gateway Config is not present for Payment Gateway name: " + gatewayName, e);
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PAYMENT_GATEWAY_NOT_FOUND, gatewayName);
                return;
            }
        }
        if (ctx.containsKey("isAutoDebitEnabled"))
        {
            Object autoDebitValue = ctx.getValue("isAutoDebitEnabled");
            if (autoDebitValue != null)
            {
                String strValue = String.valueOf(autoDebitValue).toLowerCase().trim();
                if (!("true".equals(strValue) || "false".equals(strValue) || "1".equals(strValue) || "0".equals(strValue)))
                {
                    logger_.error("Invalid isAutoDebitEnabled value received: " + strValue);
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_INVALID_DATA_RECEIVED, "isAutoDebitEnabled", strValue);
                    return;
                }
            }
            boolean isAutoDebitEnabled = GetterUtil.getBoolean(autoDebitValue);
            subscriberDetail.setIsAutoDebitEnabled(isAutoDebitEnabled);
        }
        final String[] stringFields = {"paymentGatewayCustomerId", "paymentGatewayTokenId", "paymentTransactionIdentifier"};
        for (String field : stringFields)
        {
            if (ctx.containsKey(field) && StringUtils.isNotBlank(ctx.getStringValue(field)))
            {
                setValue(subscriberDetail, field, ctx.getStringValue(field));
            }
        }
        SubscriberDetailLocalServiceUtil.updateSubscriberDetail(subscriberDetail);
    }


    /**
     * Sets the appropriate string field on the subscriber detail. This avoids code
     * duplication for similar fields.
     *
     * @param subscriberDetail The subscriber detail to update
     * @param fieldName The name of the field to set
     * @param value The value to set
     */
    private void setValue(SubscriberDetail subscriberDetail, String fieldName, String value)
    {
        switch (fieldName)
        {
            case "paymentGatewayCustomerId" :
                subscriberDetail.setPaymentGatewayCustomerId(value);
                break;
            case "paymentGatewayTokenId" :
                subscriberDetail.setPaymentGatewayTokenId(value);
                break;
            case "paymentTransactionIdentifier" :
                subscriberDetail.setPaymentTransactionIdentifier(value);
                break;
            default :
                break;
        }
    }
}