package com.alepo.se.crm.subscriber.activity.processor.promotionoffer;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.pc.model.ServiceOptions;
import com.alepo.se.crm.pc.service.ServiceOptionsLocalServiceUtil;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsErrorHistoryUtil;
import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsHistoryUtil;
import com.alepo.se.crm.subscriber.activity.processor.voucher.RefillAccountFacade;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.model.SubscriptionIdentifier;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriptionIdentifierLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.MDCHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Company;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.CompanyLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.UUID;

import org.apache.commons.collections.CollectionUtils;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;


/**
 * The InitiatePromotionalOfferProcessor class is responsible for processing the
 * initiation of promotional offers. It implements the Runnable interface, allowing it to
 * be executed on a separate thread.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class InitiatePromotionalOfferProcessor implements Runnable
{

    private final static Log logger = LogFactoryUtil.getLog(InitiatePromotionalOfferProcessor.class);
    /**
     * An instance of DelegateContext used throughout the processor for carrying
     * context-specific information.
     *
     * @AIGeneratedComment.
     */
    private DelegateContext ctx = new DelegateContext();
    private UserThreadObject userThreadObject;
    private String requestId;
    private long companyId;


    /**
     * Constructs an InitiatePromotionalOfferProcessor with the given context, response,
     * request ID, and user thread object.
     *
     * @param context The delegate context to be used in the processing.
     * @param delegateResponse The initial delegate response object.
     * @param requestId The unique identifier for the request.
     * @param userThreadObject The user thread object containing user-specific data for
     *            processing.
     *
     * @AIGeneratedComment.
     */
    public InitiatePromotionalOfferProcessor(DelegateContext context, DelegateResponse delegateResponse, String requestId,
            UserThreadObject userThreadObject, long companyId)
    {
        this.ctx = context;
        this.requestId = requestId;
        this.userThreadObject = userThreadObject;
        this.companyId = companyId;
    }


    /**
     * The entry point for the thread when an object implementing interface Runnable is
     * used to create a thread. This method contains the core logic that the thread will
     * execute.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        try
        {
            MDCHelper.put("RequestId", requestId);
            MDCHelper.put("companyId", Long.toString(companyId));
            Optional.ofNullable(companyId).filter(id -> id > 0).map(CompanyLocalServiceUtil::fetchCompany).map(Company::getWebId)
                    .ifPresent(webId -> MDCHelper.put("webId", webId));
            CompanyThreadLocal.setCompanyId(companyId);
            UserObjectThreadLocal.setObject(this.userThreadObject);
            InitiatePromotionalOfferProcessor.initiatePromotionalOffer(ctx);
        }
        finally
        {
            this.requestId = null;
            this.companyId = 0;
            this.userThreadObject = null;
            this.ctx = null;
            CompanyThreadLocal.setCompanyId(0L);
            UserObjectThreadLocal.remove();
        }
    }


    /**
     * Initiates a promotional offer based on the provided delegate context.
     *
     * @param context The delegate context containing information required to initiate the
     *            offer.
     * @return A DelegateResponse object representing the outcome of the initiation
     *         process.
     *
     * @AIGeneratedComment.
     */
    public static DelegateResponse initiatePromotionalOffer(DelegateContext context)
    {
        logger.info("Called Initiate Promotional Offer");
        DelegateContext ctx = new DelegateContext();
        ctx.getKeyparamMap().putAll(context.getKeyparamMap());
        DelegateResponse response = new DelegateResponse();
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        if (ctx.containsKey("offerId") && !ctx.getValue("offerId").equals(StringPoolExt.BLANK)
                && ((ctx.containsKey("promotionalCode") && !ctx.getValue("promotionalCode").equals(StringPoolExt.BLANK))
                        || (ctx.containsKey("promotioncode") && !ctx.getValue("promotioncode").equals(StringPoolExt.BLANK))))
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


    /**
     * Calls the Refill By Offer API using the provided contexts and updates the response
     * accordingly.
     *
     * @param ctx The delegate context to use for the API call.
     * @param context Another delegate context to use for additional information.
     * @param _response The response object to be updated based on the API call result.
     * @return The updated delegate response after the API call.
     *
     * @AIGeneratedComment.
     */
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
            logger.info("Error in getting subscriber indentifier: " + e.getMessage());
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


    /**
     * Retrieves the subscriber identifier based on the provided ID.
     *
     * @param id The unique identifier for the subscriber.
     * @return A map containing the subscriber identifier details.
     * @throws PortalException If a portal-related exception occurs.
     * @throws SystemException If a system-level exception occurs.
     * @throws AlepoRollBackException If an exception related to Alepo's rollback
     *             mechanism occurs.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Calls the Promotional Manager API with the provided delegate context and returns
     * the response.
     *
     * @param context The delegate context containing necessary information for the API
     *            call.
     * @return A list of object arrays representing the API response data.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Parses the promotional manager response data into a list of object arrays.
     *
     * @param data The string data received from the promotional manager response.
     * @return A list of object arrays representing the parsed data.
     *
     * @AIGeneratedComment.
     */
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
