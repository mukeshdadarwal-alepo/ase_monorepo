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


/**
 * Handles data adjustments for users in an Alepo system.
 *
 * The DataAdjustmentFacade class provides methods to credit, debit, and adjust data for
 * user accounts. It encapsulates the logic required to manipulate data pass and
 * accumulator balances in response to various system events or user actions.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DataAdjustmentFacade
{

    final private String operation;
    final private AlepoRESTClient restClient;
    final private ProvisioningTargets provisioningTargets;
    protected final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    /**
     * Constructs a new DataAdjustmentFacade with the specified operation code. This
     * constructor initializes the facade with the operation code that will dictate the
     * adjustment behavior.
     *
     * @param operationCode The operation code that determines the type of adjustments
     *            this facade will perform.
     * @throws AlepoCustomException if the operation code is invalid or there are
     *             initialization issues.
     *
     * @AIGeneratedComment.
     */
    public DataAdjustmentFacade(String operationCode) throws AlepoCustomException
    {
        this.operation = operationCode;
        try
        {
            provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets("PCRF");
            restClient = ProvisioningHelper.getProvisioningRestClient(provisioningTargets);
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


    /**
     * Makes adjustments to the accumulator data based on the delegate context. This
     * method can perform either credit or debit operations on the accumulator as
     * required.
     *
     * @param ctx The delegate context that carries information for the adjustment.
     * @return The response indicating the success or failure of the adjustment.
     * @throws AlepoCustomException if there are issues during the adjustment process.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Debits an accumulator for the user. This method handles the reduction of the
     * accumulator's value based on the delegate context provided.
     *
     * @param ctx The delegate context with details for the debit operation.
     * @return The response reflecting the success or failure of the debit action.
     * @throws AlepoCustomException if there is an issue during the debit process.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Credits an accumulator for the user. This method is responsible for increasing the
     * accumulator's value in the context of the current delegate session.
     *
     * @param ctx The delegate context which contains the accumulator information.
     * @return The response indicating the result of the credit operation to the
     *         accumulator.
     * @throws AlepoCustomException if there is an error crediting the accumulator.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Adds parameters to the REST client from the delegate context. This method is used
     * to prepare the REST client with necessary parameters for subsequent operations.
     *
     * @param ctx The delegate context containing the parameters to be added.
     * @throws AlepoCustomException if there is an issue adding the parameters.
     *
     * @AIGeneratedComment.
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
    }


    /**
     * Determines whether to skip adding a particular key to the context. This method
     * checks the entry against certain criteria to decide if it should be included in the
     * delegate context.
     *
     * @param entry The key-value pair to evaluate.
     * @return True if the key should be skipped, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean skipAddingKey(Entry<String, Object> entry)
    {
        return entry.getValue().getClass().getName().equalsIgnoreCase(String.class.getName()) && StringUtils.isNotEmpty((String) entry.getValue())
                && !"loggedInUserId".equalsIgnoreCase(entry.getKey()) && !"operationComment".equalsIgnoreCase(entry.getKey())
                && !"process_dateStamp".equalsIgnoreCase(entry.getKey()) && !"struts_action".equalsIgnoreCase(entry.getKey())
                && !"subscriberIndex".equalsIgnoreCase(entry.getKey()) && !"subscriptionIdentifier".equalsIgnoreCase(entry.getKey())
                && !"CMD".equalsIgnoreCase(entry.getKey()) && !"volumeUnit".equalsIgnoreCase(entry.getKey());
    }


    /**
     * Adjusts the data pass balance based on the delegate context. This method can either
     * credit or debit the user's data pass depending on the context provided.
     *
     * @param ctx The delegate context that includes the adjustment details.
     * @return The response which indicates the success or failure of the adjustment.
     * @throws AlepoCustomException if the adjustment process encounters issues.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Debits data from the user's data pass. This method deducts from the data pass
     * balance based on the current delegate context.
     *
     * @param ctx The delegate context with necessary information for the debit operation.
     * @return The response reflecting the outcome of the debit transaction.
     * @throws AlepoCustomException if there is an error during the debit process.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Credits data to the user's data pass. This method applies credit to the data pass
     * balance within the context of the current delegate session.
     *
     * @param ctx The delegate context containing session information.
     * @return The response indicating the result of the credit operation.
     * @throws AlepoCustomException if there is an issue crediting the data pass.
     *
     * @AIGeneratedComment.
     */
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
