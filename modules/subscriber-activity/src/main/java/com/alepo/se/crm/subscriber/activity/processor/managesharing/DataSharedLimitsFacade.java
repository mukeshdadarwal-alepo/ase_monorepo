/**
 * 
 */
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
 * @author alepo
 *
 */
public class DataSharedLimitsFacade
{

    /** The logger_. */
    private static Log logger = LogFactoryUtil.getLog(DataSharedLimitsFacade.class);
    /** The operation. */
    private String operation;


    public DataSharedLimitsFacade()
    {
    }


    /**
     * 
     */
    public DataSharedLimitsFacade(String operation)
    {
        this.operation = operation;
    }


    /**
     * 
     * This method returns the child list.
     * 
     * @param subscriber
     * @return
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
     * Get JSON data, that contains Plan name, MSISDN, IMSI, Expiry date, PSRF Data
     * allocation.
     * 
     * Parameter "childList" is Custom Query result set. Which is List<Object<Object[]>)
     * 
     * @param childList
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws NumberFormatException
     * @throws JSONException
     * @throws AlepoCustomException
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
     * It returns JSON data, that contains Plan name, MSISDN, IMSI, Expiry date, PSRF Data
     * allocation.
     * 
     * @param subscriber
     * @param childSubscriber
     * @return
     * @throws PortalException
     * @throws SystemException
     * @throws JSONException
     * @throws AlepoCustomException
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
     * 
     * @param childSubscriber
     * @return
     * @throws SystemException
     * @throws NoSuchProvisioningTargetsException
     * @throws JSONException
     * @throws AlepoCustomException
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
     * 
     * @param childSubscriber
     * @return
     * @throws SystemException
     * @throws NoSuchProvisioningTargetsException
     * @throws JSONException
     * @throws AlepoCustomException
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
