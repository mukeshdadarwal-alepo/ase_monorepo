package com.alepo.se.crm.subscriber.activity.processor.voucher;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.provisioning.helper.RestClientCache;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.helper.ContextHelperUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.HttpUtil;

import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.MDC;
import org.json.JSONException;


/**
 * The class RefillAccountFacade allows to perform refill operations using physical
 * voucher and offer id on a subscriber's account.
 */
public class RefillAccountFacade
{

    /** The operation. */
    final private String operation;
    /** The rest client. */
    private AlepoRESTClient restClient;
    /** The provisioning targets. */
    private ProvisioningTargets provisioningTargets;
    /** The logger_. */
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    /** The recharge with offer url. */
    private String rechargeWithOfferURL;
    /** The recharge with voucher url. */
    private String rechargeWithVoucherURL;
    /** Constant for the Provisioning target */
    private static final String targetConstant = "ApplicationGateWay";
    /** Constant for RestClient */
    private static final String restClientConstant = "httpRestClient";
    /** Constant for rechargeWithVoucherURL */
    private static final String rechargeWithVoucherURLConstant = "/subscriber/";
    /** Constant for rechargeWithOfferURLConstant */
    private static final String rechargeWithOfferURLConstant = "/recharge/offer/";
    /** Refill Account by offer */
    private static final String refillAccountByVoucher = "refillAccountByVoucher";


    /**
     * Instantiates a new refill account facade.
     * 
     * @param operationCode the operation code
     * @throws AlepoCustomException the alepo custom exception
     */
    public RefillAccountFacade(String operationCode) throws AlepoCustomException
    {
        this.operation = operationCode;
    }


    private void initialize() throws AlepoCustomException
    {
        try
        {
            if (provisioningTargets == null)
            {
                provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(targetConstant);
                logger_.info("provisioningTargets : " + provisioningTargets);
            }
            if (restClient == null)
            {
                restClient = RestClientCache.getInstance().getCachedRestClient(restClientConstant);
                logger_.info("restClient : " + restClient);
            }
            if (rechargeWithVoucherURL == null || rechargeWithOfferURL == null)
            {
                String webServiceEndPoint = provisioningTargets.getWebServiceEndPoint();
                rechargeWithVoucherURL = webServiceEndPoint + rechargeWithVoucherURLConstant;
                rechargeWithOfferURL = webServiceEndPoint + rechargeWithOfferURLConstant;
            }
        }
        catch (Exception e)
        {
            logger_.error("Error occurred while initializing RefillAccountFacade: " + e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_INITIATE_RECHARGE_CLIENT, e);
        }
    }


    /**
     * Refills the account using physical voucher.
     * 
     * @param ctx the ctx
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    public DelegateResponse refillWithPhysicalVoucher(DelegateContext ctx) throws AlepoCustomException
    {
        initialize();
        addParametersToRestClient(ctx);
        logger_.info("Data recieved for refill with physical voucher : ");
        return executeRefillByPhysicalVocuher();
    }


    private void addEmptyVoucherId()
    {
        try
        {
            Map<String, String> configuration = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "cardRecharge");
            boolean isScratchCardEnabled = Boolean.parseBoolean(configuration.get("scratchCardEnabled"));
            if (isScratchCardEnabled && refillAccountByVoucher.equalsIgnoreCase(operation))
            {
                restClient.addParameter("voucherId", StringPool.BLANK);
            }
        }
        catch (SystemException e)
        {
            logger_.error(e);
        }
    }


    /**
     * Executes the refill using physical voucher.
     * 
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    private DelegateResponse executeRefillByPhysicalVocuher() throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        RestResponse restResponse = restClient.post(rechargeWithVoucherURL + restClient.getParameter("subscriberId") + StringPool.FORWARD_SLASH
                + "recharge" + StringPool.FORWARD_SLASH + "voucher");
        int statusCode = restResponse.getStatusCode();
        String statusMessage = StringPool.BLANK;
        JSONObject restResponseDetails = restResponse.getResponseObject().getJSONObject("details");
        try
        {
            if (!(statusCode == 200 || statusCode == 0) && restResponseDetails != null)
            {
                statusMessage = GetterUtil.getString(restResponseDetails.getString("errorMessage"),
                        StringPool.BLANK);
            }
        }
        catch (JSONException e)
        {
            logger_.trace(e);
            statusMessage = GetterUtil.getString(restResponse.getStatusMessage(), StringPool.BLANK);
        }
        logger_.debug(" statusCode after executeRefillByPhysicalVocuher  : " + statusCode);
        if (statusCode == 200 || statusCode == 0)
        {
            statusMessage = GetterUtil.getString(restResponse.getStatusMessage(), StringPool.BLANK);
            logger_.debug("Refill successful : " + statusMessage);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        else if (statusCode == 400)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_FOR_TARGET_MISSING, statusMessage);
        }
        else if (statusCode == 401)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_AUTHENTICATION_FAILURE, statusMessage);
        }
        else if (statusCode == 404)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_TARGET_SYSTEM_NOT_AVAILABLE, statusMessage);
        }
        else if (statusCode == 500)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_TARGET_SYSTEM_ERROR, statusMessage);
        }
        else
        {
            logger_.error("Failed to Refill StatusCode : " + statusCode);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_RECHARGE_WITH_VOUCHER, statusMessage);
        }
        return response;
    }


    /**
     * Refills the account using offer id.
     * 
     * @param ctx the ctx
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    public DelegateResponse refillByOfferID(DelegateContext ctx) throws AlepoCustomException
    {
        initialize();
        addParametersToRestClient(ctx);
        logger_.info("Data recieved for refill with offer : ");
        return executeRefillByOfferID();
    }


    /**
     * Executes the refill using offer id.
     * 
     * @return the delegate response
     * @throws AlepoCustomException the alepo custom exception
     */
    private DelegateResponse executeRefillByOfferID() throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        logger_.info("rechargeWithOfferURL URLString: " + rechargeWithOfferURL + restClient.getParameter("offerId") + StringPool.FORWARD_SLASH
                + HttpUtil.encodePath(restClient.getParameter("subscriberId")));
        RestResponse restResponse = restClient.post(rechargeWithOfferURL + restClient.getParameter("offerId") + StringPool.FORWARD_SLASH
                + HttpUtil.encodePath(restClient.getParameter("subscriberId")));
        int statusCode = restResponse.getStatusCode();
        logger_.info("statusCode in  executeRefillByOfferID: " + statusCode);
        String statusMessage = StringPool.BLANK;
        try
        {
            if (statusCode != 200 && statusCode != 0)
            {
                statusMessage = GetterUtil.getString(restResponse.getResponseObject().getJSONObject("details").getString("errorMessage"),
                        StringPool.BLANK);
            }
        }
        catch (JSONException e)
        {
            logger_.trace(e);
            statusMessage = GetterUtil.getString(restResponse.getStatusMessage(), StringPool.BLANK);
        }
        if (statusCode == 200 || statusCode == 0)
        {
            statusMessage = GetterUtil.getString(restResponse.getStatusMessage(), StringPool.BLANK);
            logger_.debug("Refill successful : " + statusMessage);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        else if (statusCode == 400)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_FOR_TARGET_MISSING, statusMessage);
        }
        else if (statusCode == 401)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_AUTHENTICATION_FAILURE, statusMessage);
        }
        else if (statusCode == 404)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_TARGET_SYSTEM_NOT_AVAILABLE, statusMessage);
        }
        else if (statusCode == 500)
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_TARGET_SYSTEM_ERROR, statusMessage);
        }
        else
        {
            logger_.error("Failed to Refill StatusCode : " + statusCode);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_RECHARGE_WITH_OFFER, statusMessage);
        }
        return response;
    }


    /**
     * Adds the parameters to rest client.
     * 
     * @param ctx the ctx
     * @throws AlepoCustomException the alepo custom exception
     */
    private void addParametersToRestClient(DelegateContext ctx) throws AlepoCustomException
    {
        if (ctx.getKeyparamMap().isEmpty())
        {
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_INVALID_DATA_RECEIVED);
        }
        else
        {
            Map<String, Object> keyparamMap = ctx.getKeyparamMap();
            Set<Entry<String, Object>> entrySet = keyparamMap.entrySet();
            for (Entry<String, Object> entry : entrySet)
            {
                if (skipAddingKey(entry))
                {
                    restClient.addParameter((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        addEmptyVoucherId();
        restClient.addParameter("actor", ContextHelperUtil.getActor());
        restClient.addParameter("customerIp", ContextHelperUtil.getActorIP());
        restClient.addParameter("subsystem", ContextHelperUtil.getSubsystem());
        restClient.addParameter("rechargeContextId ", UIHelper.getNonNullStringValue(MDC.get("RequestId")));
        restClient.addParameter("transactionId  ", UIHelper.getNonNullStringValue(MDC.get("RequestId")));
        logger_.info("######################*****************##########" + ctx.getKeyparamMap());
    }


    private boolean skipAddingKey(Entry<String, Object> entry)
    {
        return entry.getValue().getClass().getName().equalsIgnoreCase(String.class.getName()) && StringUtils.isNotEmpty((String) entry.getValue())
                && !"loggedInUserId".equalsIgnoreCase(entry.getKey()) && !"pcOfferTable_length".equalsIgnoreCase(entry.getKey())
                && !"process_dateStamp".equalsIgnoreCase(entry.getKey()) && !"struts_action".equalsIgnoreCase(entry.getKey())
                && !"subscriberIndex".equalsIgnoreCase(entry.getKey()) && !"subscriptionIdentifier".equalsIgnoreCase(entry.getKey())
                && !"CMD".equalsIgnoreCase(entry.getKey());
    }
}
