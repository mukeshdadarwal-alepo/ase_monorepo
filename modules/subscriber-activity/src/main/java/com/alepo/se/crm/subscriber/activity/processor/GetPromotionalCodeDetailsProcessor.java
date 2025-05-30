package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.pc.model.Plan;
import com.alepo.se.crm.pc.service.PlanLocalServiceUtil;
import com.alepo.se.crm.pc.service.TagsAndTokensLocalServiceUtil;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang.StringUtils;


/**
 * Handles the processing of requests to retrieve promotional code details.
 *
 * This class extends RequestProcessorAbstract and is responsible for implementing the
 * logic to process requests related to promotional codes. It may interact with databases
 * or other services to fetch and return the details of promotional codes as per business
 * requirements.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GetPromotionalCodeDetailsProcessor extends RequestProcessorAbstract
{

    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Constructor for GetPromotionalCodeDetailsProcessor. It initializes the processor
     * and potentially throws an AlepoCustomException if the initialization fails. The
     * constructor is responsible for setting up any necessary state or configurations
     * required for the processor to function correctly.
     *
     * @throws AlepoCustomException If there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public GetPromotionalCodeDetailsProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and generates a response based on the delegate
     * context provided. The method handles the business logic associated with the
     * request, such as validating inputs, applying business rules, and preparing the
     * appropriate DelegateResponse object.
     *
     * @param ctx The delegate context containing information about the request.
     * @return The DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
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
            JSONObject json = JSONFactoryUtil.createJSONObject();
            JSONArray locationArray = JSONFactoryUtil.createJSONArray();
            JSONArray subscriptionTokensArray = JSONFactoryUtil.createJSONArray();
            JSONArray crmChannelTagArray = JSONFactoryUtil.createJSONArray();
            JSONArray tokenArray = JSONFactoryUtil.createJSONArray();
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
                    String query = "select serviceoptions.PROVIDESTOKENS from serviceoptions left join planserviceoptions on serviceoptions.SERVICEOPTIONINDEX=planserviceoptions.SERVICEOPTIONINDEX and serviceoptions.companyId = planserviceoptions.companyId where serviceoptions.companyId = ${CompanyId} and planserviceoptions.PLANINDEX="
                            + planObj.getPlanIndex();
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
            JSONObject jsonObject = JSONFactoryUtil.createJSONObject();
            String operation = "";
            JSONObject checkEligibilityResponse = JSONFactoryUtil.createJSONObject();
            JSONArray prototionruleCoupons = JSONFactoryUtil.createJSONArray();
            if (ctx.containsKey("operation"))
                operation = ctx.getStringValue("operation");
            else
                operation = getConfigurationParamName();
            if (StringUtils.isNotEmpty(ctx.getStringValue("operation")) && ctx.getStringValue("operation").equals("getList"))
            {
                autoPurchaseOfferURL = provisioningTargets.getWebServiceEndPoint() + "/promotionrule";
                jsonObject.put("type", "promotionRegistration");
                JSONObject filterObject = JSONFactoryUtil.createJSONObject();
                filterObject.put("subscriberLocation", locationArray);
                filterObject.put("channels", crmChannelTagArray);
                filterObject.put("subscriptionToken", subscriptionTokensArray);
                filterObject.put("planTags", tokenArray);
                filterObject.put("contract", contract);
                jsonObject.put("filter", filterObject);
                restResponse = restClient.postFFM(autoPurchaseOfferURL, jsonObject);
                String restResponse_string = restClient.postPromotionruleAPI(autoPurchaseOfferURL, jsonObject);
                prototionruleCoupons = JSONFactoryUtil.createJSONArray(restResponse_string);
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
                checkEligibilityResponse = JSONFactoryUtil.createJSONObject(restResponse_string);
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
        catch (SystemException | PortalException e)
        {
            logger_.error("Error occurred while instantiating restclient " + e);
        }
        return response;
    }
}