package com.alepo.se.crm.subscriber.activity.processor.credittransfer;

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
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * The GiftCreditFacade class provides a unified interface for managing gift credits.
 *
 * It encapsulates the business logic related to gift credit operations such as issuing,
 * redeeming, and querying gift credit balances. This facade serves as an intermediary
 * between the system's user interface and the underlying gift credit management services.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class GiftCreditFacade
{

    final private String operation;
    final private AlepoRESTClient restClient;
    final private ProvisioningTargets provisioningTargets;
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    private String pcrfDataBank = ConfUtil.getInstance().getKeyValue("Misc", "PCRFDataBank", "Message.properties");


    /**
     * Constructs a new GiftCreditFacade with the specified operation code. This
     * constructor initializes the facade with the operation code that will dictate the
     * behavior of the gift credit process.
     *
     * @param operationCode The operation code to initialize the facade with.
     * @throws AlepoCustomException If there is an exception during the initialization.
     *
     * @AIGeneratedComment.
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
     * Processes a gift credit request using the provided DelegateContext. This public
     * method orchestrates the gifting of credit by gathering necessary details,
     * validating them, and executing the credit operation. It handles exceptions that may
     * arise during the process.
     *
     * @param ctx The context containing information required for the gift credit
     *            operation.
     * @return A DelegateResponse object representing the outcome of the gift credit
     *         process.
     * @throws AlepoCustomException If there is a custom exception during processing.
     * @throws NumberFormatException If there is an issue with number conversion.
     * @throws PortalException If a portal-specific exception occurs.
     * @throws SystemException If a system-level exception is encountered.
     *
     * @AIGeneratedComment.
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
        if (ctx.containsKey("isParent"))
            giftCreditJSON.put("isParent", String.valueOf(ctx.getValue("isParent")));
        if (ctx.containsKey("enableRecurring"))
            giftCreditJSON.put("enableRecurring", 0);
        else if (ctx.containsKey("isRecurring"))
            giftCreditJSON.put("enableRecurring", String.valueOf(ctx.getValue("isRecurring")));
        logger_.debug("JSONSTRING" + giftCreditJSON.toString());
        return executeGiftCredit(giftCreditJSON);
    }


    /**
     * Executes the gift credit operation based on the provided JSON object. This method
     * processes the giftCreditJSON to perform the credit operation and returns a response
     * indicating the outcome of the operation.
     *
     * @param giftCreditJSON The JSON object containing gift credit details.
     * @return The response of the gift credit operation.
     * @throws AlepoCustomException If there is an issue executing the gift credit.
     *
     * @AIGeneratedComment.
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


    /**
     * Incorporates data pass details into the REST client using the DelegateContext. The
     * method fetches data pass information from the context and assembles a JSONObject
     * that will be utilized by the REST client for managing data passes.
     *
     * @param ctx The context with data pass information.
     * @return A JSONObject containing data pass details.
     *
     * @AIGeneratedComment.
     */
    private JSONObject addDataPassesToRestClient(DelegateContext ctx)
            throws AlepoCustomException, NumberFormatException, PortalException, SystemException
    {
        String valueOf = String.valueOf(ctx.getValue("bankTypeToCredit"));
        JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
        JSONArray ja = JSONFactoryUtil.createJSONArray();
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
            JSONObject jo = JSONFactoryUtil.createJSONObject();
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
        jsonObject.put("transactionId", UIHelper.getNonNullStringValue(MDCHelper.get("RequestId")));
        if (StringUtils.isNotBlank(ConfUtil.getInstance().getKeyValue("GiftDataPass", "validityDays", "Message.properties")))
        {
            jsonObject.put("validity", (validity * 86400));
        }
        return jsonObject;
    }


    /**
     * Adds OCS bank details to the REST client from the DelegateContext. This method
     * retrieves OCS bank information from the context and prepares a JSONObject for the
     * REST client to handle bank-related actions.
     *
     * @param ctx The context containing the OCS bank details.
     * @return A JSONObject with the OCS bank information.
     *
     * @AIGeneratedComment.
     */
    // This function will return JSON Object for gift OCS bank
    private JSONObject addOcsBankToRestClient(DelegateContext ctx)
            throws AlepoCustomException, NumberFormatException, PortalException, SystemException
    {
        String valueOf = String.valueOf(ctx.getValue("bankTypeToCredit"));
        JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
        //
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
        jsonObject.put("transactionId", UIHelper.getNonNullStringValue(MDCHelper.get("RequestId")));
        putServiceIdentifiersInJsonObject(ctx, jsonObject);
        logger_.debug("ocsBankList : " + jsonObject.toString());
        //
        return jsonObject;
    }


    /**
     * Adds accumulator information to the REST client from the DelegateContext. This
     * method extracts accumulator data from the context and constructs a JSONObject to be
     * used by the REST client for operations related to accumulators.
     *
     * @param ctx The context containing the accumulator data.
     * @return A JSONObject populated with accumulator information.
     *
     * @AIGeneratedComment.
     */
    // This function will return JSON Object for Data Accumulator
    private JSONObject addAccumulatorsToRestClient(DelegateContext ctx)
            throws AlepoCustomException, NumberFormatException, PortalException, SystemException
    {
        String valueOf = String.valueOf(ctx.getValue("bankTypeToCredit"));
        JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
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
        jsonObject.put("transactionId", UIHelper.getNonNullStringValue(MDCHelper.get("RequestId")));
        logger_.debug("AccumulatorsList : " + jsonObject.toString());
        return jsonObject;
    }


    /**
     * Computes the total gift credit amount based on credited volume and commission. This
     * method takes into account the type of commission and applies it to the volume
     * credited to determine the total gift credit amount.
     *
     * @param volumeCredited The volume that has been credited as a gift.
     * @param dataCommission The commission rate for the data.
     * @param dataCommissionType The type of commission (e.g., percentage, flat rate).
     * @return The total gift credit calculated.
     *
     * @AIGeneratedComment.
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


    /**
     * Calculates the percentage of the volume deducted. This method takes the deducted
     * volume and applies the specified percentage to compute the resulting value.
     *
     * @param volumeDeducted The volume that has been deducted.
     * @param percentage The percentage to apply to the deducted volume.
     * @return The calculated percentage of the deducted volume.
     *
     * @AIGeneratedComment.
     */
    private double calculatePercentage(double volumeDeducted, double percentage)
    {
        return ((volumeDeducted * percentage) / 100);
    }


    /**
     * Inserts service identifiers from the DelegateContext into the provided JSONObject.
     * It retrieves relevant identifiers like service ID or account number from the
     * context and adds them to the jsonObject for identification purposes in subsequent
     * operations.
     *
     * @param ctx The context containing the service identifiers.
     * @param jsonObject The JSON object to be enhanced with service identifiers.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Populates the given JSONObject with comments extracted from the DelegateContext.
     * This method iterates through the context's comments and adds them to the
     * giftCreditJSON object for further processing or logging.
     *
     * @param giftCreditJSON The JSON object to populate with comments.
     * @param ctx The context containing the comments to extract.
     *
     * @AIGeneratedComment.
     */
    private void putCommentsFromContext(JSONObject giftCreditJSON, DelegateContext ctx)
    {
        giftCreditJSON.put("comments", ctx.getValue("comments", "Gift Transfer done"));
    }
}
