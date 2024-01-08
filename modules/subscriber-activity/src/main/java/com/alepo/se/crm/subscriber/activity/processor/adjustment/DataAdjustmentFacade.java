package com.alepo.se.crm.subscriber.activity.processor.adjustment;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.commons.lang.StringUtils;


public class DataAdjustmentFacade
{

    /** The operation. */
    final private String operation;
    /** The rest client. */
    final private AlepoRESTClient restClient;
    /** The provisioning targets. */
    final private ProvisioningTargets provisioningTargets;
    /** The logger_. */
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    public DataAdjustmentFacade(String operationCode) throws AlepoCustomException
    {
        this.operation = operationCode;
        try
        {
            provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets("PCRF");
            restClient = null;// TODO : Check and create/add missing method ProvisioningHelper.getProvisioningRestClient(provisioningTargets);
        }
        catch (SystemException e)
        {
            logger_.error("Error occurred while instantiating restclient " + e.getMessage());
            logger_.error(e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_INITIATE_RECHARGE_CLIENT, e);
        }
        catch (NoSuchProvisioningTargetsException e)
        {
            logger_.error("End point URL is not configured in the provisioning target for restclient is " + e.getMessage());
            logger_.error(e);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_INITIATE_RECHARGE_CLIENT, e);
        }
    }


    public DelegateResponse adjustAccumulatorData(DelegateContext ctx) throws AlepoCustomException
    {
        DelegateResponse response = DelegateResponse.createResponse();
        String transactionType = String.valueOf(ctx.getValue("transactionType"));
        addParametersToRestClient(ctx);
        if ("Credit".equalsIgnoreCase(transactionType))
        {
            response = creditAccumulator(ctx);
        }
        else
        {
            response = debitAccumulator(ctx);
        }
        return response;
    }


    private DelegateResponse debitAccumulator(DelegateContext ctx) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        String monthlyDataAdjustmentURL = provisioningTargets.getWebServiceEndPoint() + "subscriptions/" + restClient.getParameter("subscriberId")
                + "/accumulators/" + restClient.getParameter("accumulatorType") + "/debit";
        restClient.addParameter("volume", String.valueOf(ctx.getValue("volume")));
        RestResponse restResponse = restClient.put(monthlyDataAdjustmentURL);
        int statusCode = restResponse.getStatusCode();
        String statusMessage = GetterUtil.getString(restResponse.getStatusMessage(), "");
        logger_.debug(" statusCode after creditMonthlyAccumulator  : " + statusCode);
        if (statusCode == 200 || statusCode == 0)
        {
            logger_.debug("Data adjustment successful : " + statusMessage);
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
            logger_.error("Failed to adjust data StatusCode : " + statusCode);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_ADJUST_DATA, statusMessage);
        }
        return response;
    }


    private DelegateResponse creditAccumulator(DelegateContext ctx) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        String monthlyDataAdjustmentURL = provisioningTargets.getWebServiceEndPoint() + "subscriptions/" + restClient.getParameter("subscriberId")
                + "/accumulators/" + restClient.getParameter("accumulatorType") + "/credit";
        RestResponse restResponse = restClient.put(monthlyDataAdjustmentURL);
        int statusCode = restResponse.getStatusCode();
        String statusMessage = GetterUtil.getString(restResponse.getStatusMessage(), "");
        logger_.debug(" statusCode after creditMonthlyAccumulator  : " + statusCode);
        if (statusCode == 200 || statusCode == 0)
        {
            logger_.debug("Data adjustment successful : " + statusMessage);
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
            logger_.error("Failed to adjust data StatusCode : " + statusCode);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_ADJUST_DATA, statusMessage);
        }
        return response;
    }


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
    }


    private boolean skipAddingKey(Entry<String, Object> entry)
    {
        return entry.getValue().getClass().getName().equalsIgnoreCase(String.class.getName()) && StringUtils.isNotEmpty((String) entry.getValue())
                && !"loggedInUserId".equalsIgnoreCase(entry.getKey()) && !"operationComment".equalsIgnoreCase(entry.getKey())
                && !"process_dateStamp".equalsIgnoreCase(entry.getKey()) && !"struts_action".equalsIgnoreCase(entry.getKey())
                && !"subscriberIndex".equalsIgnoreCase(entry.getKey()) && !"subscriptionIdentifier".equalsIgnoreCase(entry.getKey())
                && !"CMD".equalsIgnoreCase(entry.getKey()) && !"volumeUnit".equalsIgnoreCase(entry.getKey());
    }


    public DelegateResponse adjustDataPass(DelegateContext ctx) throws AlepoCustomException
    {
        DelegateResponse response = DelegateResponse.createResponse();
        String transactionType = String.valueOf(ctx.getValue("transactionType"));
        addParametersToRestClient(ctx);
        if ("Credit".equalsIgnoreCase(transactionType))
        {
            response = creditDataPass(ctx);
        }
        else
        {
            response = debitDataPass(ctx);
        }
        return response;
    }


    private DelegateResponse debitDataPass(DelegateContext ctx) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        String monthlyDataAdjustmentURL = provisioningTargets.getWebServiceEndPoint() + "subscriptions/" + restClient.getParameter("subscriberId")
                + "/datapass/" + restClient.getParameter("passId") + "/replaceDataPass";
        restClient.addParameter("deduct-volume", restClient.getParameter("volume"));
        RestResponse restResponse = restClient.put(monthlyDataAdjustmentURL);
        int statusCode = restResponse.getStatusCode();
        String statusMessage = GetterUtil.getString(restResponse.getStatusMessage(), "");
        logger_.debug(" statusCode after debit datapass : " + statusCode);
        if (statusCode == 200 || statusCode == 0)
        {
            logger_.debug("Data adjustment successful : " + statusMessage);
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
            logger_.error("Failed to adjust datapass StatusCode : " + statusCode);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_ADJUST_DATA, statusMessage);
        }
        return response;
    }


    private DelegateResponse creditDataPass(DelegateContext ctx) throws AlepoCustomException
    {
        DelegateResponse response = new DelegateResponse();
        String monthlyDataAdjustmentURL = provisioningTargets.getWebServiceEndPoint() + "subscriptions/" + restClient.getParameter("subscriberId")
                + "/datapass/" + restClient.getParameter("passId") + "/replaceDataPass";
        restClient.addParameter("add-volume", restClient.getParameter("volume"));
        RestResponse restResponse = restClient.put(monthlyDataAdjustmentURL);
        int statusCode = restResponse.getStatusCode();
        String statusMessage = GetterUtil.getString(restResponse.getStatusMessage(), "");
        logger_.debug(" statusCode after credit datapass  : " + statusCode);
        if (statusCode == 200 || statusCode == 0)
        {
            logger_.debug("Data adjustment successful : " + statusMessage);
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
            logger_.error("Failed to adjust datapass StatusCode : " + statusCode);
            throw new AlepoCustomException(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_ADJUST_DATA, statusMessage);
        }
        return response;
    }
}
