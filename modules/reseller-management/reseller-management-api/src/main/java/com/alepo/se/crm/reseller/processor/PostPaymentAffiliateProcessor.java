package com.alepo.se.crm.reseller.processor;

import java.text.DecimalFormat;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.RequestProcessor;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.model.Affiliates;
import com.alepo.product.ase.model.Payments;
import com.alepo.product.ase.model.impl.PaymentsImpl;
import com.alepo.product.ase.service.AffiliatesLocalServiceUtil;
import com.alepo.product.ase.service.CurrencyExchangeRatesLocalServiceUtil;
import com.alepo.product.ase.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.utils.UIHelper;
import com.liferay.counter.service.CounterLocalServiceUtil;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;

public class PostPaymentAffiliateProcessor extends RequestProcessor {

	private static Log logger = LogFactoryUtil.getLog(PostPaymentAffiliateProcessor.class);
	protected DecimalFormat df = new DecimalFormat(ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf").get("currencyFormat"));

	public PostPaymentAffiliateProcessor() throws AlepoCustomException 
	{
		super(null, false);
	}

	@Override
	public DelegateResponse processRequest(DelegateContext ctx) 
	{
		DelegateResponse response = DelegateResponse.createResponse();
		String operation = ctx.getOperationCode();

		String affiliateName = ctx.getStringValue("subscriberId");
		String transactionType = ctx.getStringValue("transactionType");
		double transactionAmount = Double.parseDouble(ctx.getStringValue("amount"));

		String defaultCurrency = ConfUtil.getInstance().getKeyValue("Constants", "CurrencyName", StringPool.BLANK);
		String paymentCurrency = (String) ctx.getValue("paymentCurrency", defaultCurrency);
		try 
		{
			Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateName);
			logger.info("Affiliate: " + affiliate);
			
			Payments payment = (Payments) UIHelper.getObject(ctx.getKeyparamMap(), PaymentsImpl.class);
			long pKey = CounterLocalServiceUtil.increment(Payments.class.getName());
			payment.setPrimaryKey(pKey);
			payment.setPaymentMethod(Integer.valueOf(ctx.getStringValue("paymentMethod")));
			payment.setUserIndex(affiliate.getUserIndex());
			JSONObject convertCurrency = CurrencyExchangeRatesLocalServiceUtil.convertCurrency(transactionAmount, paymentCurrency);
			logger.info("Converted Currency: " + convertCurrency);
			double amountToPost = Double.valueOf(convertCurrency.getString("totalForeignCurrencyCharge"));
			double amountToPostForUPB = Double.valueOf(convertCurrency.getString("totalAmountToPost"));
			float exchangeRate = Float.valueOf(convertCurrency.getString("exchangeRate"));
			payment.setAmount(amountToPost);
			payment.setPaymentCurrency(ctx.getStringValue("currency"));
			payment.setPaymentCurrencyRate(exchangeRate);
			
			String paymentNumber = null;
			try 
			{
				Payments addedPayment = PaymentsLocalServiceUtil.postPayment(payment, ctx.getStringValue("paymentReceiver"), ctx.getStringValue("description"), null, transactionType);
				paymentNumber = String.valueOf(addedPayment.getPaymentNumber());
				logger.info("Payment Logged: " + addedPayment);
			} 
			catch (PortalException e)
			{
				logger.info("Error while posting the payment");
				response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_POST_PAYMENT_TO_AFFILIATE_FAILED, "Error while posting the payment");
				e.printStackTrace();
			}
			
			if (transactionType.equalsIgnoreCase("Debit"))
	        {
				amountToPostForUPB = -amountToPostForUPB;
	        }
			
			double currentBalnce = affiliate.getUserPaymentBalance();
			double updatedBalance = GetterUtil.getDouble(df.format(currentBalnce + amountToPostForUPB), 0);
			
			affiliate.setUserPaymentBalance(updatedBalance);
			logger.info("Updated " + affiliateName + "'s user payment balance from " + currentBalnce + " to " + updatedBalance);
			AffiliatesLocalServiceUtil.updateAffiliates(affiliate);
			
			logger.info("Setting paymentNumber: " + paymentNumber);
			ctx.setValue("updatedUPB", updatedBalance);
			ctx.overRideOldObjectValue("oldObject", "");
			response.setValue("paymentNumber", paymentNumber);
			response.setStatusKey(operation, ResellerErrorCode.KEY_POST_PAYMENT_TO_AFFILIATE_SUCCESS, paymentNumber);
		}
		catch (AlepoCustomException e) 
		{
			logger.info("Error while fetching the payment object through context");
			response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_POST_PAYMENT_TO_AFFILIATE_FAILED, "Error while fetching the payment object through context");
			e.printStackTrace();
		} 
		catch (SystemException e) 
		{
			logger.info("Error while fetching or updating data through db");
			response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_POST_PAYMENT_TO_AFFILIATE_FAILED, "Error while fetching or updating data through db");
			e.printStackTrace();
		} 
		catch (AlepoRollBackException e) 
		{
			logger.info("Error while converting currency rates");
			response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_POST_PAYMENT_TO_AFFILIATE_FAILED, "Error while converting currency rates");
			e.printStackTrace();
		}
		return response;
	}
}
