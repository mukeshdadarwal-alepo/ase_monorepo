package com.alepo.se.crm.subscriber.activity.processor.promotionoffer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.UUID;

import org.apache.commons.collections.CollectionUtils;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateHandlerThreadLocal;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.NoSuchOperationsEventException;
import com.alepo.product.ase.model.OperationsEvent;
import com.alepo.product.ase.model.ProvisioningTargets;
import com.alepo.product.ase.model.ServiceOptions;
import com.alepo.product.ase.model.ServicesTransactions;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.model.SubscriberDetail;
import com.alepo.product.ase.model.SubscriptionIdentifier;
import com.alepo.product.ase.provisioning.helper.ProvisioningHelper;
import com.alepo.product.ase.service.OperationsEventLocalServiceUtil;
import com.alepo.product.ase.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.product.ase.service.ServiceOptionsLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberDetailLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.product.ase.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.porcessor.history.SubscriberOperationsErrorHistoryUtil;
import com.alepo.se.crm.subscriber.activity.porcessor.history.SubscriberOperationsHistoryUtil;
import com.alepo.se.crm.subscriber.activity.processor.voucher.RefillAccountFacade;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.security.auth.UserObjectThreadLocal;
import com.liferay.portal.security.auth.UserThreadObject;


/**
 * This class is used to trigger an operation and log the same in operation history table.
 * 
 * @author vijesh.kirodian
 *
 */
public class InitiatePromotionalOfferProcessor implements Runnable
{

    private final static Log logger = LogFactoryUtil.getLog(InitiatePromotionalOfferProcessor.class);
    private DelegateContext context = new DelegateContext();


    public InitiatePromotionalOfferProcessor(DelegateContext context)
    {
        this.context = context;
    }


    @Override
    public void run()
    {
        InitiatePromotionalOfferProcessor.initiatePromotionalOffer(this.context);
    }


    public static DelegateResponse initiatePromotionalOffer(DelegateContext context)
    {
        logger.info("Called Initiate Promotional Offer");
        DelegateContext ctx = new DelegateContext();
        ctx.getKeyparamMap().putAll(context.getKeyparamMap());
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        if (ctx.containsKey("offerId") && (ctx.containsKey("promotionalCode") || ctx.containsKey("promotioncode")))
        {
            ctx.setValue("promotionType", "Promo Code");
            ctx.setValue("purchasedPlanOrService", ctx.getStringValue("ProductName"));
            ctx.setValue("promotionalOfferName", ctx.getStringValue("promotionalOfferName"));
            response = callRefillByOfferAPI(ctx, context, response);
        }
        else
        {
            try
            {
                String operation = context.getOperationCode();
                String flag = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                        "enableAutoPromotionalOfferOnPurchaseService");
                boolean enabled = GetterUtil.getBoolean(flag, false);
                logger.info("Auto promotional offer on service purchase enabled? : " + enabled);
                if ("purchaseService".equals(operation) && enabled)
                {
                    List<Object[]> offers = callPromotionalManagerAPI(ctx);
                    if (!CollectionUtils.isEmpty(offers))
                    {
                        for (Object[] offer : offers)
                        {
                            ctx.setValue("offerId", String.valueOf(offer[0]));
                            ctx.setValue("promotionalOfferName", String.valueOf(offer[1]));
                            ctx.setValue("promotionalCode", "DummyPromoCode");
                            ctx.setValue("promotionType", "Automated");
                            ctx.setValue("purchasedPlanOrService", ctx.getStringValue("serviceName"));
                            logger.info("Calling Refill API with offerId:" + offer[0] + " promotionalOfferName:" + offer[1]);
                            callRefillByOfferAPI(ctx, context, response);
                        }
                    }
                }
            }
            catch (SystemException e)
            {
                logger.error("Error while getting system config for  enableAutoPromotionalOfferOnPurchaseService", e);
            }
        }
        return response;
    }


    private static DelegateResponse callRefillByOfferAPI(DelegateContext ctx, DelegateContext context, DelegateResponse _response)
    {
        DelegateResponse response = _response;
        UserThreadObject userThreadObject = UserObjectThreadLocal.getObject();
        userThreadObject.setUser(context.getUser());
        logger.info("Invoking Refill API against promotionalCode:" + ctx.getValue("promotionalCode") + " | " + ctx.getValue("promotioncode")
                + " and Offer Id:" + ctx.getValue("offerId"));
        if (!ctx.containsKey("refillInitiatedFromOperation"))
        {
            ctx.setValue("refillInitiatedFromOperation", context.getOperationCode());
        }
        ctx.setOperationCode("refillPromotionalOffer");
        ctx.setValue("skipPayment", "true");
        ctx.setValue("transactionId", UUID.randomUUID());
        ctx.setValue("Comments", "Refill using offer");
        ctx.setValue("beneficiarSubscriberIndex", ctx.getStringValue("subscriberIndex"));
        Map<String, String> subIdentifier;
        try
        {
            subIdentifier = getSubscriberIdentifier(ctx.getStringValue("subscriberId"));
            for (Entry<String, String> set : subIdentifier.entrySet())
            {
                ctx.setValue(set.getKey(), set.getValue());
            }
        }
        catch (PortalException | SystemException | AlepoRollBackException e)
        {
            logger.info("Error in getting subscriber indentifier:", e);
            e.printStackTrace();
        }
        try
        {
            DelegateHandlerThreadLocal.getThreadObect().setContext(ctx);
            RefillAccountFacade facade = new RefillAccountFacade(ctx.getOperationCode());
            response = facade.refillByOfferID(ctx);
            OperationsEvent operationsEvent = OperationsEventLocalServiceUtil.getOperationsEvent("refillPromotionalOffer");
            SubscriberOperationsHistoryUtil.writeOperationsHistory("refillPromotionalOffer", operationsEvent, ctx);
        }
        catch (AlepoCustomException | NoSuchOperationsEventException | SystemException e)
        {
            logger.error("Error while refilling with offers " + e);
            SubscriberOperationsErrorHistoryUtil errorHistory = new SubscriberOperationsErrorHistoryUtil();
            errorHistory.writeErrorHistory(ctx, response);
        }
        return response;
    }


    private static Map<String, String> getSubscriberIdentifier(String id) throws PortalException, SystemException, AlepoRollBackException
    {
        Map<String, String> subscriberIdentifier = new HashMap<>();
        List<ServicesTransactions> servicesTransactions = SubscriberLocalServiceUtil.getActiveServicesOfSubscriber(id);
        for (ServicesTransactions txn : servicesTransactions)
        {
            if (txn.getSubscriptionIdentifierIndex() > 0)
            {
                SubscriptionIdentifier subscriptionIdentifier = SubscriptionIdentifierLocalServiceUtil
                        .getSubscriptionIdentifier(txn.getSubscriptionIdentifierIndex());
                subscriberIdentifier.put(subscriptionIdentifier.getIdentifierKey().toLowerCase(), subscriptionIdentifier.getIdentifierValue());
            }
        }
        return subscriberIdentifier;
    }


    private static List<Object[]> callPromotionalManagerAPI(DelegateContext context)
    {
        try
        {
            ProvisioningTargets provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets("PromotionalManager");
            AlepoRESTClient restClient = ProvisioningHelper.getProvisioningRestClient(provisioningTargets);
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(context.getStringValue("subscriberId"));
            SubscriberDetail subscriberDetails = SubscriberDetailLocalServiceUtil.getSubscriberDetails(context.getStringValue("subscriberId"));
            ServiceOptions serviceOptions = ServiceOptionsLocalServiceUtil.getServiceOptions(context.getStringValue("serviceOptionName"));
            String channel = context.getUser() != null ? context.getUser().getScreenName() : "";
            logger.info("Location:" + subscriber.getLocation() + " -Tags:" + subscriberDetails.getTags() + " -ServiceOptionTags:"
                    + serviceOptions.getProvidesTokens() + " -Channel:" + channel);
            restClient.addParameter("subscriberLocation", subscriber.getLocation());
            restClient.addParameter("subscriberTags", subscriberDetails.getTags());
            restClient.addParameter("serviceOptionTags", serviceOptions.getProvidesTokens());
            restClient.addParameter("channels", channel);
            String autoPurchaseOfferURL = provisioningTargets.getWebServiceEndPoint() + "/promotionrule/checkEligibility/serviceAddOn/";
            RestResponse response = restClient.post(autoPurchaseOfferURL);
            if (response.getStatusCode() == 200)
            {
                response.setStatusCode(0);
                logger.info("Promotional Manager Response:" + response.getResponseObject().toString());
                return parsePMResponse(response.getResponseObject().toString());
            }
        }
        catch (SystemException | PortalException e)
        {
            logger.error("Error occurred while instantiating restclient " + e);
        }
        return null;
    }


    private static List<Object[]> parsePMResponse(String data)
    {
        List<Object[]> offers = new ArrayList<>();
        try
        {
            JSONParser parser = new JSONParser();
            JSONObject inputJO = (JSONObject) parser.parse(data);
            boolean eligibility = (Boolean) inputJO.get("eligibility");
            logger.info("Eligibility:" + eligibility);
            if (eligibility)
            {
                JSONArray arrayJO = (JSONArray) inputJO.get("offers");
                for (Object item : arrayJO)
                {
                    JSONObject i = (JSONObject) item;
                    offers.add(new Object[]{i.get("offerId"), i.get("offerName")});
                }
            }
        }
        catch (org.json.simple.parser.ParseException e)
        {
            logger.error("Error occurred while parsing Promotional Manager response", e);
        }
        return offers;
    }
}
