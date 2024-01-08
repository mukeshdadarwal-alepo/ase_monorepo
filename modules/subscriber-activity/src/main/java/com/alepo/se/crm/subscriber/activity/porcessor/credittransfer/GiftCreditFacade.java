package com.alepo.se.crm.subscriber.activity.porcessor.credittransfer;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.pc.model.CreditTransferPolicy;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.rc.model.BankTypes;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.rc.utils.DataConversionUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.MDC;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;


// TODO: Auto-generated Javadoc
/**
 * The class GiftCreditFacade allows to perform GiftCredit Operation.
 */
public class GiftCreditFacade
{

    /** The operation. */
    final private String operation;
    /** The rest client. */
    final private AlepoRESTClient restClient;
    /** The provisioning targets. */
    final private ProvisioningTargets provisioningTargets;
    /** The logger_. */
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    private String pcrfDataBank = ConfUtil.getInstance().getKeyValue("Misc", "PCRFDataBank", "Message.properties");


    /**
     * Instantiates a new GiftCreditFacade account facade.
     * 
     * @param operationCode the operation code
     * @throws AlepoCustomException the alepo custom exception
     */
    public GiftCreditFacade(String operationCode) throws AlepoCustomException
    {
        this.operation = operationCode;
        try
        {
            provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets("FFM");
            restClient = ProvisioningHelper.getProvisioningRestClient(provisioningTargets);
        }
        catch (SystemException e)
        {
            logger_.error("Error occurred while instantiating restclient " + e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_INITIATE_RECHARGE_CLIENT, e);
        }
        catch (NoSuchProvisioningTargetsException e)
        {
            logger_.error("End point URL is not configured in the provisioning target for restclient is " + e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_INITIATE_RECHARGE_CLIENT, e);
        }
    }


    /**
     * GiftCredit the account using offer id.
     * 
     * @param ctx the ctx
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     * @throws SystemException
     * @throws PortalException
     * @throws NumberFormatException
     */
    public DelegateResponse giftCredit(DelegateContext ctx) throws AlepoCustomException, NumberFormatException, PortalException, SystemException
    {
        // addParametersToRestClient(ctx);
        JSONObject giftCreditJSON;
        String[] bankTypeToCredit = String.valueOf(ctx.getValue("bankTypeToCredit")).split(";;");
        if (bankTypeToCredit[0].equalsIgnoreCase(pcrfDataBank))
        {
            // if allowance type is datapass than bankTypeToCredit contains datapassId and
            // dataPass Name
            if (bankTypeToCredit != null && bankTypeToCredit.length >= 5)
            {
                giftCreditJSON = addDataPassesToRestClient(ctx);
            }
            else
            {
                giftCreditJSON = addAccumulatorsToRestClient(ctx);
            }
        }
        else
        {
            giftCreditJSON = addOcsBankToRestClient(ctx);
        }
        putCommentsFromContext(giftCreditJSON, ctx);
        try
        {
            if (ctx.containsKey("isParent"))
                giftCreditJSON.put("isParent", String.valueOf(ctx.getValue("isParent")));
            if (ctx.containsKey("enableRecurring"))
                giftCreditJSON.put("enableRecurring", 0);
            else if (ctx.containsKey("isRecurring"))
                giftCreditJSON.put("enableRecurring", String.valueOf(ctx.getValue("isRecurring")));
        }
        catch (JSONException e)
        {
            logger_.error(e);
        }
        logger_.debug("JSONSTRING" + giftCreditJSON.toString());
        return executeGiftCredit(giftCreditJSON);
    }


    /**
     * Executes the GiftCredit.
     * 
     * @param giftCreditJSON
     * 
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    private DelegateResponse executeGiftCredit(JSONObject giftCreditJSON) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        logger_.info("URLString: " + provisioningTargets.getWebServiceEndPoint());
        RestResponse restResponse = restClient.postFFM(provisioningTargets.getWebServiceEndPoint(), giftCreditJSON);
        int statusCode = restResponse.getStatusCode();
        String statusMessage = StringPool.BLANK;
        logger_.info("statusCode in: " + statusCode);
        if (statusCode == 200 || statusCode == 0)
        {
            statusMessage = GetterUtil.getString(restResponse.getStatusMessage(), StringPool.BLANK);
            logger_.debug("Operation successful : " + statusMessage);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        else if (statusCode == 400)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_FOR_TARGET_MISSING, statusMessage);
        }
        else if (statusCode == 401)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_AUTHENTICATION_FAILURE, statusMessage);
        }
        else if (statusCode == 404)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_TARGET_SYSTEM_NOT_AVAILABLE, statusMessage);
        }
        else if (statusCode == 500)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_TARGET_SYSTEM_ERROR, statusMessage);
        }
        else
        {
            logger_.error("Failed StatusCode : " + statusCode);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_CREDIT_TRANSFER, statusMessage);
        }
        return response;
    }


    private JSONObject addDataPassesToRestClient(DelegateContext ctx)
            throws AlepoCustomException, NumberFormatException, PortalException, SystemException
    {
        String valueOf = String.valueOf(ctx.getValue("bankTypeToCredit"));
        JSONObject jsonObject = new JSONObject();
        JSONArray ja = new JSONArray();
        try
        {
            logger_.debug("DataPass rawString : " + valueOf);
            CreditTransferPolicy creditTransferPolicy = (CreditTransferPolicy) ctx.getValue(CreditTransferPolicy.class.getName());
            double dataCommission = creditTransferPolicy.getDataCommission();
            double transferFee = GetterUtil.getDouble(String.valueOf(ctx.getValue("chargeAmount")));
            String dataCommissionUnit = creditTransferPolicy.getDataCommissionUnit();
            int dataCommissionType = creditTransferPolicy.getDataCommissionType();
            int transferType = creditTransferPolicy.getChargeAmountType();
            if (dataCommissionUnit.equalsIgnoreCase("MB") && dataCommissionType == 0)
            {
                dataCommission = DataConversionUtil.getInstance().convertMBintoBytes(dataCommission);
                logger_.debug("After MB to Byte conversion of dataCommission : " + dataCommission);
            }
            Long validity = GetterUtil.getLong(ConfUtil.getInstance().getKeyValue("GiftDataPass", "validityDays", "Message.properties"));
            logger_.debug("validity: " + ConfUtil.getInstance().getKeyValue("GiftDataPass", "validityDays", "Message.properties"));
            String[] dataPassList = valueOf.split(",");
            for (String dataPass : dataPassList)
            {
                logger_.debug("Datapass String : " + dataPass);
                JSONObject jo = new JSONObject();
                String[] dataPassParameters = dataPass.split(";;");
                if (dataPassParameters != null && dataPassParameters.length >= 5 && dataPassParameters[0].equalsIgnoreCase(pcrfDataBank))
                {
                    double volumeCredited = Double.parseDouble(dataPassParameters[1]);
                    volumeCredited = calculateTotalGiftCredit(volumeCredited, dataCommission, dataCommissionType);
                    jo.put("volumeCredited", (long) volumeCredited);
                    jo.put("volumeDeducted", Long.valueOf(dataPassParameters[1]));
                    jo.put("passName", dataPassParameters[3]);
                    jo.put("passId", Long.valueOf(dataPassParameters[4]));
                }
                ja.put(jo);
                logger_.debug("datapass : " + jo.toString());
            }
            logger_.debug("datapassList : " + ja.toString());
            jsonObject.put("dataPasses", ja);
            jsonObject.put("definition", "GiftDataCredit");
            jsonObject.put("gifteeSubscriberId", ctx.getValue("gifteeSubscriberId"));
            jsonObject.put("gifterSubscriberId", ctx.getValue("subscriberId"));
            jsonObject.put("transferFee", transferFee);
            jsonObject.put("transactionId", UIHelper.getNonNullStringValue(MDC.get("RequestId")));
            if (StringUtils.isNotBlank(ConfUtil.getInstance().getKeyValue("GiftDataPass", "validityDays", "Message.properties")))
            {
                jsonObject.put("validity", (validity * 86400));
            }
        }
        catch (JSONException e)
        {
            e.printStackTrace();
        }
        return jsonObject;
    }


    // This function will return JSON Object for gift OCS bank
    private JSONObject addOcsBankToRestClient(DelegateContext ctx)
            throws AlepoCustomException, NumberFormatException, PortalException, SystemException
    {
        String valueOf = String.valueOf(ctx.getValue("bankTypeToCredit"));
        JSONObject jsonObject = new JSONObject();
        try
        {
            logger_.debug("OCS Bank: " + valueOf);
            CreditTransferPolicy creditTransferPolicy = (CreditTransferPolicy) ctx.getValue(CreditTransferPolicy.class.getName());
            double dataCommission = creditTransferPolicy.getDataCommission();
            double transferFee = GetterUtil.getDouble(String.valueOf(ctx.getValue("chargeAmount")));
            String dataCommissionUnit = creditTransferPolicy.getDataCommissionUnit();
            int dataCommissionType = creditTransferPolicy.getDataCommissionType();
            if (dataCommissionUnit.equalsIgnoreCase("MB") && dataCommissionType == 0)
            {
                dataCommission = DataConversionUtil.getInstance().convertMBintoBytes(dataCommission);
                logger_.debug("After MB to Byte conversion of dataCommission : " + dataCommission);
            }
            String[] ocsBankList = valueOf.split(",");
            for (String ocsBank : ocsBankList)
            {
                logger_.debug("OCS Bank String : " + ocsBank);
                String[] ocsBankParameters = ocsBank.split(";;");
                if (ocsBankParameters != null && !ocsBankParameters[0].equalsIgnoreCase(pcrfDataBank))
                {
                    double volumeDeducted = Double.parseDouble(ocsBankParameters[1]);
                    BankTypes bankType = BankTypesLocalServiceUtil.getBankType(ocsBankParameters[0]);
                    // dataCommission is added only for data bank i.e.BankCategory=3
                    // dataCommissionType 0 = flat and 1= Percentage
                    if (bankType.getBankCategory() == 3 && dataCommissionType == 0)
                    {
                        volumeDeducted = (volumeDeducted + dataCommission);
                    }
                    else if (bankType.getBankCategory() == 3 && dataCommissionType == 1)
                    {
                        volumeDeducted = calculatePercentage(volumeDeducted, dataCommission) + volumeDeducted;
                    }
                    jsonObject.put("transactionValue", volumeDeducted);
                    jsonObject.put("bankName", ocsBankParameters[0]);
                }
            }
            jsonObject.put("definition", "GiftCallingMinutes");
            jsonObject.put("transferFee", transferFee);
            jsonObject.put("gifteeSubscriberId", ctx.getValue("gifteeSubscriberId"));
            jsonObject.put("gifterSubscriberId", ctx.getValue("subscriberId"));
            jsonObject.put("transactionId", UIHelper.getNonNullStringValue(MDC.get("RequestId")));
            putServiceIdentifiersInJsonObject(ctx, jsonObject);
            logger_.debug("ocsBankList : " + jsonObject.toString());
        }
        catch (JSONException e)
        {
            logger_.error(e);
            logger_.debug("Fail to create JSON object : " + e.getCause());
        }
        return jsonObject;
    }


    // This function will return JSON Object for Data Accumulator
    private JSONObject addAccumulatorsToRestClient(DelegateContext ctx)
            throws AlepoCustomException, NumberFormatException, PortalException, SystemException
    {
        String valueOf = String.valueOf(ctx.getValue("bankTypeToCredit"));
        JSONObject jsonObject = new JSONObject();
        try
        {
            logger_.debug("Accumulators rawString : " + valueOf);
            CreditTransferPolicy creditTransferPolicy = (CreditTransferPolicy) ctx.getValue(CreditTransferPolicy.class.getName());
            double dataCommission = creditTransferPolicy.getDataCommission();
            double transferFee = GetterUtil.getDouble(String.valueOf(ctx.getValue("chargeAmount")));
            String dataCommissionUnit = creditTransferPolicy.getDataCommissionUnit();
            int dataCommissionType = creditTransferPolicy.getDataCommissionType();
            if (dataCommissionUnit.equalsIgnoreCase("MB") && dataCommissionType == 0)
            {
                dataCommission = DataConversionUtil.getInstance().convertMBintoBytes(dataCommission);
                logger_.debug("After MB to Byte conversion of dataCommission : " + dataCommission);
            }
            String[] accumulatorsList = valueOf.split(",");
            for (String accumulators : accumulatorsList)
            {
                logger_.debug("Accumulator String : " + accumulators);
                String[] accumulatorsParameters = accumulators.split(";;");
                if (accumulatorsParameters != null && accumulatorsParameters[0].equalsIgnoreCase(pcrfDataBank))
                {
                    double volumeCredited = Double.parseDouble(accumulatorsParameters[1]);
                    volumeCredited = calculateTotalGiftCredit(volumeCredited, dataCommission, dataCommissionType);
                    jsonObject.put("volumeCredited", (long) volumeCredited);
                    jsonObject.put("volumeDeducted", (long) Double.parseDouble(accumulatorsParameters[1]));
                }
            }
            jsonObject.put("definition", "GiftDataAccumulator");
            jsonObject.put("gifteeSubscriberId", ctx.getValue("gifteeSubscriberId"));
            jsonObject.put("gifterSubscriberId", ctx.getValue("subscriberId"));
            jsonObject.put("giftToken", "CRMTOKEN");
            jsonObject.put("transferFee", transferFee);
            jsonObject.put("transactionId", UIHelper.getNonNullStringValue(MDC.get("RequestId")));
            logger_.debug("AccumulatorsList : " + jsonObject.toString());
        }
        catch (JSONException e)
        {
            logger_.error(e);
            logger_.debug("Fail to create JSON object : " + e.getCause());
        }
        return jsonObject;
    }


    /**
     * Return total data to be gifted.
     * 
     * @param volumeDeducted
     * @param percentage
     * @return
     */
    private double calculateTotalGiftCredit(double volumeCredited, double dataCommission, int dataCommissionType)
    {
        // dataCommissionType 0 = flat and 1= Percentage
        logger_.debug("volumeDedited : " + volumeCredited);
        double creditVolume = volumeCredited;
        double commissionData = dataCommission;
        if (dataCommissionType == 0)
        {
            logger_.debug("dataCommissionType : " + dataCommissionType);
        }
        else
        {
            commissionData = calculatePercentage(creditVolume, commissionData);
        }
        creditVolume = (creditVolume - commissionData);
        logger_.debug("volumeCredited : " + creditVolume + ",dataCommission:" + commissionData);
        return creditVolume;
    }


    private double calculatePercentage(double volumeDeducted, double percentage)
    {
        return ((volumeDeducted * percentage) / 100);
    }


    private void putServiceIdentifiersInJsonObject(DelegateContext ctx, JSONObject jsonObject)
            throws JSONException, NoSuchSubscriberException, PortalException, SystemException
    {
        if (ctx.containsKey("gifterServiceIdentifierKey") && ctx.containsKey("gifteeServiceIdentifierKey"))
        {
            jsonObject.put("gifterServiceIdentifierKey", ctx.getStringValue("gifterServiceIdentifierKey"));
            jsonObject.put("gifterServiceIdentifierValue", ctx.getStringValue("gifterServiceIdentifierValue"));
            jsonObject.put("gifteeServiceIdentifierKey", ctx.getStringValue("gifteeServiceIdentifierKey"));
            jsonObject.put("gifteeServiceIdentifierValue", ctx.getStringValue("gifteeServiceIdentifierValue"));
        }
        else
        {
            Subscriber gifterSubscriber = SubscriberLocalServiceUtil.getSubscriber(String.valueOf(ctx.getValue("subscriberId")));
            List<SubscriptionIdentifier> gifterIdentifierList = SubscriptionIdentifierLocalServiceUtil
                    .getBySubscriberIndex(gifterSubscriber.getSubscriberIndex());
            if (!gifterIdentifierList.isEmpty())
            {
                jsonObject.put("gifterServiceIdentifierKey", gifterIdentifierList.get(0).getIdentifierKey());
                jsonObject.put("gifterServiceIdentifierValue", gifterIdentifierList.get(0).getIdentifierValue());
            }
            Subscriber gifteeSubscriber = SubscriberLocalServiceUtil.getSubscriber(String.valueOf(ctx.getValue("gifteeSubscriberId")));
            List<SubscriptionIdentifier> gifteeIdentifierList = SubscriptionIdentifierLocalServiceUtil
                    .getBySubscriberIndex(gifteeSubscriber.getSubscriberIndex());
            if (!gifteeIdentifierList.isEmpty())
            {
                jsonObject.put("gifteeServiceIdentifierKey", gifteeIdentifierList.get(0).getIdentifierKey());
                jsonObject.put("gifteeServiceIdentifierValue", gifteeIdentifierList.get(0).getIdentifierValue());
            }
        }
    }


    private void putCommentsFromContext(JSONObject giftCreditJSON, DelegateContext ctx)
    {
        try
        {
            giftCreditJSON.put("comments", ctx.getValue("comments", "Gift Transfer done"));
        }
        catch (JSONException je)
        {
            logger_.error(je);
            logger_.debug("Fail to put comments in  JSON object : " + je.getCause());
        }
    }
}
