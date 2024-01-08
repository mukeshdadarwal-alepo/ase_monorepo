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
 * @author hussain.rana
 * 
 *         This class contains utility methods to do CRUD operations of rateCutter records
 */
public class ManageRateCutterRecordsUtil
{

    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    private static final String priority = "RATECUTTERPRIORITY";
    private static final String priorityTokens = "PRIORITYTOKENS";
    private Lock rateCutterJSONLock;
    private DelegateContext ctx;


    public ManageRateCutterRecordsUtil(DelegateContext ctx)
    {
        this.ctx = ctx;
    }


    public static ManageRateCutterRecordsUtil getInstance(DelegateContext ctx)
    {
        return new ManageRateCutterRecordsUtil(ctx);
    }


    /**
     * @param updateSubscriptions
     * @param ctx
     * @return parses the priorityTokens string and creates rateCutter records
     * @throws SystemException
     * @throws PortalException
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
     * @param ctx
     * @param updateSubscriptions
     * @return
     */
    private String getPriorityTokensString()
    {
        return ctx.getStringValue(priorityTokens);
    }


    /**
     * @param ctx
     * @param updateSubscriptions
     * @param rateCutterJSONObject
     * @throws SystemException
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
     * @param serviceTxnSpecificRatecutterJSON
     * @param rateCutterInfo
     * @throws JSONException
     * @throws SystemException
     * @throws PortalException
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
     * @param newchageLabelJSON
     * @param chargeLable
     * @param rateCutterInfo
     * @throws JSONException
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
     * @param ctx
     * @return checks if it contains rate cutter data
     * @throws SystemException
     * @throws PortalException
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
     * @param ctx
     * @return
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
     * @param ctx
     * @param updateSubscriptions
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws JSONException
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
