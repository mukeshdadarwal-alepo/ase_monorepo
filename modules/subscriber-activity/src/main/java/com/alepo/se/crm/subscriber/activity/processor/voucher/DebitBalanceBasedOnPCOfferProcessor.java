package com.alepo.se.crm.subscriber.activity.processor.voucher;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.json.JSONException;
import com.liferay.portal.kernel.json.JSONObject;


/**
 * Handles the processing of debit balance operations based on product catalog offers.
 * This class extends RequestProcessorAbstract to provide the necessary functionality to
 * process debit requests. It is responsible for orchestrating the validation, pricing,
 * and transactional operations associated with a debit request.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DebitBalanceBasedOnPCOfferProcessor extends RequestProcessorAbstract
{

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Constructor for DebitBalanceBasedOnPCOfferProcessor. Initializes a new instance of
     * the processor responsible for debit operations based on product catalog offers.
     *
     * @throws AlepoCustomException if there is an error during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public DebitBalanceBasedOnPCOfferProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request using the provided DelegateContext. This method
     * forms the core of handling and executing the debit operation based on a product
     * catalog offer.
     *
     * @param ctx The DelegateContext containing all the necessary information to process
     *            the request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            JSONObject dataJSONObj = getPCOfferById(ctx);
            if (!ctx.containsKey("isDebitAffiliateWallet"))
            {
                boolean isCreditLineFeaturesConfigured = validateFeaturesJSONObject(dataJSONObj);
                if (isCreditLineFeaturesConfigured)
                {
                    ctx.setValue("isCreditLineRecharge", true);
                }
                response = doDebitOperation(ctx, dataJSONObj, isCreditLineFeaturesConfigured);
            }
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error while refilling with offers " + e);
            response.setStatus(e);
        }
        catch (JSONException e)
        {
            logger_.error("Error while refilling with offers " + e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_OFFER_LIST);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_OFFER_LIST);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_OFFER_LIST);
        }
        return response;
    }


    /**
     * Extracts the price of an offer from the provided JSON object.
     *
     * @param dataJSONObj The JSONObject containing the offer details.
     * @return The price of the offer as a double.
     * @throws AlepoCustomException if there is an error extracting the price from the
     *             JSON object.
     *
     * @AIGeneratedComment.
     */
    private double getOfferPrice(JSONObject dataJSONObj) throws AlepoCustomException
    {
        try
        {
            double offerPrice = GetterUtil.getDouble((dataJSONObj.getString("price")));
            return offerPrice;
        }
        catch (JSONException e)
        {
            logger_.error("Failed to offer price : " + e.getMessage());
            throw new AlepoCustomException(SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_OFFER_LIST);
        }
    }


    /**
     * Validates the features within the provided JSON object.
     *
     * @param dataJSONObj The JSONObject to validate for the presence and correctness of
     *            features.
     * @return True if the features are valid, false otherwise.
     * @throws JSONException if there is an error in the JSON processing while validating
     *             the features.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unchecked")
    private boolean validateFeaturesJSONObject(JSONObject dataJSONObj) throws JSONException
    {
        try
        {
            List<String> creditLineFeatures = Arrays.asList(SystemConfigurationsLocalServiceUtil.get("CreditLineFeatures", "").split(","));
            logger.info("CreditLineFeatures configuration : " + creditLineFeatures);
            JSONObject features = dataJSONObj.getJSONObject("features");
            logger.debug("features:" + features);
            Iterator<String> keys = features.keys();
            logger.info("PCOffer keys : " + keys);
            while (keys.hasNext())
            {
                String offerKey = keys.next();
                if (creditLineFeatures.contains(offerKey))
                {
                    logger.info("PCOffer configuration found : " + offerKey);
                    return true;
                }
            }
        }
        catch (SystemException e)
        {
            logger.error("Failed to get CreditLineFeatures system configuration : " + e.getMessage());
        }
        return false;
    }


    /**
     * Performs a debit operation based on the provided context and data. This method also
     * takes into account whether credit line features are found as part of the operation.
     *
     * @param ctx The DelegateContext containing the necessary information to perform the
     *            debit operation.
     * @param dataJSONObj The data object containing the transaction details.
     * @param isCreditLineFeaturesFound A boolean indicating if credit line features are
     *            present in the operation.
     * @return A DelegateResponse object containing the result of the debit operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse doDebitOperation(DelegateContext ctx, JSONObject dataJSONObj, boolean isCreditLineFeaturesFound)
            throws SystemException, PortalException, AlepoCustomException, JSONException
    {
        DelegateResponse response = new DelegateResponse();
        boolean skipPayment = false;
        if (ctx.containsKey("skipPayment"))
        {
            logger.info("skipPayment value : " + ctx.getValue("skipPayment"));
            skipPayment = GetterUtil.getBoolean(ctx.getValue("skipPayment").toString(), false);
        }
        double offerPrice = getOfferPrice(dataJSONObj);
        String debitOperationCode = "debitAccount";
        if (isCreditLineFeaturesFound)
        {
            debitOperationCode = "debitBalance";
        }
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        List<BankInstances> walletBanks = subscriber.fetchWalletBanks();
        logger.info("walletBanks before " + walletBanks);
        if (!walletBanks.isEmpty())
        {
            BankInstances bankInstances = walletBanks.get(0);
            double subscriberBalance = bankInstances.getBalance();
            ctx.setValue("oldMainWalletBalance", String.valueOf(subscriberBalance));
        }
        if (offerPrice > 0 && skipPayment == false)
        {
            String debitRemark = "Recharge payment for offer " + dataJSONObj.getString("name");
            if (dataJSONObj.getString("description").length() > 0)
            {
                debitRemark += "(" + dataJSONObj.getString("description") + ")";
            }
            logger.info("debitOperationCode is : " + debitOperationCode + " debitRemark : " + debitRemark);
            DelegateResponse debitResponse = new DelegateResponse();
            DelegateContext debitContext = new DelegateContext();
            debitContext.setOperationCode(debitOperationCode);
            debitContext.putHTTPParameterMap(ctx.getHTTPParameterMap());
            debitContext.setValue("Charge", String.valueOf(offerPrice));
            debitContext.setValue("GLCode", "500");
            debitContext.setValue("Remark", debitRemark);
            debitResponse = DelegateHandler.getInstance().process(debitContext);
            logger.info("response : " + debitResponse);
            ctx.setValue("skipPayment", "true");
            logger.info("StatusKey............. : " + debitResponse.getStatusKey() + " : " + debitResponse.getStatusMessage() + " StatusCode:"
                    + debitResponse.getStatusCode());
            if (debitResponse.getStatusCode() != 0)
            {
                response.setStatus(new AlepoCustomException(debitOperationCode, SubscriberActivityErrorKeys.KEY_INSUFFICIENT_BALANCE,
                        debitResponse.getStatusMessage()));
            }
            else
                response = debitResponse;
        }
        else
        {
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        return response;
    }


    /**
     * Retrieves the product catalog offer associated with the given context by its ID.
     *
     * @param ctx The DelegateContext containing the necessary information to retrieve the
     *            offer.
     * @return A JSONObject representing the product catalog offer.
     * @throws AlepoCustomException if there is an issue retrieving the offer from the
     *             context.
     *
     * @AIGeneratedComment.
     */
    private JSONObject getPCOfferById(DelegateContext ctx) throws AlepoCustomException
    {
        JSONObject dataJSONObj = null;
        try
        {
            ListOfferFacade offerFacade = new ListOfferFacade(ctx.getOperationCode());
            String offerId = ctx.getStringValue("offerId");
            logger.info("Offer id : " + offerId);
            dataJSONObj = offerFacade.listDataByOfferId(offerId);
            if (dataJSONObj == null)
            {
                throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_NO_OFFER_FOUND);
            }
            ctx.setValue("pcOfferJSON", dataJSONObj.toString());
        }
        catch (AlepoCustomException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_NO_OFFER_FOUND);
        }
        return dataJSONObj;
    }
}
