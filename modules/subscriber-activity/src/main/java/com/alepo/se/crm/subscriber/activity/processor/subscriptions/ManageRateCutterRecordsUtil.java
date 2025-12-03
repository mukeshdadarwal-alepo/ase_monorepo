package com.alepo.se.crm.subscriber.activity.processor.subscriptions;

import com.alepo.se.crm.rc.model.Subscriptions;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.StreamSupport;

import org.apache.commons.lang.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;


/**
 * The ManageRateCutterRecordsUtil class provides utilities for managing rate cutter
 * records.
 *
 * This class includes methods for creating, updating, and deleting rate cutter records in
 * the system. It is designed to handle business logic associated with rate management and
 * to ensure that all rate cutter records are consistent with the current system rules and
 * policies.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ManageRateCutterRecordsUtil
{

    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    private static final String priority = "RATECUTTERPRIORITY";
    private static final String priorityTokens = "PRIORITYTOKENS";
    private Lock rateCutterJSONLock;
    private DelegateContext ctx;


    /**
     * Constructor for ManageRateCutterRecordsUtil. Initializes a new instance of this
     * utility class with the provided DelegateContext. The context is used to access
     * application-specific settings and resources.
     *
     * @param ctx The DelegateContext to initialize the utility class with.
     *
     * @AIGeneratedComment.
     */
    public ManageRateCutterRecordsUtil(DelegateContext ctx)
    {
        this.ctx = ctx;
    }


    /**
     * Provides a singleton instance of ManageRateCutterRecordsUtil. This method ensures
     * that a single instance of the utility class is used throughout the application,
     * which is initialized with the given DelegateContext.
     *
     * @param ctx The DelegateContext used to initialize the utility class instance.
     * @return An instance of ManageRateCutterRecordsUtil.
     *
     * @AIGeneratedComment.
     */
    public static ManageRateCutterRecordsUtil getInstance(DelegateContext ctx)
    {
        return new ManageRateCutterRecordsUtil(ctx);
    }


    /**
     * Processes rate cutter records and applies necessary changes. This method
     * orchestrates the workflow for processing rate cutter records, including validation,
     * application of rate cutters to services, and generation of response objects.
     *
     * @return A DelegateResponse encapsulating the results of the rate cutter processing.
     * @throws PortalException if a portal-specific error occurs during processing.
     * @throws SystemException if a system-level error occurs during processing.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse processRateCutterRecords() throws PortalException, SystemException
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            rateCutterJSONLock = new ReentrantLock();
            JSONObject outPutRateCutterJSONObject = new JSONObject();
            //
            String priorityTokensString = getPriorityTokensString();
            List<String> rateCutterList = Arrays.asList(priorityTokensString.split("@"));
            rateCutterList.parallelStream().filter(rateCutterString -> StringUtils.isNotBlank(rateCutterString)).forEach(rateCutterString -> {
                try
                {
                    JSONObject ratecutterJSON = new JSONObject(rateCutterString);
                    validateAndPushServiceDetails(ratecutterJSON, outPutRateCutterJSONObject);
                }
                catch (JSONException | SystemException | PortalException e)
                {
                    logger_.debug(e.getMessage());
                    response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
                }
            });
            updateSubscriptions(outPutRateCutterJSONObject);
        }
        catch (SystemException e)
        {
            logger_.debug(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        return response;
    }


    /**
     * Retrieves a string of priority tokens. This method compiles a list of tokens
     * representing priorities, formatted as a string. It is typically used in the context
     * of rate cutter processing to determine the order of application or precedence.
     *
     * @return A string containing the concatenated priority tokens.
     *
     * @AIGeneratedComment.
     */
    private String getPriorityTokensString()
    {
        return ctx.getStringValue(priorityTokens);
    }


    /**
     * Updates the subscription details based on the rate cutter JSON object. This method
     * applies the changes from the rate cutter JSON to the relevant subscriptions in the
     * system, ensuring they are updated accordingly.
     *
     * @param rateCutterJSONObject The JSON object containing rate cutter information that
     *            affects subscriptions.
     * @throws SystemException if a system-level error occurs during the update process.
     *
     * @AIGeneratedComment.
     */
    private void updateSubscriptions(JSONObject rateCutterJSONObject) throws SystemException
    {
        String rateCutterJSONObjectStr = rateCutterJSONObject.toString();
        if (rateCutterJSONObject.length() == 0)
        {
            rateCutterJSONObjectStr = StringPool.BLANK;
        }
        ctx.setValue(priorityTokens, rateCutterJSONObjectStr);
    }


    /**
     * Validates service details and merges them into the output rate cutter JSON object.
     * This method ensures that service transaction specifics are correctly validated and
     * incorporated into the final JSON representation for the rate cutter.
     *
     * @param serviceTxnSpecificRatecutterJSON The JSON object containing service
     *            transaction specific details for rate cutters.
     * @param outPutRateCutterJSONObject The JSON object to which validated service
     *            details are to be added.
     *
     * @AIGeneratedComment.
     */
    private void validateAndPushServiceDetails(JSONObject serviceTxnSpecificRatecutterJSON, JSONObject outPutRateCutterJSONObject)
            throws JSONException, SystemException, PortalException
    {
        Iterator<String> chargeLableKeys = serviceTxnSpecificRatecutterJSON.keys();
        while (chargeLableKeys.hasNext())
        {
            String chargeLable = chargeLableKeys.next();
            JSONObject chageLabelObj = serviceTxnSpecificRatecutterJSON.getJSONObject(chargeLable);
            logger_.debug("ChargeLable to push : " + chargeLable);
            pushChargeLabel(chageLabelObj, chargeLable, outPutRateCutterJSONObject);
        }
    }


    /**
     * Inserts or updates the charge label information into the output JSON object. This
     * method is responsible for handling the logic related to the charge label within the
     * rate cutter JSON structure.
     *
     * @param newchageLabelJSON The new JSON object containing charge label details.
     * @param chargeLable The charge label string to be pushed.
     * @param outPutRateCutterJSONObject The JSON object where the charge label is to be
     *            inserted or updated.
     * @throws JSONException if there is an error processing the JSON objects.
     *
     * @AIGeneratedComment.
     */
    private void pushChargeLabel(JSONObject newchageLabelJSON, String chargeLable, JSONObject outPutRateCutterJSONObject) throws JSONException
    {
        JSONObject rateCutterJSONObject;
        rateCutterJSONLock.lock();
        try
        {
            rateCutterJSONObject = outPutRateCutterJSONObject;
            logger_.debug("Priority JSON Obj to Modify: " + rateCutterJSONObject);
        }
        finally
        {
            rateCutterJSONLock.unlock();
        }
        if (rateCutterJSONObject.has(chargeLable))
        {
            JSONObject existingChargeLabelJSON = rateCutterJSONObject.getJSONObject(chargeLable);
            Iterator<String> servicesKeys = newchageLabelJSON.keys();
            while (servicesKeys.hasNext())
            {
                String serviceName = servicesKeys.next();
                if (!existingChargeLabelJSON.has(serviceName))
                {
                    JSONObject serviceJSON = newchageLabelJSON.getJSONObject(serviceName);
                    existingChargeLabelJSON.put(serviceName, serviceJSON);
                }
            }
        }
        else
        {
            rateCutterJSONObject.put(chargeLable, newchageLabelJSON);
        }
    }


    /**
     * Determines whether the current request is for a rate cutter. This method identifies
     * if the request being processed is related to rate cutter operations.
     *
     * @return True if the request is a rate cutter request, false otherwise.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    public boolean isRateCutterRequest() throws PortalException, SystemException
    {
        // The service should be not be fetched here again just to identify whether it is
        // rate cutter service , that too with service transaction. : Fixed - SERVICETYPE
        // is sent along with other provisioning parameters.
        long serviceType = GetterUtil.getLong(ctx.getStringValue("SERVICETYPE"));
        return (serviceType == 3 && ctx.containsKey(priority) && ctx.containsKey(priorityTokens));
    }


    /**
     * Checks if the current operation is a service cancellation.
     *
     * @return True if the current operation involves cancelling a service, false
     *         otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isCancelserviceOperation()
    {
        String operationName = ctx.getStringValue("callingOperationName");
        return PipelineOperationsConstants.CANCELSERVICE.equalsIgnoreCase(operationName)
                || PipelineOperationsConstants.EXPIRESUBSCRIBERSERVICE.equalsIgnoreCase(operationName)
                || PipelineOperationsConstants.CANCELFIXEDVALIDITYSERVICE.equalsIgnoreCase(operationName)
                || PipelineOperationsConstants.SWITCHPRODUCTENDOFPERIOD.equalsIgnoreCase(operationName);
    }


    /**
     * Handles the deletion of service-specific rate cutters. This method performs the
     * necessary clean-up operations for removing rate cutters associated with a service
     * from the system.
     *
     * @return A DelegateResponse containing the result of the deletion operation.
     * @throws PortalException if a portal-specific error occurs.
     * @throws SystemException if a system-level error occurs.
     * @throws JSONException if a JSON processing error occurs.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unchecked"})
    public DelegateResponse deleteServiceSpecificRateCutters() throws PortalException, SystemException, JSONException
    {
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        Subscriptions subscriptions = (Subscriptions) ctx.getValue(Subscriptions.class.getName());
        if (StringUtils.isEmpty(subscriptions.getPriorityTokens()))
        {
            return response;
        }
        //
        String priorityTokensString = subscriptions.getPriorityTokens();
        // Fetching service transaction is removed, and serviceName is expected in the
        // provisioning parameters
        String serviceName = ctx.getStringValue("SERVICENAME");
        JSONObject rateCutterJSONObject = new JSONObject(priorityTokensString);
        StreamSupport.stream(Spliterators.spliteratorUnknownSize(rateCutterJSONObject.keys(), Spliterator.CONCURRENT), true).forEach(chargeLabel -> {
            try
            {
                JSONObject chargeLabelJSONObject = rateCutterJSONObject.getJSONObject(chargeLabel.toString());
                Object obj = (JSONObject) chargeLabelJSONObject.remove(serviceName);
                if (chargeLabelJSONObject.length() == 0)
                {
                    rateCutterJSONObject.remove(chargeLabel.toString());
                }
                logger_.info(obj);
            }
            catch (JSONException e)
            {
                logger_.debug(e.getMessage());
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
            }
        });
        updateSubscriptions(rateCutterJSONObject);
        return response;
    }
}
