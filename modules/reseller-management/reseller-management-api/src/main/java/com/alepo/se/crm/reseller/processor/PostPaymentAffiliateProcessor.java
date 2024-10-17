package com.alepo.se.crm.reseller.processor;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.billing.model.Payments;
import com.alepo.se.crm.billing.service.CurrencyExchangeRatesLocalServiceUtil;
import com.alepo.se.crm.billing.service.PaymentsLocalServiceUtil;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.DecimalFormat;


/**
 * Handles the processing of post-payment affiliate requests.
 *
 * This class is responsible for processing requests related to affiliates after payments
 * have been made. It extends RequestProcessorAbstract to inherit common request
 * processing capabilities and implements specific logic for post-payment affiliate
 * operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class PostPaymentAffiliateProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(PostPaymentAffiliateProcessor.class);
    /**
     * Decimal format instance for currency formatting. This field holds a DecimalFormat
     * initialized with the currency format specified in the application configuration,
     * which is used for formatting currency values consistently throughout the
     * application.
     *
     * @AIGeneratedComment.
     */
    protected DecimalFormat df = new DecimalFormat(ConfUtil.getInstance().getKeyValues("[Constants]", "admin.conf").get("currencyFormat"));


    /**
     * Constructor for PostPaymentAffiliateProcessor. Initializes the processor for
     * handling post-payment affiliate operations. It may throw an AlepoCustomException if
     * an error occurs during initialization.
     *
     * @throws AlepoCustomException if initialization fails.
     *
     * @AIGeneratedComment.
     */
    public PostPaymentAffiliateProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response. This method takes a
     * DelegateContext object containing request data and delegates the processing to the
     * appropriate method based on the request type. It then constructs and returns a
     * DelegateResponse object containing the outcome of the request processing.
     *
     * @param ctx The context of the delegate request containing input data.
     * @return A DelegateResponse object representing the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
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
            Payments payment = (Payments) UIHelper.getObject(ctx.getKeyparamMap(), UIHelper.returnEntityIMPL(Payments.class));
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
                Payments addedPayment = PaymentsLocalServiceUtil.postPayment(payment, ctx.getStringValue("paymentReceiver"),
                        ctx.getStringValue("description"), null, transactionType);
                paymentNumber = String.valueOf(addedPayment.getPaymentNumber());
                logger.info("Payment Logged: " + addedPayment);
            }
            catch (PortalException e)
            {
                logger.info("Error while posting the payment");
                response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_POST_PAYMENT_TO_AFFILIATE_FAILED,
                        "Error while posting the payment");
                logger.error("Error occurred: " + e.getMessage());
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
        catch (AlepoCustomException | ClassNotFoundException e)
        {
            logger.info("Error while fetching the payment object through context");
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_POST_PAYMENT_TO_AFFILIATE_FAILED,
                    "Error while fetching the payment object through context");
            logger.error("Error occurred: " + e.getMessage());
        }
        catch (SystemException e)
        {
            logger.info("Error while fetching or updating data through db");
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_POST_PAYMENT_TO_AFFILIATE_FAILED,
                    "Error while fetching or updating data through db");
            logger.error("Error occurred: " + e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger.info("Error while converting currency rates");
            response.setStatusKey(ctx.getOperationCode(), ResellerErrorCode.KEY_POST_PAYMENT_TO_AFFILIATE_FAILED,
                    "Error while converting currency rates");
            logger.error("Error occurred: " + e.getMessage());
        }
        return response;
    }
}
