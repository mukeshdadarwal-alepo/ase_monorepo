package com.alepo.se.crm.subscriber.activity.processor.bonusPoint;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.exception.NoSuchTagsAndTokensException;
import com.alepo.se.crm.pc.model.TagsAndTokens;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.voucher.ListOfferFacade;
import com.alepo.se.crm.subscriber.activity.processor.voucher.ListPCOfferProcessor;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONObject;

import org.osgi.service.component.annotations.Component;


/**
 * The class ListPCReedemOffersProcessor lists redemption offers of product catalogue and
 * converts the offer cost to equivalent reward points.
 * 
 */
@Component(service = RequestProcessorAbstract.class)
public class ListPCReedemOffersProcessor extends ListPCOfferProcessor
{

    public ListPCReedemOffersProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            JSONArray jsonArray = validateAndConvertOfferPriceInPoint(subscriber, ctx.getOperationCode());
            List<Map<String, String>> mapObj = createRowMap(jsonArray, subscriber.getProductIndex(), "redemptionOffers");
            response.setValue("rowMap", mapObj.toArray(new Map[mapObj.size()]));
        }
        catch (SystemException se)
        {
            logger_.error(se);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_ERROR_IN_CONVERTING_OFFER_COST_REWARD_POINT, se.getMessage());
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e);
            response.setStatus(e);
        }
        catch (JSONException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_ERROR_IN_CONVERTING_OFFER_COST_REWARD_POINT, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        return response;
    }


    /**
     * Fetches the offer, validates and converts the price in point as per the reward
     * policy.
     * 
     * @param subscriber
     * @param operation
     * @return
     * @throws AlepoCustomException
     * @throws SystemException
     * @throws AlepoRollBackException
     * @throws JSONException
     */
    public JSONArray validateAndConvertOfferPriceInPoint(Subscriber subscriber, String operation)
            throws AlepoCustomException, SystemException, AlepoRollBackException, JSONException
    {
        ListOfferFacade facade = new ListOfferFacade(operation);
        JSONArray jsonArray = facade.listDataPassOffer(getConfigurationParamName());
        if (jsonArray.length() > 0)
        {
            facade.calculatePointCost(jsonArray, subscriber.getPIndex());
        }
        else
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_RECORD_NOT_FOUND, getConfigurationParamName());
        }
        return jsonArray;
    }


    /**
     * Converts JSON array into row map.
     * 
     * @param jsonArray
     * @return
     * @throws JSONException
     * @throws SystemException
     */
    private List<Map<String, String>> createRowMap(JSONArray jsonArray, long planIndex, String tagsKeys) throws JSONException, SystemException
    {
        List<Map<String, String>> mapObj = new ArrayList<Map<String, String>>();
        String planToken = getSubscriberPlansTokens(planIndex);
        logger_.debug("planToken configured for planIndex[" + planIndex + "] is [" + planToken + "]");
        String tags = GetterUtil.getString(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "PCTAGS", tagsKeys));
        logger_.debug("offers size in jsonArray to filter:: " + jsonArray.length());
        for (int index = 0; index < jsonArray.length(); index++)
        {
            boolean flag = false;
            Map<String, String> parameterMap = createParameterMap();
            JSONObject jsonObject = jsonArray.getJSONObject(index);
            logger_.debug("jsonObject tags String :: " + jsonObject.getString("tags"));
            if (!planToken.isEmpty())
            {
                logger_.debug("plan token is not empty so filtering on basis of plan token:: " + planToken);
                String redeemOfferTagArray[] = jsonObject.getString("tags").replace("\"", "").replace("[", "").replace("]", "").split(",");
                for (int i = 0; i < redeemOfferTagArray.length; i++)
                {
                    logger_.debug("checking for planToken :: " + planToken + " and redeemOfferTag :: " + redeemOfferTagArray[i] + " --- result :: "
                            + planToken.contains(redeemOfferTagArray[i]));
                    if (planToken.contains(redeemOfferTagArray[i]))
                    {
                        flag = true;
                        break;
                    }
                    else
                    {
                        flag = false;
                    }
                }
                if (flag)
                {
                    mapObj = addOfferToParameterMap(mapObj, parameterMap, jsonObject);
                }
            }
            else
            {
                logger_.debug("planTags are not configured so filtering not required");
                mapObj = addOfferToParameterMap(mapObj, parameterMap, jsonObject);
            }
        }
        logger_.debug(mapObj.size() + " Redeem offers found!");
        return mapObj;
    }


    private List<Map<String, String>> addOfferToParameterMap(List<Map<String, String>> mapObj, Map<String, String> parameterMap,
            JSONObject jsonObject) throws JSONException
    {
        parameterMap.put("offerId", jsonObject.getString("id"));
        parameterMap.put("name", jsonObject.getString("name"));
        parameterMap.put("price", jsonObject.getString("price"));
        parameterMap.put("description", jsonObject.getString("description"));
        parameterMap.put("pointCost", jsonObject.getString("pointCost"));
        mapObj.add(parameterMap);
        return mapObj;
    }


    private String getSubscriberPlansTokens(long planIndex)
    {
        String planTag = "";
        try
        {
            List<TagsAndTokens> tagsList = TagsAndTokensLocalServiceUtil.getTagsAndTokensListByPlan(planIndex);
            if (tagsList.size() > 0)
            {
                planTag = tagsList.toString();
            }
        }
        catch (NoSuchTagsAndTokensException e)
        {
            logger_.warn("No such tags and tokens exist with given info: " + e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error("Error occurred: " + e.getMessage());
        }
        return planTag;
    }


    /**
     * Creates the parameter map.
     * 
     * @return the map
     */
    private Map<String, String> createParameterMap()
    {
        return new HashMap<String, String>();
    }
}
