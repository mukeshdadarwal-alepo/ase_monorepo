/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.porcessor.paymentpromotion;

import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.alepo.product.ase.NoSuchPaymentPromotionPolicyException;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.model.PaymentPromotionPolicy;
import com.alepo.product.ase.model.PaymentPromotionPolicyDetail;
import com.alepo.product.ase.service.PaymentPromotionPolicyDetailLocalServiceUtil;
import com.alepo.product.ase.service.PaymentPromotionPolicyLocalServiceUtil;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.StringPool;


/**
 * @author alepo
 *
 */
public class PaymentPromotionHelper
{

    private static Log logger = LogFactoryUtil.getLog(PaymentPromotionHelper.class);
    protected Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    protected String currencySymbol = constantsMap.get("CurrencySymbol");
    protected DecimalFormat decimalFormat = new DecimalFormat(constantsMap.get("currencyFormat"));


    public boolean isPaymentPromotionExist(int paymentMethod)
    {
        try
        {
            return PaymentPromotionPolicyLocalServiceUtil.isPaymentPromotionPolicyAvailable(paymentMethod);
        }
        catch (SystemException e)
        {
            logger.error(e);
            logger.debug("No such policy definde");
        }
        catch (NoSuchPaymentPromotionPolicyException noObjectExp)
        {
            logger.debug("No such payment promotion policy defined.");
        }
        return false;
    }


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
        catch (SystemException e)
        {
            logger.error(e);
            logger.debug("No such policy definde");
        }
        catch (NoSuchPaymentPromotionPolicyException noObjectExp)
        {
            logger.debug("No such payment promotion policy defined.");
        }
        return flag;
    }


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


    private JSONObject getFlatBaseJSON(PaymentPromotionPolicyDetail promotionDetail)
    {
        return getJSON("Cashback", promotionDetail.getCashback());
    }


    private JSONObject getPercentageBaseJSON(PaymentPromotionPolicyDetail promotionDetail, double amount)
    {
        double percentValue = 0;
        percentValue = amount * (promotionDetail.getCashback() / 100);
        return getJSON("Cashback", Double.parseDouble(decimalFormat.format(percentValue)));
    }


    private JSONObject getRewardPointsBaseJSON(PaymentPromotionPolicyDetail promotionDetail, double amount)
    {
        long rewardPoints = 0;
        Double calValue = (amount / promotionDetail.getMinAmount());
        rewardPoints = calValue.longValue() * promotionDetail.getRewardPoints();
        return getJSON("RewardPoints", rewardPoints);
    }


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
