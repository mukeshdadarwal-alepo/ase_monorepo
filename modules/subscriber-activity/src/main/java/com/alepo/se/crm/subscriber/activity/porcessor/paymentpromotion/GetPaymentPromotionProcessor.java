/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.porcessor.paymentpromotion;

import org.apache.commons.lang.StringUtils;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.NoSuchPaymentPromotionPolicyException;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.model.PaymentPromotionPolicy;
import com.alepo.product.ase.service.CurrencyExchangeRatesLocalServiceUtil;
import com.alepo.product.ase.service.PaymentPromotionPolicyLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.AdminErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;


/**
 * @author alepo
 *
 */
public class GetPaymentPromotionProcessor extends RequestProcessor
{

    private static Log logger = LogFactoryUtil.getLog(GetPaymentPromotionProcessor.class);


    /**
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public GetPaymentPromotionProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo.delegate.handler.DelegateContext)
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
                    if(ctx.containsKey("transactionFee") && StringUtils.isNotBlank(ctx.getValue("transactionFee").toString()))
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
