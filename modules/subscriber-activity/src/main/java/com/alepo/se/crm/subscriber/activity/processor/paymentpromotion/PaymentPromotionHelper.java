package com.alepo.se.crm.subscriber.activity.processor.paymentpromotion;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.crm.pc.exception.NoSuchPaymentPromotionPolicyException;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicy;
import com.alepo.se.crm.pc.model.PaymentPromotionPolicyDetail;
import com.alepo.se.crm.pc.service.PaymentPromotionPolicyDetailLocalServiceUtil;
import com.alepo.se.crm.pc.service.PaymentPromotionPolicyLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.DecimalFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;


/**
 * The PaymentPromotionHelper class provides functionalities related to payment and
 * promotion calculations.
 *
 * It encapsulates the logic for applying promotional discounts to payments and formatting
 * the final amount using the specified currency format. This class is typically used in
 * the payment processing workflow.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PaymentPromotionHelper
{

    private static Log logger = LogFactoryUtil.getLog(PaymentPromotionHelper.class);
    protected Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    /**
     * DecimalFormat instance for formatting currency values according to the format
     * specified in constantsMap. The format pattern is retrieved using the
     * "currencyFormat" key from the constantsMap.
     *
     * @AIGeneratedComment.
     */
    protected DecimalFormat decimalFormat = new DecimalFormat(constantsMap.get("currencyFormat"));
    protected String currencySymbol = constantsMap.get("CurrencySymbol");


    /**
     * Determines if a payment promotion exists for the given payment method.
     *
     * @param paymentMethod The payment method to check for existing promotions.
     * @return True if a promotion exists for the payment method, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isPaymentPromotionExist(int paymentMethod)
    {
        try
        {
            return PaymentPromotionPolicyLocalServiceUtil.isPaymentPromotionPolicyAvailable(paymentMethod);
        }
        catch (NoSuchPaymentPromotionPolicyException noObjectExp)
        {
            logger.debug("No payment promotion policy found for payment method: " + paymentMethod);
        }
        catch (SystemException e)
        {
            logger.error("System error checking payment promotion policy for payment method: " + paymentMethod, e);
        }
        return false;
    }


    /**
     * Checks if a payment promotion is available for the specified payment method.
     *
     * @param paymentMethod The payment method to check for available promotions.
     * @return True if a promotion is available for the payment method, false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isPaymentPromotionAvailable(int paymentMethod)
    {
        boolean fromFlag = false;
        boolean toFlag = false;
        boolean flag = false;
        try
        {
            Date currentDate = new Date();
            PaymentPromotionPolicy paymentPromotion = PaymentPromotionPolicyLocalServiceUtil.getPaymentPromotionPolicyByPaymentMethod(paymentMethod);
            if (paymentPromotion != null)
            {
                if (paymentPromotion.getAvailableFrom() == null)
                    fromFlag = true;
                if (fromFlag == false && paymentPromotion.getAvailableFrom().before(currentDate))
                    fromFlag = true;
                if (paymentPromotion.getAvailableUpto() == null)
                    toFlag = true;
                if (toFlag == false && paymentPromotion.getAvailableUpto().after(currentDate))
                    toFlag = true;
                if (fromFlag && toFlag)
                    flag = true;
            }
            return flag;
        }
        catch (NoSuchPaymentPromotionPolicyException noObjectExp)
        {
            logger.debug("No payment promotion policy found for payment method: " + paymentMethod);
        }
        catch (SystemException e)
        {
            logger.error("System error checking payment promotion availability for payment method: " + paymentMethod, e);
        }
        return flag;
    }


    /**
     * Retrieves a JSON object representing the applicable payment promotion for the given
     * amount.
     *
     * @param paymentPromotion The payment promotion policy to be applied.
     * @param amount The transaction amount to which the promotion is applied.
     * @throws SystemException If a system error occurs.
     * @throws PortalException If a portal error occurs.
     * @return A JSONObject with the promotion details applied to the transaction amount.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getPaymentPromotionJSON(PaymentPromotionPolicy paymentPromotion, double amount) throws SystemException, PortalException
    {
        JSONObject typeBaseJSON = JSONFactoryUtil.createJSONObject();
        int promotionType = paymentPromotion.getPromotionType();
        PaymentPromotionPolicyDetail promotionDetail = null;
        List<PaymentPromotionPolicyDetail> promotionDetailList = PaymentPromotionPolicyDetailLocalServiceUtil
                .getPaymentPromotionPolicyDetailByPromotionIndex(paymentPromotion.getPromotionIndex());
        boolean notEligibleCashbackBase = false;
        if (promotionType == 2 && !promotionDetailList.isEmpty())
        {
            promotionDetail = promotionDetailList.get(0);
        }
        else
        {
            if (!promotionDetailList.isEmpty())
            {
                logger.debug("Check for Cashback Based Promotion");
                promotionDetail = getEligibleTierBasedPromotion(promotionDetailList, amount);
                if (promotionDetail == null)
                    notEligibleCashbackBase = true;
            }
        }
        if (promotionDetail != null)
        {
            String type = String.valueOf(promotionType);
            if (type.equalsIgnoreCase("1"))
            {
                typeBaseJSON = getCashbackBaseJSON(promotionDetail, amount);
            }
            else if (type.equalsIgnoreCase("2"))
            {
                typeBaseJSON = getRewardPointsBaseJSON(promotionDetail, amount);
            }
        }
        else
        {
            logger.info("Payment promotion detailed was not defined.");
            if (notEligibleCashbackBase)
            {
                typeBaseJSON = getNotDefinedJSON("Cashback");
            }
        }
        return typeBaseJSON;
    }


    /**
     * Determines the eligible tier-based promotion based on the provided amount.
     *
     * @param promotionDetailList The list of promotion policy details.
     * @param amount The transaction amount to match against the promotion tiers.
     * @return The eligible PaymentPromotionPolicyDetail, or null if no eligible tier is
     *         found.
     *
     * @AIGeneratedComment.
     */
    private PaymentPromotionPolicyDetail getEligibleTierBasedPromotion(List<PaymentPromotionPolicyDetail> promotionDetailList, double amount)
    {
        PaymentPromotionPolicyDetail cashbackBasedPromotion = null;
        for (PaymentPromotionPolicyDetail detail : promotionDetailList)
        {
            if ((detail.getMinAmount() <= amount) && (amount <= detail.getMaxAmount()))
            {
                cashbackBasedPromotion = detail;
                break;
            }
        }
        return cashbackBasedPromotion;
    }


    /**
     * Creates a JSON object for a cashback promotion detail.
     *
     * @param promotionDetail The detailed information of the payment promotion policy.
     * @param amount The amount that the cashback is based on.
     * @return A JSONObject representing the cashback promotion.
     *
     * @AIGeneratedComment.
     */
    private JSONObject getCashbackBaseJSON(PaymentPromotionPolicyDetail promotionDetail, double amount)
    {
        if (promotionDetail.getCashbackType() == 1)
        {
            return getFlatBaseJSON(promotionDetail);
        }
        else
        {
            return getPercentageBaseJSON(promotionDetail, amount);
        }
    }


    /**
     * Constructs a JSON object for a flat rate promotion detail.
     *
     * @param promotionDetail The detailed information of the payment promotion policy.
     * @return A JSONObject representing the flat rate promotion.
     *
     * @AIGeneratedComment.
     */
    private JSONObject getFlatBaseJSON(PaymentPromotionPolicyDetail promotionDetail)
    {
        return getJSON("Cashback", promotionDetail.getCashback());
    }


    /**
     * Generates a JSON object for a percentage-based promotion detail.
     *
     * @param promotionDetail The detailed information of the payment promotion policy.
     * @param amount The amount that the percentage discount is applied to.
     * @return A JSONObject representing the percentage-based promotion.
     *
     * @AIGeneratedComment.
     */
    private JSONObject getPercentageBaseJSON(PaymentPromotionPolicyDetail promotionDetail, double amount)
    {
        double percentValue = 0;
        percentValue = amount * (promotionDetail.getCashback() / 100);
        return getJSON("Cashback", Double.parseDouble(decimalFormat.format(percentValue)));
    }


    /**
     * Creates a JSON object for a reward points based promotion detail.
     *
     * @param promotionDetail The detailed information of the payment promotion policy.
     * @param amount The amount to which the promotion is applied.
     * @return A JSONObject representing the reward points based promotion.
     *
     * @AIGeneratedComment.
     */
    private JSONObject getRewardPointsBaseJSON(PaymentPromotionPolicyDetail promotionDetail, double amount)
    {
        long rewardPoints = 0;
        Double calValue = (amount / promotionDetail.getMinAmount());
        rewardPoints = calValue.longValue() * promotionDetail.getRewardPoints();
        return getJSON("RewardPoints", rewardPoints);
    }


    /**
     * Constructs a JSON object with the provided promotion type and value.
     *
     * @param type The type of the promotion.
     * @param value The value associated with the promotion type.
     * @return A JSONObject containing the type and value of the promotion.
     *
     * @AIGeneratedComment.
     */
    private JSONObject getJSON(String type, double value)
    {
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String valueString = currencySymbol + StringPool.SPACE + value;
        String cashback = "cashback";
        String rewardPoints = "reward points";
        StringBuilder sb = new StringBuilder("You are eligible for ");
        if ("RewardPoints".equalsIgnoreCase(type))
        {
            sb.append(String.valueOf(new Double(value).longValue()));
            sb.append(StringPool.SPACE);
            sb.append(rewardPoints);
        }
        else
        {
            sb.append(valueString.replace(StringPool.SPACE, StringPool.BLANK));
            sb.append(StringPool.SPACE);
            sb.append(cashback);
        }
        json.put("promotionString", sb.toString());
        json.put("type", type);
        json.put("value", value);
        json.put("valueString", valueString);
        return json;
    }


    /**
     * Retrieves a JSON object representing a not defined promotion type.
     *
     * @param type The type of promotion that is not defined.
     * @return A JSONObject with relevant information indicating the promotion type is not
     *         defined.
     *
     * @AIGeneratedComment.
     */
    private JSONObject getNotDefinedJSON(String type)
    {
        JSONObject json = JSONFactoryUtil.createJSONObject();
        json.put("promotionString", "NOT_DEFINED");
        json.put("type", type);
        json.put("value", "0");
        json.put("valueString", "0");
        return json;
    }
}
