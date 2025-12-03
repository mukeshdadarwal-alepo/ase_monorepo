package com.alepo.se.crm.subscriber.activity.processor.paymentpromotion;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.service.CurrencyExchangeRatesLocalServiceUtil;
import com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicy;
import com.alepo.se.crm.pc.service.PaymentPromotionPolicyLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;


/**
 * The GetPaymentPromotionProcessor class processes requests related to payment
 * promotions.
 *
 * This class extends RequestProcessorAbstract and is designed to handle specific logic
 * associated with retrieving and applying payment promotions. It may involve interacting
 * with other system components and performing validations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GetPaymentPromotionProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(GetPaymentPromotionProcessor.class);


    /**
     * Constructs a new GetPaymentPromotionProcessor instance.
     *
     * This constructor initializes the GetPaymentPromotionProcessor. It may throw an
     * AlepoCustomException if an error occurs during the initialization process.
     *
     * @throws AlepoCustomException if initialization fails.
     *
     * @AIGeneratedComment.
     */
    public GetPaymentPromotionProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response.
     *
     * This method is responsible for handling the request encapsulated within the
     * DelegateContext. It performs the necessary business logic and returns the
     * appropriate DelegateResponse.
     *
     * @param ctx The context of the delegate request, containing all necessary
     *            information.
     * @return The response resulting from processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_UNKNOWN_ERROR);
        JSONObject json = JSONFactoryUtil.createJSONObject();
        Object jsonObject = null;
        if (ctx.containsKey("paymentMethod") && StringUtils.isNotBlank((String) ctx.getValue("paymentMethod"))
                && (ctx.getValue("transactionType").toString().equals("Credit")))
        {
            PaymentPromotionHelper ppHelper = new PaymentPromotionHelper();
            int paymentMethod = Integer.parseInt((String) ctx.getValue("paymentMethod"));
            String defaultCurrency = ConfUtil.getInstance().getKeyValue("Constants", "CurrencyName", StringPool.BLANK);
            String paymentCurrency = (String) ctx.getValue("paymentCurrency", defaultCurrency);
            if (ppHelper.isPaymentPromotionExist(paymentMethod) && ppHelper.isPaymentPromotionAvailable(paymentMethod))
            {
                PaymentPromotionPolicy paymentPromotion;
                try
                {
                    double amount = GetterUtil.getDouble((String) ctx.getValue("amount"));
                    logger.info("Amount in Get promotion : " + amount);
                    if (ctx.containsKey("transactionFee") && StringUtils.isNotBlank(ctx.getValue("transactionFee").toString()))
                    {
                        double transactionFee = GetterUtil.getFloat(String.valueOf(ctx.getValue("transactionFee")));
                        logger.info("Transaction Fee in Get promotion : " + transactionFee);
                        amount -= transactionFee;
                    }
                    if (defaultCurrency != paymentCurrency)
                    {
                        JSONObject convertTransaction = CurrencyExchangeRatesLocalServiceUtil.convertCurrency(amount, paymentCurrency);;
                        amount = Double.valueOf(convertTransaction.getString("totalAmountToPost"));
                    }
                    paymentPromotion = PaymentPromotionPolicyLocalServiceUtil.getPaymentPromotionPolicyByPaymentMethod(paymentMethod);
                    logger.info("Payment promotional policy exist for " + paymentMethod + " payment Method.");
                    logger.debug("Amount for promotion : " + amount);
                    jsonObject = ppHelper.getPaymentPromotionJSON(paymentPromotion, amount);
                    logger_.debug("Advance payment JSON : " + jsonObject);
                    json = (JSONObject) jsonObject;
                    response.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS);
                }
                catch (NoSuchPaymentPromotionPolicyException e)
                {
                    logger.debug(e.getMessage());
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.NO_SUCH_PAYMENT_PROMOTION_POLICY_DEFINED);
                }
                catch (SystemException se)
                {
                    logger.debug(se.getCause());
                    logger.error(se.getMessage());
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_PAYMENT_PROMOTION, se.getMessage());
                }
                catch (PortalException e)
                {
                    logger.debug(e.getCause());
                    logger.error(e.getMessage());
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_PAYMENT_PROMOTION, e.getMessage());
                }
                catch (AlepoRollBackException e)
                {
                    logger.debug(e.getCause());
                    logger.error(e.getMessage());
                    response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_PAYMENT_PROMOTION, e.getMessage());
                }
                response.setValue("fetchedPaymentPromotion", json);
            }
            else
            {
                json.put("fetchedPaymentPromotion", StringPool.BLANK);
                response.setValue("fetchedPaymentPromotion", json);
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.NO_SUCH_PAYMENT_PROMOTION_POLICY_DEFINED);
            }
        }
        return response;
    }
}
