package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServiceTransactionsBankMappingLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONArray;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.List;


/**
 * The FetchServiceBanks class is responsible for fetching bank details for various
 * services such as OCS and PCRF. It extends the RequestProcessorAbstract class and
 * implements the logic to process requests related to service bank fetching.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FetchServiceBanks extends RequestProcessorAbstract
{

    /**
     * Constructs a new FetchServiceBanks instance with the specified configuration
     * parameter. This constructor may initialize internal state or perform validation on
     * the configuration parameter.
     *
     * @param configurationParam A configuration parameter used to initialize the
     *            FetchServiceBanks instance.
     * @throws AlepoCustomException If there is an error during initialization caused by
     *             an invalid configuration parameter.
     *
     * @AIGeneratedComment.
     */
    public FetchServiceBanks(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /**
     * Processes the incoming request and returns a response. This method acts as the
     * entry point for handling requests in the FetchServiceBanks class. It may delegate
     * to other methods to fetch bank details and perform additional logic.
     *
     * @param ctx The context of the current delegate execution.
     * @return The response encapsulating the result of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            List<String> APIToInvoke = Arrays.asList(getConfigurationParamName().split(","));
            fetchOCSBanks(ctx);
            response.setValue("serviceEndDate", ctx.getValue("serviceEndDate"));
            response.setValue("banks", ctx.getValue("OCSBanks"));
            if (APIToInvoke.contains("PCRF"))
            {
                fetchPCRFBanks(ctx);
                response.setValue("accumulators", ctx.getValue("accumulators"));
                response.setValue("datapasses", ctx.getValue("datapasses"));
            }
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Failed to fetch Banks " + e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), e.getErrorMessage());
        }
        catch (SystemException | PortalException e)
        {
            logger_.error("Failed to fetch Banks " + e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INVALID_SERVICETRANSACTIONINDEX);
        }
        return response;
    }


    /**
     * Fetches PCRF (Policy and Charging Rules Function) bank details from the system and
     * populates them into the provided DelegateContext. This method may communicate with
     * external systems or databases to retrieve the necessary information.
     *
     * @param ctx The context of the current delegate execution.
     * @throws NoSuchProvisioningTargetsException If the provisioning targets cannot be
     *             found during the fetch operation.
     * @throws SystemException If there is a system-level error during the fetch
     *             operation.
     * @throws AlepoCustomException If there is a custom exception defined by Alepo during
     *             the fetch operation.
     * @throws JSONException If there is an error in JSON processing during the fetch
     *             operation.
     *
     * @AIGeneratedComment.
     */
    private void fetchPCRFBanks(DelegateContext ctx) throws NoSuchProvisioningTargetsException, SystemException, AlepoCustomException, JSONException
    {
        String subscriberId = ctx.getStringValue("subscriberId");
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        ProvisioningTargets provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets("PCRF");
        AlepoRESTClient restClient = ProvisioningHelper.getProvisioningRestClient(provisioningTargets);
        String url = provisioningTargets.getWebServiceEndPoint() + "subscriptions/" + subscriberId + "/limits";
        if (subscriberDetail.isIsMbr() || subscriberDetail.getMbrUserIndex() != 0)
        {
            logger_.info("subscriber is parent " + subscriberDetail.isIsMbr() + " or subscriber is chid " + subscriberDetail.getMbrUserIndex());
            url = provisioningTargets.getWebServiceEndPoint() + "subscriptions/" + subscriberId + "/shared/limits";
        }
        JSONObject jsonArray = invokePCRFAPI(url, restClient, ctx.getOperationCode());
        ctx.setValue("accumulators", jsonArray);
        url = provisioningTargets.getWebServiceEndPoint() + "subscriptions/" + subscriberId + "/datapass";
        jsonArray = invokePCRFAPI(url, restClient, ctx.getOperationCode());
        ctx.setValue("datapasses", jsonArray);
    }


    /**
     * Invokes the PCRF (Policy and Charging Rules Function) API with the specified
     * operation. This method uses the provided REST client to make an HTTP request to the
     * given URL and perform the operation.
     *
     * @param url The URL of the PCRF API to be invoked.
     * @param restClient The REST client used to make the HTTP request.
     * @param operation The operation to perform on the PCRF API.
     * @return A JSONObject containing the response from the PCRF API.
     * @throws JSONException If there is an error parsing the response to a JSONObject.
     * @throws AlepoCustomException If there is a custom exception defined by Alepo during
     *             the API invocation.
     *
     * @AIGeneratedComment.
     */
    private JSONObject invokePCRFAPI(String url, AlepoRESTClient restClient, String operation) throws JSONException, AlepoCustomException
    {
        logger_.info("URL " + url);
        RestResponse restResponse = restClient.get(url);
        JSONObject responseObject = restResponse.getResponseObject();
        logger_.info("PCRF Response " + restResponse.getStatusCode());
        if (restResponse.getStatusCode() == 200 || restResponse.getStatusCode() == 204 || restResponse.getStatusCode() == 0)
        {
            logger_.debug("Successful : " + restResponse.getStatusMessage());
            return responseObject;
        }
        else if (restResponse.getStatusCode() == 400)
        {
            logger_.error(SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_FOR_TARGET_MISSING);
            return responseObject;
        }
        else if (restResponse.getStatusCode() == 401)
        {
            logger_.error(SubscriberActivityErrorKeys.KEY_AUTHENTICATION_FAILURE);
            return responseObject;
        }
        else if (restResponse.getStatusCode() == 404)
        {
            logger_.error(SubscriberActivityErrorKeys.KEY_FAILED_FETCH_SUBSCRIBER_PCRF_DATA);
            return responseObject;
        }
        else if (restResponse.getStatusCode() == 500)
        {
            logger_.error(SubscriberActivityErrorKeys.KEY_TARGET_SYSTEM_ERROR);
            return responseObject;
        }
        else
        {
            logger_.error("StatusCode..." + restResponse.getStatusCode());
            logger_.error(SubscriberActivityErrorKeys.KEY_FAILED_FETCH_SUBSCRIBER_PCRF_DATA);
            return responseObject;
        }
    }


    /**
     * Fetches OCS (Online Charging System) bank details from the system and populates
     * them into the provided DelegateContext. This method may communicate with external
     * systems or databases to retrieve the necessary information.
     *
     * @param ctx The context of the current delegate execution.
     * @throws SystemException If there is a system-level error during the fetch
     *             operation.
     * @throws PortalException If there is an error specific to the portal during the
     *             fetch operation.
     * @throws AlepoCustomException If there is a custom exception defined by Alepo during
     *             the fetch operation.
     * @throws JSONException If there is an error in JSON processing during the fetch
     *             operation.
     *
     * @AIGeneratedComment.
     */
    private void fetchOCSBanks(DelegateContext ctx) throws SystemException, PortalException, AlepoCustomException, JSONException
    {
        if (ctx.containsKey("serviceTransactionIndex"))
        {
            long serviceTransactionIndex = GetterUtil.getLong(ctx.getStringValue("serviceTransactionIndex"), 0);
            if (serviceTransactionIndex != 0)
            {
                JSONArray serviceBanks = JSONFactoryUtil.createJSONArray();
                ServicesTransactions subscriberServcie = ServicesTransactionsLocalServiceUtil.getServicesTransactions(serviceTransactionIndex);
                List<Long> BankInstanceIndexs = ServiceTransactionsBankMappingLocalServiceUtil.getBankInstanceIndices(serviceTransactionIndex);
                if (subscriberServcie.getState() != 2)
                {
                    for (long bankInstanceIndex : BankInstanceIndexs)
                    {
                        BankInstances OCSbank = BankInstancesLocalServiceUtil.getBankInstances(bankInstanceIndex);
                        JSONObject OCSbankJson = JSONFactoryUtil.createJSONObject();
                        OCSbankJson.put("BankName", OCSbank.getBankName());
                        OCSbankJson.put("BankType", OCSbank.getBankType());
                        OCSbankJson.put("Balance", OCSbank.getBalance());
                        OCSbankJson.put("ValidityDate", OCSbank.getValidityDate());
                        OCSbankJson.put("CreditLimit", OCSbank.getCreditLimit());
                        OCSbankJson.put("TotalWithUnit", OCSbank.getTotalWithUnit());
                        OCSbankJson.put("AccumulatedUsage", OCSbank.getAccumulatedUsage());
                        OCSbankJson.put("IsUnlimitedBank", OCSbank.getIsUnlimitedBank() == 1 ? true : false);
                        serviceBanks.put(OCSbankJson);
                    }
                    logger_.info("Number of ocs banks " + serviceBanks.length() + " with service " + serviceTransactionIndex);
                    ctx.setValue("OCSBanks", serviceBanks);
                    ctx.setValue("serviceEndDate", subscriberServcie.getEndDate());
                }
                else
                {
                    logger_.info("Servcie Transaction in cancel state " + subscriberServcie.getState());
                    throw new AlepoCustomException(SubscriberActivityErrorKeys.KEY_INVALID_SERVICETRANSACTIONINDEX);
                }
            }
            else
            {
                throw new AlepoCustomException(SubscriberActivityErrorKeys.KEY_SERVICETRANSACTIONINDEX_MISSING);
            }
        }
        else
        {
            throw new AlepoCustomException(SubscriberActivityErrorKeys.KEY_SERVICETRANSACTIONINDEX_MISSING);
        }
    }
}
