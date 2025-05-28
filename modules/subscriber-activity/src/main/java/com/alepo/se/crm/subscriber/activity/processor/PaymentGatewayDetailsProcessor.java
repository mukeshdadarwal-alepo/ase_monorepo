package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Component;


/**
 * The PaymentGatewayDetailsProcessor class is responsible for processing payment gateway
 * update requests for subscribers. It extends the functionality of
 * RequestProcessorAbstract to provide specific implementations for updating payment
 * gateway details in the system.
 *
 * This processor updates only the following fields: - paymentGatewayIndex -
 * isAutoDebitEnabled - paymentGatewayCustomerId - paymentGatewayTokenId
 *
 * @author jitendra.jaware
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
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            if (ctx.containsKey("subscriberId") && StringUtils.isNotBlank(ctx.getStringValue("subscriberId")))
            {
                if (ctx.containsKey("subscriberIndex"))
                {
                    boolean updated = updatePaymentGatewayDetails(ctx, response);
                    if (!updated)
                    {
                        logger_.info("No payment gateway fields were updated for subscriberId: " + ctx.getStringValue("subscriberId"));
                    }
                }
                else
                {
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_RECORD_NOT_FOUND);
                }
            }
            else
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_UPDATE_FAILED,
                        "Missing required parameter: subscriberId or subscriberIndex");
            }
        }
        catch (AlepoRollBackException | AlepoCustomException ae)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_UPDATE_FAILED);
        }
        catch (Throwable e)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUBSCRIBER_UPDATE_FAILED);
        }
        return response;
    }


    /**
     * Updates the payment gateway details for a subscriber. This method handles the
     * specific fields that this processor is designed to update.
     *
     * @param ctx The delegate context containing the update parameters
     * @param response The delegate response to update with status information
     * @return True if any fields were updated, false otherwise
     * @throws Exception If an error occurs during the update process
     */
    private boolean updatePaymentGatewayDetails(DelegateContext ctx, DelegateResponse response) throws Exception
    {
        boolean updated = false;
        long subscriberIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")));
        SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(subscriberIndex);
        if (subscriberDetail == null)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_RECORD_NOT_FOUND);
            return false;
        }
        ctx.setValue("oldSubscriberDetail", subscriberDetail);
        if (ctx.containsKey("paymentGatewayIndex") && StringUtils.isNotBlank(ctx.getStringValue("paymentGatewayIndex")))
        {
            subscriberDetail.setPaymentGatewayIndex(ctx.getStringValue("paymentGatewayIndex"));
            updated = true;
        }
        if (ctx.containsKey("isAutoDebitEnabled"))
        {
            boolean isAutoDebitEnabled = GetterUtil.getBoolean(ctx.getValue("isAutoDebitEnabled"));
            validateAutoDebitEnabled(ctx);
            subscriberDetail.setIsAutoDebitEnabled(isAutoDebitEnabled);
            updated = true;
        }
        if (ctx.containsKey("paymentGatewayCustomerId") && StringUtils.isNotBlank(ctx.getStringValue("paymentGatewayCustomerId")))
        {
            subscriberDetail.setPaymentGatewayCustomerId(ctx.getStringValue("paymentGatewayCustomerId"));
            updated = true;
        }
        if (ctx.containsKey("paymentGatewayTokenId") && StringUtils.isNotBlank(ctx.getStringValue("paymentGatewayTokenId")))
        {
            subscriberDetail.setPaymentGatewayTokenId(ctx.getStringValue("paymentGatewayTokenId"));
            updated = true;
        }
        if (ctx.containsKey("paymentTransactionIdentifier") && StringUtils.isNotBlank(ctx.getStringValue("paymentTransactionIdentifier")))
        {
            subscriberDetail.setPaymentTransactionIdentifier(ctx.getStringValue("paymentTransactionIdentifier"));
            updated = true;
        }
        if (updated)
        {
            ctx.setValue("newSubscriberDetail", subscriberDetail);
            SubscriberDetailLocalServiceUtil.updateSubscriberDetail(subscriberDetail);
            logger_.info("Successfully updated payment gateway details for subscriberIndex: " + subscriberIndex);
        }
        return updated;
    }


    /**
     * Validates that the isAutoDebitEnabled value in the context is a valid boolean
     * representation (0, 1, true, false). If the value is invalid, an exception is
     * thrown.
     *
     * @param ctx The delegate context containing the isAutoDebitEnabled parameter
     * @throws AlepoCustomException If the isAutoDebitEnabled value is not a valid boolean
     *             representation
     */
    private void validateAutoDebitEnabled(DelegateContext ctx) throws AlepoCustomException
    {
        Object autoDebitValue = ctx.getValue("isAutoDebitEnabled");
        String autoDebit = "isAutoDebitEnabled";
        if (autoDebitValue != null)
        {
            String strValue = String.valueOf(autoDebitValue).toLowerCase().trim();
            if (!("true".equals(strValue) || "false".equals(strValue) || "1".equals(strValue) || "0".equals(strValue)))
            {
                throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_DATA_RECEIVED, autoDebit, strValue);
            }
        }
    }
}