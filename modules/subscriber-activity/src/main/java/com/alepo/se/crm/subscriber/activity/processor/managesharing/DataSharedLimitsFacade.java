package com.alepo.se.crm.subscriber.activity.processor.managesharing;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.facade.ExternalAPIMethodCallFacade;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;


/**
 * The DataSharedLimitsFacade class provides an interface for managing shared data limits.
 *
 * This class is responsible for handling operations related to shared data limit
 * configurations and usage across subscribers. It includes methods to retrieve and
 * manipulate data pertaining to shared limits.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class DataSharedLimitsFacade
{

    private static Log logger = LogFactoryUtil.getLog(DataSharedLimitsFacade.class);
    private String operation;


    /**
     * Default constructor for DataSharedLimitsFacade.
     *
     * @AIGeneratedComment.
     */
    public DataSharedLimitsFacade()
    {
    }


    /**
     * Constructs a new instance of DataSharedLimitsFacade with a specified operation.
     *
     * @param operation The operation that this instance of DataSharedLimitsFacade will
     *            handle.
     *
     * @AIGeneratedComment.
     */
    public DataSharedLimitsFacade(String operation)
    {
        this.operation = operation;
    }


    /**
     * Retrieves a list of child objects associated with a given subscriber.
     *
     * @param subscriber The subscriber whose child objects are to be retrieved.
     * @return A list of Objects representing the child data associated with the
     *         subscriber.
     *
     * @AIGeneratedComment.
     */
    public List<Object> getChildList(Subscriber subscriber)
    {
        List<Object> childList = null;
        try
        {
            String queryId = "CHILDRENS.LIST";
            String query = SqlQueriesUtil.getInstance().getQuery(queryId);
            query = query.replace("[PARENT_SUBSCRIBERINDEX]", String.valueOf(subscriber.getSubscriberIndex()));
            logger.info("Query : " + query);
            logger.debug("Executing Query : " + queryId + " : " + query);
            childList = CustomQueryLocalServiceUtil.queryResultSet(query, 1000);
        }
        catch (SystemException e)
        {
            logger.error(e.getMessage());
            logger.debug(e);
        }
        return childList;
    }


    /**
     * Converts a list of child objects into a JSONObject.
     *
     * @param childList A list of objects representing child data.
     * @return A JSONObject encapsulating the child data from the list.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getChildJSON(List<Object> childList)
            throws PortalException, SystemException, NumberFormatException, JSONException, AlepoCustomException
    {
        JSONObject dataJSONObj = new JSONObject();
        for (Object obj : childList)
        {
            Object[] data = (Object[]) obj;
            String userIndex = String.valueOf(data[0]);
            Subscriber childSubscriber = SubscriberLocalServiceUtil.getSubscriber(Long.valueOf(userIndex));
            JSONObject childDataJSONObj = getChildJSONData(childSubscriber);
            logger.info("Child subscriber data append to JSON object.");
            dataJSONObj.append("data", childDataJSONObj);
        }
        return dataJSONObj;
    }


    /**
     * Constructs a JSONObject containing data for a child subscriber.
     *
     * @param childSubscriber The child subscriber whose data is to be included in the
     *            JSONObject.
     * @return A JSONObject representing the child subscriber's data.
     * @throws PortalException If there is an exception within the portal.
     * @throws SystemException If there is a system-level error.
     * @throws JSONException If there is an error in processing the JSON data.
     * @throws AlepoCustomException If there is a custom exception defined by Alepo.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getChildJSONData(Subscriber childSubscriber) throws PortalException, SystemException, JSONException, AlepoCustomException
    {
        String planName = childSubscriber.getProductName();
        Map<String, String> identifiers = ServicesTransactionsLocalServiceUtil.getServiceIdentifiers(childSubscriber);
        String expiryDate = childSubscriber.getExpiryDateString();
        String allocation = StringPool.BLANK;
        JSONObject childDataJSONObj = new JSONObject();
        childDataJSONObj.accumulate("subscriberid", childSubscriber.getSubscriberId());
        childDataJSONObj.accumulate("planname", planName);
        childDataJSONObj.accumulate("msisdn", GetterUtil.get(identifiers.get("msisdn"), ""));
        childDataJSONObj.accumulate("imsi", GetterUtil.get(identifiers.get("imsi"), ""));
        childDataJSONObj.accumulate("expirydate", expiryDate);
        allocation = getPCRFDataAllocation(childSubscriber);
        childDataJSONObj.accumulate("allocation", allocation);
        childDataJSONObj.accumulate("subscriberindex", String.valueOf(childSubscriber.getSubscriberIndex()));
        logger.info(childDataJSONObj.toString());
        return childDataJSONObj;
    }


    /**
     * Fetches the Policy and Charging Rules Function (PCRF) data allocation for a given
     * subscriber.
     *
     * @param subscriber The subscriber for whom the PCRF data allocation is to be
     *            retrieved.
     * @return A string representing the PCRF data allocation details.
     * @throws SystemException If there is a system-level error.
     * @throws JSONException If there is an error in processing the JSON data.
     * @throws AlepoCustomException If there is a custom exception defined by Alepo.
     *
     * @AIGeneratedComment.
     */
    public String getPCRFDataAllocation(Subscriber subscriber) throws SystemException, JSONException, AlepoCustomException
    {
        String dataAllocation = "";
        JSONObject subscriberJson = getSubscriber(subscriber, "PCRF");
        if (subscriberJson != null && subscriberJson.length() > 0)
        {
            if (subscriberJson.has("subscriber") && StringUtils.isNotBlank(subscriberJson.getString("subscriber")))
            {
                JSONObject subscriberDetails = new JSONObject(subscriberJson.getString("subscriber"));
                if (subscriberDetails.has("dataLimit"))
                {
                    Object dataLimitObject = subscriberDetails.get("dataLimit");
                    if (dataLimitObject instanceof String)
                    {
                        dataAllocation = (String) dataLimitObject;
                    }
                    else if (dataLimitObject instanceof Number)
                    {
                        dataAllocation = dataLimitObject.toString();
                    }
                    else
                    {
                        logger.error("Unexpected type for 'dataLimit': " + dataLimitObject.getClass().getName());
                    }
                    logger.debug("Data allocation limit is set to " + dataAllocation);
                }
                else
                {
                    logger.warn("No 'dataLimit' property found in subscriber details");
                    dataAllocation = "Failed to get data";
                }
            }
            else
            {
                logger.warn("No 'subscriber' property found or it is blank in subscriber JSON");
                dataAllocation = "Failed to get data";
            }
        }
        return dataAllocation;
    }


    /**
     * Retrieves subscriber information from an external system and formats it as a
     * JSONObject.
     *
     * @param childSubscriber The child subscriber whose information is to be retrieved.
     * @param externalSystem The name of the external system from which to retrieve the
     *            subscriber data.
     * @return A JSONObject containing the subscriber information from the external
     *         system.
     * @throws SystemException If there is a system-level error.
     * @throws JSONException If there is an error in processing the JSON data.
     * @throws AlepoCustomException If there is a custom exception defined by Alepo.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getSubscriber(Subscriber childSubscriber, String externalSystem) throws SystemException, JSONException, AlepoCustomException
    {
        ExternalAPIMethodCallFacade externalAPIMethodCallFacade;
        JSONObject subscriberJSON = null;
        try
        {
            externalAPIMethodCallFacade = new ExternalAPIMethodCallFacade(externalSystem);
        }
        catch (NoSuchProvisioningTargetsException e)
        {
            return subscriberJSON;
        }
        DelegateContext context = new DelegateContext();
        context.setValue("subscriberid", childSubscriber.getSubscriberId());
        context.setValue("subscriberindex", childSubscriber.getSubscriberIndex());
        context.setValue("callMethod", "getSubscriber");
        subscriberJSON = new JSONObject(externalAPIMethodCallFacade.getSubscriber(context).toString());
        return subscriberJSON;
    }
}
