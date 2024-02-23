/**
 * 
 */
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
 * @author kailas.chougule
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class DebitBalanceBasedOnPCOfferProcessor extends RequestProcessorAbstract
{

    protected final Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Instantiates a debit balance based on PC offer processor.
     * 
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public DebitBalanceBasedOnPCOfferProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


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
                if(isCreditLineFeaturesConfigured)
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
     * 
     * 
     * @param ctx
     * @param dataJSONObj
     * @param skipPayment
     * @param isCreditLineFeaturesFound
     * @return
     * @throws AlepoCustomException
     * @throws JSONException
     */
    private DelegateResponse doDebitOperation(DelegateContext ctx, JSONObject dataJSONObj, boolean isCreditLineFeaturesFound)
            throws SystemException,PortalException,AlepoCustomException, JSONException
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
