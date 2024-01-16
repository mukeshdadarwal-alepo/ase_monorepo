/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.porcessor.paymentpromotion;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.service.CurrencyExchangeRatesLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicy;
import com.alepo.se.crm.pc.service.PaymentPromotionPolicyLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.porcessor.history.SubscriberOperationsHistoryUtil;
import com.alepo.se.crm.subscriber.activity.processor.utils.PostAmountHelper;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Map;

import org.apache.commons.collections.MapUtils;
import org.apache.commons.lang.StringUtils;


/**
 * @author alepo
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class PostPaymentPromotionProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(PostPaymentPromotionProcessor.class);
    private String defaultCurrency = ConfUtil.getInstance().getKeyValue("Constants", "CurrencyName", StringPool.BLANK);


    /**
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public PostPaymentPromotionProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS);
        PaymentPromotionHelper ppHelper = new PaymentPromotionHelper();
        int paymentMethod = Integer.parseInt((String) ctx.getValue("paymentMethod"));
        if (ppHelper.isPaymentPromotionExist(paymentMethod) && ppHelper.isPaymentPromotionAvailable(paymentMethod)
                && (ctx.getValue("transactionType").toString().equals("Credit")))
        {
            try
            {
                JSONObject json = getPromotionJSON(ctx);
                if (json != null && json.has("value"))
                {
                    if (json.has("promotionString") && !json.getString("promotionString").equalsIgnoreCase("NOT_DEFINED"))
                    {
                        if ("Cashback".equalsIgnoreCase(json.getString("type")))
                        {
                            processCashback(ctx, json);
                        }
                        else
                        {
                            response = processRewardPoints(ctx, json);
                        }
                    }
                }
                else
                {
                    throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_FAILED_TO_PROCESS_PAYMENT_PROMOTION);
                }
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
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_PROCESS_PAYMENT_PROMOTION, se.getMessage());
            }
            catch (PortalException e)
            {
                logger.debug(e.getCause());
                logger.error(e.getMessage());
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_PROCESS_PAYMENT_PROMOTION, e.getMessage());
            }
            catch (AlepoCustomException alpExp)
            {
                logger_.debug(alpExp);
                response.setStatus(alpExp);
            }
            catch (AlepoRollBackException alpRolExp)
            {
                logger_.debug(alpRolExp);
                response.setStatus(ctx.getOperationCode(), alpRolExp);
            }
        }
        return response;
    }


    /**
     * @param ctx
     * @param json
     * @return
     * @throws NumberFormatException
     * @throws SystemException
     * @throws NoSuchOperationsEventException
     * @throws AlepoRollBackException
     */
    private DelegateResponse processRewardPoints(DelegateContext ctx, JSONObject json)
            throws NumberFormatException, NoSuchOperationsEventException, SystemException, AlepoRollBackException
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), AdminErrorCodes.KEY_SUCCESS);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        Double value = Double.parseDouble(json.getString("value"));
        logger.info("Process " + value.longValue() + " reward points for subscriber : " + subscriber.getSubscriberId());
        if (value > 0)
        {
            DelegateContext ctxForReward = new DelegateContext();
            ctxForReward.setValue(Subscriber.class.getName(), subscriber);
            ctxForReward.setValue("subscriberId", subscriber.getSubscriberId());
            ctxForReward.setValue("bonusPoint", String.valueOf(value.longValue()));
            ctxForReward.setValue("paymentNumber", String.valueOf(ctx.getValue("paymentNumber")));
            ctxForReward.setOperationCode("refillBonusPoint");
            response = DelegateHandler.getInstance().process(ctxForReward, "refillBonusPoint");
            if (response.getStatusCode() == 0)
            {
                logger.info(value.longValue() + " reward points successfully credited for subscriber : " + subscriber.getSubscriberId());
                OperationsEvent operationsEvent = OperationsEventLocalServiceUtil.getOperationsEvent("refillBonusPoint");
                SubscriberOperationsHistoryUtil.writeOperationsHistory("refillBonusPoint", operationsEvent, ctxForReward);
                ctx.setValue("paymentPromotionType", "RewardPoints");
                ctx.setValue("valueString", String.valueOf(value.longValue()));
            }
            else
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_FAILED_TO_PROCESS_PAYMENT_PROMOTION);
            }
        }
        return response;
    }


    /**
     * @param ctx
     * @param json
     * @throws AlepoCustomException
     * @throws NumberFormatException
     * @throws AlepoRollBackException
     * @throws PortalException
     * @throws SystemException
     */
    private void processCashback(DelegateContext ctx, JSONObject json)
            throws AlepoCustomException, NumberFormatException, AlepoRollBackException, PortalException, SystemException
    {
        Map<String, Double> allocateedInvoiceAmountMap = null;
        boolean isPrepaidUser;
        int parentPaymentNumber = GetterUtil.getInteger((String) ctx.getStringValue("paymentNumber"));
        Payments payment = (Payments) UIHelper.getObject(ctx.getKeyparamMap(), Payments.class);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        isPrepaidUser = subscriber.isPrepaid();
        payment.setUserIndex(subscriber.getSubscriberIndex());
        Double value = Double.parseDouble(json.getString("value"));
        logger.info("Process cashback " + value + " for subscriber : " + subscriber.getSubscriberId());
        payment.setAmount(value);
        payment.setPaymentCurrency(defaultCurrency);
        payment.setRemark("Cashback");
        payment.setPaymentMethod(10);   // For Cashback payment method value is 10
        boolean isAgingFeatureEnabled = GetterUtil
                .getBoolean(ConfUtil.getInstance().getKeyValue("Constants", "isAgingFeatureEnabled", StringPool.BLANK), false);
        if (!isPrepaidUser && isAgingFeatureEnabled)
        {
            allocateedInvoiceAmountMap = PostAmountHelper.getInstance().getAllocatedInvoiceAmountList(value, subscriber);
        }
        if (!isPrepaidUser && isAgingFeatureEnabled && MapUtils.isNotEmpty(allocateedInvoiceAmountMap))
        {
            logger.info("Cyclic user found. Aging is TRUE and Start automatic payment allocation against unpaid invoice");
            logger.debug("Allocateed Invoice Amount Map : " + allocateedInvoiceAmountMap);
            payment = PaymentsLocalServiceUtil.agingPostPayment(payment, allocateedInvoiceAmountMap, ctx.getUser().getScreenName(),
                    GetterUtil.getString((String) ctx.getValue("description")), ctx.getValue("transactionType").toString());
        }
        else
        {
            payment = PaymentsLocalServiceUtil.postPayment(payment, ctx.getUser().getScreenName(), "Cashback", null,
                    ctx.getValue("transactionType").toString());
        }
        // BillingTransactions billingTransactionObj =
        // BillingTransactionsLocalServiceUtil.addBillingTransaction(payment, 3,
        // parentPaymentNumber);
        // logger.debug("Billing transaction added with payment referance no : " +
        // billingTransactionObj.getReference());
        SubscriberLocalServiceUtil.updateSubscriberPaymentBalance(subscriber, payment.getAmount());
        logger.info("Cashback post successfully in subscriber payment balance.");
        ctx.setValue("paymentPromotionType", "Cashback");
        ctx.setValue("valueString", json.getString("valueString"));
    }


    /**
     * @param ctx
     * @param ppHelper
     * @param paymentMethod
     * @return
     * @throws NoSuchPaymentPromotionPolicyException
     * @throws SystemException
     * @throws PortalException
     * @throws AlepoRollBackException
     */
    private JSONObject getPromotionJSON(DelegateContext ctx)
            throws NoSuchPaymentPromotionPolicyException, SystemException, PortalException, AlepoRollBackException
    {
        PaymentPromotionHelper helper = new PaymentPromotionHelper();
        double amount = GetterUtil.getDouble((String) ctx.getValue("amount"));
        PaymentPromotionPolicy paymentPromotion = PaymentPromotionPolicyLocalServiceUtil
                .getPaymentPromotionPolicyByPaymentMethod(Integer.parseInt((String) ctx.getValue("paymentMethod")));
        logger.debug("Payment promotional policy exist for " + ctx.getValue("paymentMethod") + " payment Method.");
        String paymentCurrency = (String) ctx.getValue("paymentCurrency", defaultCurrency);
        if (ctx.containsKey("transactionFee") && StringUtils.isNotBlank(ctx.getValue("transactionFee").toString()))
        {
            double transactionFee = GetterUtil.getFloat(String.valueOf(ctx.getValue("transactionFee")));
            amount -= transactionFee;
        }
        if (defaultCurrency != paymentCurrency)
        {
            JSONObject convertCurrency = CurrencyExchangeRatesLocalServiceUtil.convertCurrency(amount, paymentCurrency);
            amount = Double.valueOf(convertCurrency.getString("totalAmountToPost"));
            logger.debug("Currency Converted amount is : " + amount);
        }
        Object jsonObject = helper.getPaymentPromotionJSON(paymentPromotion, amount);
        JSONObject json = (JSONObject) jsonObject;
        return json;
    }
}
