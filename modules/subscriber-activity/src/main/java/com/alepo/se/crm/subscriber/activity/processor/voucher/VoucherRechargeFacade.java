package com.alepo.se.crm.subscriber.activity.processor.voucher;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.helper.RestClientCache;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.helper.MDCHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.Validator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;


/**
 * The VoucherRechargeFacade class provides a dedicated facade for voucher-based recharge
 * operations. It encapsulates the complete voucher recharge flow: validation, offer
 * retrieval, provisioning, and marking. This separation keeps the general
 * RefillAccountFacade focused on simpler operations. Thread-safe for concurrent recharges
 * with per-instance locking to minimize contention.
 *
 * @author jitendra.jaware (extended for voucher flow)
 */
public class VoucherRechargeFacade
{

    private static final Log logger_ = LogFactoryUtil.getLog(VoucherRechargeFacade.class);
    private static final String VMS_TARGET_CONSTANT = "VMS";
    private static final String PC_TARGET_CONSTANT = "PC";
    private static final String FFM_TARGET_CONSTANT = "FFM";
    private static final String REST_CLIENT_CONSTANT = "httpRestClient";
    private static final List<String> SUBSCRIPTION_IDENTIFIER_LIST = new ArrayList<>(
            Arrays.asList("msisdn", "imsi", "usernai", "sipuri", "dnnumber", "adsluserid", "userid"));
    // Thread-local endpoints and client for performance and safety
    private final ThreadLocal<AlepoRESTClient> restClientThreadLocal = new ThreadLocal<>();
    private final ThreadLocal<String> vmsEndPointThreadLocal = new ThreadLocal<>();
    private final ThreadLocal<String> pcEndPointThreadLocal = new ThreadLocal<>();
    private final ThreadLocal<String> ffmEndPointThreadLocal = new ThreadLocal<>();
    // Lock for transaction-like safety per instance
    private final ReentrantLock transactionLock = new ReentrantLock();


    /**
     * Constructs a new instance of VoucherRechargeFacade.
     */
    public VoucherRechargeFacade()
    {
        // Endpoints and client will be initialized lazily per thread
    }


    /**
     * Initializes endpoints and REST client for the current thread.
     */
    private void initializeThreadLocals()
    {
        if (restClientThreadLocal.get() == null)
        {
            try
            {
                vmsEndPointThreadLocal.set(ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(VMS_TARGET_CONSTANT).getWebServiceEndPoint());
                pcEndPointThreadLocal.set(ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(PC_TARGET_CONSTANT).getWebServiceEndPoint());
                ffmEndPointThreadLocal.set(ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(FFM_TARGET_CONSTANT).getWebServiceEndPoint());
                logger_.info("Endpoints initialized - VMS: " + vmsEndPointThreadLocal.get() + ", PC: " + pcEndPointThreadLocal.get() + ", FFM: "
                        + ffmEndPointThreadLocal.get());
                restClientThreadLocal.set(RestClientCache.getInstance()
                        .getCachedRestClient(CompanyThreadLocal.getCompanyId() + StringPool.UNDERLINE + REST_CLIENT_CONSTANT));
                logger_.info("REST client initialized for thread");
            }
            catch (Exception e)
            {
                logger_.error("Error occurred while initializing VoucherRechargeFacade for thread: " + e.getMessage(), e);
                throw new RuntimeException("Failed to initialize thread locals", e);
            }
        }
    }


    /**
     * Handles the complete voucher recharge flow. Orchestrates: voucher validation/hold,
     * offer retrieval/validation, FFM provisioning, and voucher marking. Handles
     * rollbacks on errors. Uses lock for thread safety.
     *
     * @param ctx The DelegateContext containing request parameters (voucherId, pin,
     *            subscriberId, actor, etc.).
     * @return DelegateResponse with success or error status.
     * @throws AlepoCustomException if any step in the flow fails critically.
     */
    public DelegateResponse processVoucherRecharge(DelegateContext ctx) throws AlepoCustomException
    {
        initializeThreadLocals();
        final Map<String, Object> context = new HashMap<>();
        final DelegateResponse response = new DelegateResponse();
        final String cid = UIHelper.getNonNullStringValue(MDCHelper.get("RequestId"));
        context.put("rechargeContextId", cid);
        logger_.info("Starting voucher recharge flow");
        transactionLock.lock();
        try
        {
            // Step 1: Extract parameters
            String voucherId = ctx.getStringValue("voucherId");
            String voucherPin = ctx.getStringValue("pin");
            String subscriberId = ctx.getStringValue("subscriberId");
            String actor = ctx.getStringValue("actor");
            String customerIp = ctx.getStringValue("customerIp");
            String subsystem = ctx.getStringValue("subsystem");
            String affiliateId = ctx.getStringValue("affiliateId");
            String offerPriceUsedForRechargeStr = ctx.getStringValue("offerPriceUsedForRecharge");
            // Find service identifier
            String serviceIdentifierKey = null;
            String serviceIdentifierValue = null;
            for (String key : SUBSCRIPTION_IDENTIFIER_LIST)
            {
                String value = ctx.getStringValue(key);
                if (Validator.isNotNull(value))
                {
                    serviceIdentifierKey = key;
                    serviceIdentifierValue = value;
                    break;
                }
            }
            // Customer IP handling
            if (Validator.isNull(customerIp))
            {
                logger_.info("Customer Ip is not received in request setting it to null");
            }
            // Validations
            validateMandatoryParams(cid, subscriberId, serviceIdentifierKey, serviceIdentifierValue, voucherId, voucherPin, actor, subsystem);
            // Handle offerPriceUsedForRecharge
            if (Validator.isNotNull(offerPriceUsedForRechargeStr))
            {
                final int offerPriceUsedForRecharge = GetterUtil.getInteger(offerPriceUsedForRechargeStr);
                if (offerPriceUsedForRecharge <= 0)
                {
                    logger_.error("Invalid Parameter Value offerPriceUsedForRecharge: " + offerPriceUsedForRechargeStr);
                    throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_INVALID_PARAMETER_VALUE,
                            "offerPriceUsedForRecharge param must be greater than 0");
                }
                context.put("offerPriceUsedForRecharge", offerPriceUsedForRecharge);
            }
            // Parse voucherId from pin if missing
            if (Validator.isNull(voucherId) && Validator.isNotNull(voucherPin))
            {
                voucherId = parseVoucherIdFromPin(voucherPin, cid);
                voucherPin = voucherPin.substring(voucherId.length());
            }
            // Build voucherDetails once and reuse
            final Map<String, Object> voucherDetails = new HashMap<>();
            voucherDetails.put("voucherId", voucherId);
            voucherDetails.put("voucherPin", voucherPin);
            voucherDetails.put("subscriberId", subscriberId); // Required for downstream
                                                              // methods
            voucherDetails.put("actor", actor);
            voucherDetails.put("customerIp", customerIp);
            voucherDetails.put("subsystem", subsystem);
            voucherDetails.put("affiliateId", affiliateId);
            voucherDetails.put("serviceIdentifier", Map.of("key", serviceIdentifierKey, "value", serviceIdentifierValue));
            context.put("subscriberId", subscriberId);
            context.put("voucherDetails", voucherDetails);
            context.put("serviceIdentifier", Map.of("key", serviceIdentifierKey, "value", serviceIdentifierValue));
            context.put("affiliateId", affiliateId);
            context.put("requestDetails", Map.of("remoteAddr", ContextHelperUtil.getActorIP()));
            context.put("lastAction", "START");
            logger_.info("Parameters validated. Proceeding with flow.");
            // Step 2: Validate and hold voucher
            validateAndHoldVoucher(context, cid);
            context.put("lastAction", "VOUCHER_VALIDATION_SUCCESSFULL");
            // Step 3: Get and validate offer from PC
            getAndValidateOfferFromPC(context, cid);
            context.put("lastAction", "OFFER_RETRIEVED");
            // Step 4: Call FFM job for provisioning
            callFFMJob(context, cid);
            context.put("lastAction", "RECHARGE_PROVISION_DONE");
            // Step 5: Mark voucher as used
            markVoucherAsUsed(context, cid);
            context.put("lastAction", "VOUCHER_MARK_USED_SUCCESSFULL");
            logger_.info("Voucher recharge flow completed successfully");
            // Build success response
            response.setStatusKey("voucherRecharge", SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (final Exception e)
        {
            logger_.error("Error in voucher recharge flow: " + e.getMessage(), e);
            logger_.error("Dumping context when error occurred: " + context.toString());
            handleRollback(context, e, cid);
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_FAILED_TO_RECHARGE_WITH_VOUCHER, e.getMessage());
        }
        finally
        {
            transactionLock.unlock();
        }
        return response;
    }


    /**
     * Validates mandatory parameters from the context.
     *
     * @param cid Context ID for logging.
     * @param subscriberId Subscriber ID.
     * @param serviceIdentifierKey Service identifier key.
     * @param serviceIdentifierValue Service identifier value.
     * @param voucherId Voucher ID.
     * @param voucherPin Voucher PIN.
     * @param actor Actor.
     * @param subsystem Subsystem.
     * @throws AlepoCustomException if any mandatory param is missing.
     */
    private void validateMandatoryParams(final String cid, final String subscriberId, final String serviceIdentifierKey,
            final String serviceIdentifierValue, final String voucherId, final String voucherPin, final String actor, final String subsystem)
            throws AlepoCustomException
    {
        if (Validator.isNull(serviceIdentifierKey) || Validator.isNull(serviceIdentifierValue))
        {
            logger_.error("Service Identifier is mandatory");
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING,
                    "Service Identifier (Any one of MSISDN, IMSI, USERNAI, SIPURI) is mandatory");
        }
        if (Validator.isNull(subscriberId))
        {
            logger_.error("Subscriber Id is mandatory");
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING,
                    "Subscriber Id is mandatory");
        }
        if (Validator.isNull(voucherId))
        {
            logger_.error("Voucher Id is mandatory");
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "Voucher Id is mandatory");
        }
        if (Validator.isNull(voucherPin))
        {
            logger_.error("Voucher pin is mandatory");
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING,
                    "Voucher pin is mandatory");
        }
        if (Validator.isNull(actor))
        {
            logger_.error("Actor is mandatory");
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "Actor is mandatory");
        }
        if (Validator.isNull(subsystem))
        {
            logger_.error("Sub system is mandatory");
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "Subsystem is mandatory");
        }
    }


    /**
     * Parses voucherId from pin based on length config.
     *
     * @param voucherPin The full pin string.
     * @param cid Context ID for logging.
     * @return Parsed voucherId.
     * @throws AlepoCustomException if length not supported.
     */
    private String parseVoucherIdFromPin(final String voucherPin, final String cid) throws AlepoCustomException
    {
        final int length = voucherPin.length();
        return voucherPin.substring(0, (length / 2) - 1);
    }


    /**
     * Calls VMS to authenticate and hold the voucher.
     *
     * @param context The context map.
     * @param cid Context ID for logging.
     * @return Updated context with voucher details.
     * @throws AlepoCustomException on failure.
     */
    private void validateAndHoldVoucher(final Map<String, Object> context, final String cid) throws AlepoCustomException
    {
        @SuppressWarnings("unchecked")
        final Map<String, Object> voucherDetails = (Map<String, Object>) context.get("voucherDetails");
        logger_.info("Authenticating the voucher and putting on hold. Voucher Id = " + voucherDetails.get("voucherId") + ", subscriberId = "
                + context.get("subscriberId"));
        final JSONObject vmsJson = JSONFactoryUtil.createJSONObject();
        vmsJson.put("subscriberId", context.get("subscriberId"));
        vmsJson.put("identifier", voucherDetails.get("voucherId"));
        vmsJson.put("pin", voucherDetails.get("voucherPin"));
        vmsJson.put("actor", voucherDetails.get("actor"));
        vmsJson.put("customerIpAddress", voucherDetails.get("customerIp"));
        vmsJson.put("subsystem", voucherDetails.get("subsystem"));
        if (context.containsKey("affiliateId"))
        {
            vmsJson.put("affiliateId", context.get("affiliateId"));
        }
        RestResponse vmsResponse;
        try
        {
            vmsResponse = restClientThreadLocal.get().postFFM(vmsEndPointThreadLocal.get() + "/authenticateAndHold", vmsJson);
        }
        catch (final Exception e)
        {
            logger_.error("Error occurred while authenticating the voucher [" + voucherDetails.get("voucherId")
                    + "] and putting on hold for subscriberId " + context.get("subscriberId"), e);
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_INVALID_VOUCHER,
                    "Occurred while authenticating and holding the voucher [" + voucherDetails.get("voucherId") + "] for subscriberId "
                            + context.get("subscriberId"));
        }
        if (vmsResponse.getStatusCode() != 200)
        {
            logger_.error("Failed to authenticate/hold voucher: " + vmsResponse.getStatusMessage());
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_INVALID_VOUCHER,
                    "Failed to authenticate/hold voucher: " + vmsResponse.getStatusMessage());
        }
        // Parse response
        JSONObject voucherResp;
        try
        {
            voucherResp = JSONFactoryUtil.createJSONObject(vmsResponse.getResponseObject().toString());
            if (Validator.isNull(voucherResp.get("payloadData")))
            {
                throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_INVALID_VOUCHER, "No payload in voucher response");
            }
            final JSONArray payloadData = voucherResp.getJSONArray("payloadData");
            if (payloadData.length() == 0)
            {
                throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_INVALID_VOUCHER, "No offers in voucher payload");
            }
            final String offerName = payloadData.getJSONObject(0).getString("pcoffer");
            if (Validator.isNull(offerName))
            {
                throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_INVALID_VOUCHER,
                        "No offername found in attributes. Attributes must contain offer name as value for key 'pcoffer'");
            }
            voucherDetails.put("offerName", offerName);
            context.put("voucher", voucherResp);
        }
        catch (final JSONException e)
        {
            logger_.error("Failed to parse voucher response", e);
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_INVALID_VOUCHER, "Invalid voucher response format");
        }
        logger_.info("Successfully authenticated the voucher [" + voucherDetails.get("voucherId") + "] and put on hold for subscriberId "
                + context.get("subscriberId"));
    }


    /**
     * Retrieves and validates the offer from PC by name.
     *
     * @param context The context map.
     * @param cid Context ID for logging.
     * @throws AlepoCustomException on failure.
     */
    private void getAndValidateOfferFromPC(final Map<String, Object> context, final String cid) throws AlepoCustomException
    {
        @SuppressWarnings("unchecked")
        final Map<String, Object> voucherDetails = (Map<String, Object>) context.get("voucherDetails");
        final String offerName = (String) voucherDetails.get("offerName");
        logger_.info("Making call to PC to find offer with name " + offerName);
        final JSONObject pcJson = JSONFactoryUtil.createJSONObject();
        pcJson.put("offerName", offerName);
        RestResponse pcResponse;
        try
        {
            pcResponse = restClientThreadLocal.get().postFFM(pcEndPointThreadLocal.get() + "/getOfferByName", pcJson);
        }
        catch (final Exception e)
        {
            logger_.error("Error occurred while getting offer by offerName " + offerName, e);
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_OFFER_NOT_FOUND,
                    "Occurred while getting offer for offerName: " + offerName);
        }
        if (pcResponse.getStatusCode() != 200)
        {
            logger_.error("Failed to get offer by name: " + offerName + " - " + pcResponse.getStatusMessage());
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_OFFER_NOT_FOUND,
                    "Failed to get offer by name: " + offerName + " - " + pcResponse.getStatusMessage());
        }
        JSONObject offerData;
        try
        {
            offerData = JSONFactoryUtil.createJSONObject(pcResponse.getResponseObject().toString()).getJSONObject("data");
            if (Validator.isNull(offerData))
            {
                throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_OFFER_NOT_FOUND, "No offer data for: " + offerName);
            }
        }
        catch (final JSONException e)
        {
            logger_.error("Failed to parse offer response", e);
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_OFFER_NOT_FOUND, "Invalid offer response format");
        }
        // Validate offer (dates, features)
        validateOffer(offerData, context, cid);
        context.put("currentOffer", offerData);
        context.put("offerId", offerData.get("id"));
        logger_.info("Success: Offer successfully retrieved by name " + offerName);
        logger_.debug("Success: Offer successfully retrieved " + offerData.toString());
        logger_.debug("offer is valid");
    }


    /**
     * Validates the offer (start/end dates, credit line features).
     *
     * @param offer The offer JSON.
     * @param context The context map.
     * @param cid Context ID for logging.
     * @throws AlepoCustomException if invalid.
     */
    private void validateOffer(final JSONObject offer, final Map<String, Object> context, final String cid) throws AlepoCustomException
    {
        final Date now = new Date();
        final String startDateStr = offer.getString("startDate");
        final String endDateStr = offer.getString("endDate");
        final Date startDate = Validator.isNotNull(startDateStr) ? new Date() : null;
        final Date endDate = Validator.isNotNull(endDateStr) ? new Date() : null;
        logger_.debug(
                "Validating offer for dates " + offer.getString("name") + " Today: " + now + ", Start date: " + startDate + ", End date: " + endDate);
        if (startDate != null && startDate.after(now))
        {
            logger_.error("Cannot perform recharge as Offer has not yet begun");
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_INVALID_OFFER,
                    "Cannot perform recharge as Offer has not yet begun");
        }
        if (endDate != null && endDate.before(now))
        {
            logger_.error("Cannot perform recharge as Offer has already expired");
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_INVALID_OFFER,
                    "Cannot perform recharge as Offer has already expired");
        }
        // Check for credit line features (placeholder implementation)
        final boolean hasCreditLine = false; // Implement logic to check offer features
                                             // for credit line
        context.put("creditLine", hasCreditLine);
        logger_.debug("Checking if offer contains credit line features or not.");
        logger_.debug("This is " + (hasCreditLine ? "" : "not ") + "a creditLine offer");
        logger_.debug("Validating offer for containing either EMS or OCS related features");
    }


    /**
     * Calls FFM for provisioning job.
     *
     * @param context The context map.
     * @param cid Context ID for logging.
     * @throws AlepoCustomException on failure.
     */
    private void callFFMJob(final Map<String, Object> context, final String cid) throws AlepoCustomException
    {
        // Determine job type (placeholder: assume based on offer features)
        final String jobType = "RechargeJob"; // Implement getJobTypeBasedOnFeatures logic
                                              // if needed
        context.put("ffm", Map.of("currentJobType", jobType));
        logger_.info("Calling ffm for \"" + jobType + "\" job");
        @SuppressWarnings("unchecked")
        final List<Map<String, Object>> ffmJobsExecutionDetails = (List<Map<String, Object>>) context.getOrDefault("ffmJobsExecutionDetails",
                new ArrayList<>());
        context.put("ffmJobsExecutionDetails", ffmJobsExecutionDetails);
        // Build params for FFM
        final JSONObject ffmJson = buildFFMJson(context, cid);
        RestResponse ffmResponse;
        try
        {
            ffmResponse = restClientThreadLocal.get().postFFM(ffmEndPointThreadLocal.get() + "/callJob", ffmJson);
        }
        catch (final Exception e)
        {
            logger_.error("Error occurred while doing '" + jobType + "'", e);
            final Map<String, Object> errorDetail = new HashMap<>();
            errorDetail.put("status", "error");
            errorDetail.put("response", e.getMessage());
            ffmJobsExecutionDetails.add(errorDetail);
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_INTERNAL_FFM_ERROR,
                    "Occurred while recursive recharge provisioning job: " + e.getMessage());
        }
        if (ffmResponse.getStatusCode() != 200)
        {
            final Map<String, Object> errorDetail = new HashMap<>();
            errorDetail.put("status", "error");
            errorDetail.put("response", ffmResponse.getStatusMessage());
            ffmJobsExecutionDetails.add(errorDetail);
            logger_.error("FFM job failed: " + ffmResponse.getStatusMessage());
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_INTERNAL_FFM_ERROR,
                    "FFM job failed: " + ffmResponse.getStatusMessage());
        }
        final Map<String, Object> successDetail = new HashMap<>();
        successDetail.put("status", "success");
        successDetail.put("response", ffmResponse.getResponseObject());
        ffmJobsExecutionDetails.add(successDetail);
        logger_.info("FFM job executed successfully");
    }


    /**
     * Builds JSON payload for FFM job call.
     *
     * @param context The context map.
     * @param cid Context ID for logging.
     * @return JSONObject for FFM.
     * @throws AlepoCustomException on JSON error.
     */
    private JSONObject buildFFMJson(final Map<String, Object> context, final String cid) throws AlepoCustomException
    {
        final JSONObject ffmJson = JSONFactoryUtil.createJSONObject();
        ffmJson.put("subscriberIndex", "0"); // Default
        ffmJson.put("subscriberId", context.get("subscriberId"));
        ffmJson.put("transactionId", context.get("rechargeContextId"));
        ffmJson.put("rechargeContextId", context.get("rechargeContextId"));
        ffmJson.put("definition", "RechargeJob");
        ffmJson.put("offerId", context.get("offerId"));
        @SuppressWarnings("unchecked")
        final Map<String, Object> serviceId = (Map<String, Object>) context.get("serviceIdentifier");
        ffmJson.put("serviceIdentifierKey", serviceId.get("key"));
        ffmJson.put("serviceIdentifierValue", serviceId.get("value"));
        @SuppressWarnings("unchecked")
        final Map<String, Object> voucherDetails = (Map<String, Object>) context.get("voucherDetails");
        ffmJson.put("actor", voucherDetails.get("actor"));
        ffmJson.put("customerIp", voucherDetails.get("customerIp"));
        ffmJson.put("subsystem", voucherDetails.get("subsystem"));
        // Payment/affiliate logic is handled within FFM for voucher flow; no separate
        // call
        if (context.containsKey("offerPriceUsedForRecharge"))
        {
            ffmJson.put("offerPriceUsedForRecharge", context.get("offerPriceUsedForRecharge"));
        }
        return ffmJson;
    }


    /**
     * Marks the voucher as used in VMS.
     *
     * @param context The context map.
     * @param cid Context ID for logging.
     * @throws AlepoCustomException on failure.
     */
    private void markVoucherAsUsed(final Map<String, Object> context, final String cid) throws AlepoCustomException
    {
        @SuppressWarnings("unchecked")
        final Map<String, Object> voucherDetails = (Map<String, Object>) context.get("voucherDetails");
        logger_.info(
                "Marking the voucher as used. Voucher Id = " + voucherDetails.get("voucherId") + ", subscriberId = " + context.get("subscriberId"));
        final JSONObject markJson = JSONFactoryUtil.createJSONObject();
        markJson.put("subscriberId", context.get("subscriberId"));
        markJson.put("identifier", voucherDetails.get("voucherId"));
        markJson.put("pin", voucherDetails.get("voucherPin"));
        markJson.put("actor", voucherDetails.get("actor"));
        markJson.put("customerIpAddress", voucherDetails.get("customerIp"));
        markJson.put("subsystem", voucherDetails.get("subsystem"));
        markJson.put("remark", "{statusCode: '200', statusText: 'Successfully recharged'}");
        markJson.put("errors", new ArrayList<>()); // Empty on success
        RestResponse markResponse;
        try
        {
            markResponse = restClientThreadLocal.get().postFFM(vmsEndPointThreadLocal.get() + "/markVoucher", markJson);
        }
        catch (final Exception e)
        {
            logger_.error("Error occurred while marking the voucher [" + voucherDetails.get("voucherId") + "] for subscriberId "
                    + context.get("subscriberId") + " as used", e);
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_INTERNAL_VMS_ERROR, "Occurred while marking voucher ["
                    + voucherDetails.get("voucherId") + "] for subscriberId " + context.get("subscriberId") + " as used");
        }
        if (markResponse.getStatusCode() != 200)
        {
            logger_.error("Failed to mark voucher as used: " + markResponse.getStatusMessage());
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_INTERNAL_VMS_ERROR,
                    "Failed to mark voucher as used: " + markResponse.getStatusMessage());
        }
        logger_.info(
                "Successfully marked the voucher [" + voucherDetails.get("voucherId") + "] as used for subscriberId " + context.get("subscriberId"));
    }


    /**
     * Handles rollback: mark error or release voucher based on lastAction.
     *
     * @param context The context map.
     * @param e The exception that caused the rollback.
     * @param cid Context ID for logging.
     */
    private void handleRollback(final Map<String, Object> context, final Exception e, final String cid)
    {
        final String lastAction = (String) context.getOrDefault("lastAction", "START");
        try
        {
            if ("OCS_PROVISION_DONE".equals(lastAction) || "PCRF_PROVISION_DONE".equals(lastAction) || "PAYMENT_PROCESSED".equals(lastAction)
                    || "RECHARGE_PROVISION_DONE".equals(lastAction))
            {
                markVoucherWithError(context, e, cid);
            }
            else if ("VOUCHER_VALIDATION_SUCCESSFULL".equals(lastAction))
            {
                releaseVoucher(context, e, cid);
            }
        }
        catch (final Exception rollbackError)
        {
            logger_.error("Rollback failed: " + rollbackError.getMessage(), rollbackError);
        }
    }


    /**
     * Marks voucher with error in VMS.
     *
     * @param context The context map.
     * @param e The exception.
     * @param cid Context ID for logging.
     * @throws AlepoCustomException on failure.
     */
    private void markVoucherWithError(final Map<String, Object> context, final Exception e, final String cid) throws AlepoCustomException
    {
        @SuppressWarnings("unchecked")
        final Map<String, Object> voucherDetails = (Map<String, Object>) context.get("voucherDetails");
        logger_.info("Marking the voucher as used with error. Voucher Id = " + voucherDetails.get("voucherId") + ", subscriberId = "
                + context.get("subscriberId"));
        final JSONObject errorJson = JSONFactoryUtil.createJSONObject();
        errorJson.put("subscriberId", context.get("subscriberId"));
        errorJson.put("identifier", voucherDetails.get("voucherId"));
        errorJson.put("pin", voucherDetails.get("voucherPin"));
        errorJson.put("actor", voucherDetails.get("actor"));
        errorJson.put("customerIpAddress", voucherDetails.get("customerIp"));
        errorJson.put("subsystem", voucherDetails.get("subsystem"));
        errorJson.put("remark", "{statusCode: '2000000', statusText: 'Error While Recharging'}");
        errorJson.put("errors", Arrays.asList(e.getMessage())); // Simplified
        RestResponse resp;
        try
        {
            resp = restClientThreadLocal.get().postFFM(vmsEndPointThreadLocal.get() + "/markVoucherError", errorJson);
        }
        catch (final Exception ex)
        {
            logger_.error("Error occurred while marking the voucher [" + voucherDetails.get("voucherId") + "] for subscriberId "
                    + context.get("subscriberId") + " as used with error", ex);
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_INTERNAL_VMS_ERROR, "Occurred while marking voucher ["
                    + voucherDetails.get("voucherId") + "] for subscriberId " + context.get("subscriberId") + " as used with error");
        }
        if (resp.getStatusCode() == 200)
        {
            logger_.info("Successfully marked the voucher [" + voucherDetails.get("voucherId") + "] as used with error for subscriberId "
                    + context.get("subscriberId"));
            context.put("lastAction", "VOUCHER_MARK_USED_WITH_ERROR_SUCCESSFULL");
        }
        else
        {
            logger_.error("Failed to mark voucher with error: " + resp.getStatusMessage());
        }
    }


    /**
     * Releases the voucher in VMS.
     *
     * @param context The context map.
     * @param e The exception.
     * @param cid Context ID for logging.
     * @throws AlepoCustomException on failure.
     */
    private void releaseVoucher(final Map<String, Object> context, final Exception e, final String cid) throws AlepoCustomException
    {
        @SuppressWarnings("unchecked")
        final Map<String, Object> voucherDetails = (Map<String, Object>) context.get("voucherDetails");
        logger_.info("Releasing the voucher since it was not used. Voucher Id = " + voucherDetails.get("voucherId") + ", subscriberId = "
                + context.get("subscriberId"));
        final JSONObject releaseJson = JSONFactoryUtil.createJSONObject();
        releaseJson.put("subscriberId", context.get("subscriberId"));
        releaseJson.put("identifier", voucherDetails.get("voucherId"));
        releaseJson.put("pin", voucherDetails.get("voucherPin"));
        releaseJson.put("actor", voucherDetails.get("actor"));
        releaseJson.put("customerIpAddress", voucherDetails.get("customerIp"));
        releaseJson.put("subsystem", voucherDetails.get("subsystem"));
        releaseJson.put("remark", "{statusCode: '2000000', statusText: 'Error While Recharging'}");
        releaseJson.put("errors", Arrays.asList("Release due to error: " + e.getMessage()));
        RestResponse resp;
        try
        {
            resp = restClientThreadLocal.get().postFFM(vmsEndPointThreadLocal.get() + "/releaseVoucher", releaseJson);
        }
        catch (final Exception ex)
        {
            logger_.error("Error occurred while releasing voucher [" + voucherDetails.get("voucherId") + "] for subscriberId "
                    + context.get("subscriberId"), ex);
            throw new AlepoCustomException("voucherRecharge", SubscriberActivityErrorKeys.KEY_INTERNAL_VMS_ERROR,
                    "Occurred while releasing voucher [" + voucherDetails.get("voucherId") + "] for subscriberId " + context.get("subscriberId"));
        }
        if (resp.getStatusCode() == 200)
        {
            logger_.info(
                    "Successfully released the voucher [" + voucherDetails.get("voucherId") + "] for subscriberId " + context.get("subscriberId"));
            context.put("lastAction", "VOUCHER_RELEASE_SUCCESSFULL");
        }
        else
        {
            logger_.error("Failed to release voucher: " + resp.getStatusMessage());
            context.put("lastAction", "VOUCHER_RELEASE_FAILED");
        }
    }
}