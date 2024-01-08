package com.alepo.se.crm.subscriber.activity.processor;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.common.utils.ConfUtil;
import com.alepo.product.ase.model.Plan;
import com.alepo.product.ase.model.ProvisioningTargets;
import com.alepo.product.ase.provisioning.helper.ProvisioningHelper;
import com.alepo.product.ase.service.CustomQueryLocalServiceUtil;
import com.alepo.product.ase.service.PlanLocalServiceUtil;
import com.alepo.product.ase.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.product.ase.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class GetPromotionalCodeDetailsProcessor extends RequestProcessor
{

    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    public GetPromotionalCodeDetailsProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            ProvisioningTargets provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets("PromotionalManager");
            logger_.info("provi: " + provisioningTargets);
            AlepoRESTClient restClient = ProvisioningHelper.getProvisioningRestClient(provisioningTargets);
            Map<String, Object> requestMap = ctx.getKeyparamMap();
            String location = "";
            String contract = "";
            JSONObject json = new JSONObject();
            JSONArray locationArray = new JSONArray();
            JSONArray subscriptionTokensArray = new JSONArray();
            JSONArray crmChannelTagArray = new JSONArray();
            JSONArray tokenArray = new JSONArray();
            if (ctx.containsKey("type") && StringUtils.isNotEmpty(ctx.getStringValue("type")))
                restClient.addParameter("type", ctx.getStringValue("type"));
            if (ctx.containsKey("city") || ctx.containsKey("state"))
            {
                if (ctx.containsKey("city") && StringUtils.isNotEmpty(ctx.getStringValue("city")))
                {
                    location = ctx.getStringValue("city");
                    locationArray.put(ctx.getStringValue("city"));
                }
                if (ctx.containsKey("state") && StringUtils.isNotEmpty(ctx.getStringValue("state")) && !ctx.getStringValue("state").equals("0"))
                {
                    location += "," + ctx.getStringValue("state");
                    locationArray.put(ctx.getStringValue("state"));
                }
            }
            if (ctx.containsKey("contract"))
                contract = (StringUtils.isNotEmpty(ctx.getStringValue("contract")) && !ctx.getStringValue("contract").equals("None"))
                        ? ctx.getStringValue("contract")
                        : "";
            restClient.addParameter("filter", json.toString());
            if (ctx.containsKey("planName") && StringUtils.isNotEmpty(ctx.getStringValue("planName")))
            {
                Plan planObj = PlanLocalServiceUtil.getPlan(ctx.getStringValue("planName"));
                if (planObj != null)
                {
                    String planTags = "";
                    planTags = TagsAndTokensLocalServiceUtil.getTag(planObj.getPlanIndex(), Plan.class);
                    List<String> planTagList = Stream.of(planTags.split(",")).collect(Collectors.toList());
                    logger_.info("planTagList : " + planTagList);
                    for (String PT : planTagList)
                        tokenArray.put(PT);
                    planObj.getPlanIndex();
                    String query = "select serviceoptions.PROVIDESTOKENS from serviceoptions left join planserviceoptions on serviceoptions.SERVICEOPTIONINDEX=planserviceoptions.SERVICEOPTIONINDEX\r\n"
                            + "where  planserviceoptions.PLANINDEX=" + planObj.getPlanIndex();
                    List<String> subscripTionTOKENS = (List) CustomQueryLocalServiceUtil.queryResultSet(query, 1000);
                    for (String sToken : subscripTionTOKENS)
                    {
                        if (StringUtils.isNotEmpty(sToken))
                            subscriptionTokensArray.put(sToken);
                    }
                }
            }
            Map<String, String> CrmChannelTagMap = ConfUtil.getInstance().getKeyValues("[CrmChannelTag]", "admin.conf");
            String crmChannelTag = CrmChannelTagMap.get("channelTag");
            List<String> crmChennelTagList = Stream.of(crmChannelTag.split(",")).collect(Collectors.toList());
            for (String crmTag : crmChennelTagList)
            {
                if (StringUtils.isNotEmpty(crmTag))
                    crmChannelTagArray.put(crmTag);
            }
            RestResponse restResponse;
            String autoPurchaseOfferURL = "";
            JSONObject jsonObject = new JSONObject();
            String operation = "";
            JSONObject checkEligibilityResponse = new JSONObject();
            JSONArray prototionruleCoupons = new JSONArray();
            if (ctx.containsKey("operation"))
                operation = ctx.getStringValue("operation");
            else
                operation = getConfigurationParamName();
            if (StringUtils.isNotEmpty(ctx.getStringValue("operation")) && ctx.getStringValue("operation").equals("getList"))
            {
                autoPurchaseOfferURL = provisioningTargets.getWebServiceEndPoint() + "/promotionrule";
                jsonObject.put("type", "promotionRegistration");
                JSONObject filterObject = new JSONObject();
                filterObject.put("subscriberLocation", locationArray);
                filterObject.put("channels", crmChannelTagArray);
                filterObject.put("subscriptionToken", subscriptionTokensArray);
                filterObject.put("planTags", tokenArray);
                filterObject.put("contract", contract);
                jsonObject.put("filter", filterObject);
                restResponse = restClient.postFFM(autoPurchaseOfferURL, jsonObject);
                String restResponse_string = restClient.postPromotionruleAPI(autoPurchaseOfferURL, jsonObject);
                prototionruleCoupons = new JSONArray(restResponse_string);
            }
            else
            {
                String promoCode = "";
                if (ctx.containsKey("promoCode") && StringUtils.isNotEmpty(ctx.getStringValue("promoCode")))
                    promoCode = ctx.getStringValue("promoCode");
                jsonObject.put("subscriberLocation", locationArray);
                jsonObject.put("contract", contract);
                jsonObject.put("promoCode", promoCode);
                jsonObject.put("type", "promotionRegistration");
                jsonObject.put("channels", crmChannelTagArray);
                jsonObject.put("subscriptionToken", subscriptionTokensArray);
                jsonObject.put("planTags", tokenArray);
                autoPurchaseOfferURL += provisioningTargets.getWebServiceEndPoint() + "/promotionrule/checkEligibility";
                restResponse = restClient.postFFM(autoPurchaseOfferURL, jsonObject);
                String restResponse_string = restClient.postPromotionruleAPI(autoPurchaseOfferURL, jsonObject);
                checkEligibilityResponse = new JSONObject(restResponse_string);
            }
            logger_.info("RESPONSE:" + restResponse);
            if (restResponse.getStatusCode() == 200)
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
                if (checkEligibilityResponse.has("eligibility"))
                {
                    if (checkEligibilityResponse.getString("eligibility").equals("false"))
                    {
                        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_INFO);
                    }
                    logger_.info("Promotional Manager Response:" + checkEligibilityResponse.toString());
                    response.setValue("res", checkEligibilityResponse.toString());
                }
                else
                {
                    response.setValue("res", prototionruleCoupons.toString());
                }
            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_COUPON_CODE);
            }
        }
        catch (SystemException | PortalException | JSONException e)
        {
            logger_.error("Error occurred while instantiating restclient " + e);
        }
        return response;
    }
}