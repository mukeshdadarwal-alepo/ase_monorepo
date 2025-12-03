package com.alepo.se.crm.provisioning.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.RestResponse;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsHistory;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.service.OperationsHistoryLocalServiceUtil;
import com.alepo.se.crm.pc.model.AccountsSwitchFees;
import com.alepo.se.crm.pc.service.AccountsSwitchFeesLocalServiceUtil;
import com.alepo.se.crm.provisioning.constants.ProvisioningErrorKeys;
import com.alepo.se.crm.provisioning.exception.NoSuchProvisioningTargetsException;
import com.alepo.se.crm.provisioning.helper.ProvisioningHelper;
import com.alepo.se.crm.provisioning.model.ProvisioningTargets;
import com.alepo.se.crm.provisioning.service.ProvisioningTargetsLocalServiceUtil;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.UserBankLog;
import com.alepo.se.crm.subscriber.service.ServicesTransactionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.UserBankLogLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.constants.AdminErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.Order;
import com.liferay.portal.kernel.dao.orm.OrderFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;


/**
 * The PCRFDataRolloverFacade class provides a high-level API to interact with the Policy
 * and Charging Rules Function (PCRF) system. It is used to manage data rollover
 * processes, including querying data balances, updating subscriber profiles, and handling
 * data rollovers.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PCRFDataRolloverFacade
{

    private final Log logger = LogFactoryUtil.getLog(this.getClass());
    private AlepoRESTClient restClient = null;
    private final static String NONE = "None";
    ProvisioningTargets provisioningTargets = ProvisioningTargetsLocalServiceUtil.createProvisioningTargets(0L);


    /**
     * Constructor for PCRFDataRolloverFacade, initializes the facade with a specific
     * external system. This constructor throws an exception if the connection to the
     * external system cannot be established.
     * 
     * @param externalSystem The name of the external system to which this facade will
     *            connect.
     * @throws AlepoCustomException If the connection to the external system fails.
     *
     * @AIGeneratedComment.
     */
    public PCRFDataRolloverFacade(String externalSystem) throws AlepoCustomException
    {
        try
        {
            provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(externalSystem);
            this.restClient = ProvisioningHelper.getProvisioningRestClient(provisioningTargets);
        }
        catch (NoSuchProvisioningTargetsException | SystemException e)
        {
            logger.debug("Failed to initialize rest client for :" + provisioningTargets.getProvisioningTargetName());
            logger.error(e);
            throw new AlepoCustomException("", AdminErrorCodes.KEY_FAILED, e.getMessage());
        }
    }


    /**
     * Obtains the remaining data balance for a specific subscriber from the PCRF system.
     * This method is crucial for checking the data left in a subscriber's account, which
     * can be used for threshold alerts or top-ups.
     * 
     * @param subscriberId The unique identifier of the subscriber whose remaining data
     *            balance is to be retrieved.
     * @return The remaining data balance as a string, or null if the subscriberId does
     *         not exist in the PCRF system.
     *
     * @AIGeneratedComment.
     */
    public String getPCRFDataRemainderValue(String subscriberId)
    {
        boolean carryOverBanks = false;
        carryOverBanks = checkCarryOverBanksFlag(subscriberId);
        logger.debug("getPCRFDataRemainderValue invoked");
        String remainderValue = NONE;
        DelegateContext ctx = new DelegateContext();
        if (carryOverBanks)
        {
            logger.debug("CarryOver Banks Flag is set true, hence getting PCRF Data remainder value.");
            ctx.setValue("subscriberId", subscriberId);
            try
            {
                remainderValue = parseJsonObject(getLimits(ctx));
                if (remainderValue.isEmpty())
                {
                    remainderValue = NONE;
                }
                logger.debug("remainderValue in getPCRFDataRemainderValue :: " + remainderValue);
                Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
                subscriber.setCustomField9(remainderValue);
                SubscriberLocalServiceUtil.updateSubscriber(subscriber);
            }
            catch (NumberFormatException e)
            {
                logger.error(e);
            }
            catch (PortalException e)
            {
                logger.error(e);
            }
            catch (AlepoRollBackException e)
            {
                logger.error(e);
            }
            catch (SystemException e)
            {
                logger.error(e);
            }
        }
        else
        {
            logger.debug("CarryOver Banks Flag is set false, hence not getting PCRF Data remainder value.");
        }
        return remainderValue;
    }


    /**
     * Retrieves the data usage value for a given subscriber from the PCRF system. This
     * method is typically used to fetch the current data balance or usage of a
     * subscriber.
     * 
     * @param subscriberId The unique identifier of the subscriber whose data usage value
     *            is to be retrieved.
     * @return The data usage value as a string, or null if the subscriberId is not found
     *         in the PCRF system.
     *
     * @AIGeneratedComment.
     */
    public String getPCRFDataValue(String subscriberId)
    {
        logger.debug("getPCRFDataRemainderValue invoked");
        String remainderValue = NONE;
        DelegateContext ctx = new DelegateContext();
        ctx.setValue("subscriberId", subscriberId);
        try
        {
            remainderValue = parseJsonObject(getLimits(ctx));
            if (StringUtils.isEmpty(remainderValue))
            {
                remainderValue = NONE;
            }
            logger.debug("remainderValue in getPCRFDataRemainderValue :: " + remainderValue);
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            subscriber.setCustomField9(remainderValue);
            SubscriberLocalServiceUtil.updateSubscriber(subscriber);
        }
        catch (NumberFormatException e)
        {
            logger.error(e);
        }
        catch (PortalException e)
        {
            logger.error(e);
        }
        catch (AlepoRollBackException e)
        {
            logger.error(e);
        }
        catch (SystemException e)
        {
            logger.error(e);
        }
        return remainderValue;
    }


    /**
     * Retrieves the accumulator values for a subscriber's account. Accumulators are used
     * to track the usage of various services (e.g., data, minutes) against their limits.
     * This method is essential for maintaining accurate records of subscriber usage and
     * for billing purposes.
     *
     * @param SubscriberId The unique identifier of the subscriber whose accumulators are
     *            being retrieved.
     *
     * @AIGeneratedComment.
     */
    public void getAccumulators(String SubscriberId)
    {
        logger.debug("getAccumulators invoked");
        String remainderValue = NONE;
        DelegateContext ctx = new DelegateContext();
        ctx.setValue("subscriberId", SubscriberId);
        try
        {
            remainderValue = parseJsonObject(getLimits(ctx));
            logger.debug("remainderValue in getAccumulator to udpate pcrf data-- " + remainderValue);
        }
        catch (NumberFormatException e)
        {
            logger.error(e);
        }
    }


    /**
     * Checks if the carry-over feature for data banks is enabled for a specific
     * subscriber. This method determines whether unused data can be carried over to the
     * next billing period. It is an important part of the billing and policy enforcement
     * process.
     *
     * @param subscriberId The unique identifier of the subscriber to check for the
     *            carry-over feature.
     * @return true if carry-over is enabled for the subscriber, false otherwise.
     *
     * @AIGeneratedComment.
     */
    private boolean checkCarryOverBanksFlag(String subscriberId)
    {
        boolean flag = false;
        logger.debug("checkCarryOverBanksFlag invoked");
        Subscriber subscriber;
        AccountsSwitchFees accountSwitchFees = null;
        try
        {
            subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
            String subscriberOldState = getOldState(subscriber.getSubscriberIndex());
            logger.debug("subscriber Old State fetched from switchproduct operationsHistory ::" + subscriberOldState);
            logger.debug("subscriber New State ::" + subscriber.getState());
            if (!subscriberOldState.equals("InActive"))
            {
                logger.debug("Subscriber old state is :: " + subscriberOldState + ", hence data rollover allowed.");
                Map<String, Object> ctxMap = new HashMap<String, Object>();
                accountSwitchFees = AccountsSwitchFeesLocalServiceUtil.getAccountSwithingFee(ctxMap, (int) subscriber.getOldPlanIndex(),
                        (int) subscriber.getProductIndex(), "switchProduct");
                logger.debug("accountSwitchFees fetched to chk carry over banks::" + accountSwitchFees.toString());
            }
            else
            {
                logger.debug("Subscriber old state is :: " + subscriberOldState + ", hence data rollover NOT allowed.");
                flag = false;
            }
        }
        catch (NoSuchSubscriberException e)
        {
            logger.error(e);
        }
        catch (SystemException e)
        {
            logger.error(e);
        }
        catch (PortalException e)
        {
            logger.error(e);
        }
        if (accountSwitchFees == null)
        {
            return false;
        }
        else
        {
            flag = accountSwitchFees.getCarryOverBank();
        }
        return flag;
    }


    /**
     * Retrieves the previous state of a subscriber's service from a persistent store.
     * This method is used to fetch the last known state of a subscriber's service for
     * comparison or auditing purposes.
     *
     * @param subscriberIndex The unique index identifying the subscriber in the system.
     * @return The old state of the subscriber as a string.
     *
     * @AIGeneratedComment.
     */
    private String getOldState(long subscriberIndex)
    {
        String oldState = "Active";
        try
        {
            long operationEventIndex;
            operationEventIndex = OperationsEventLocalServiceUtil.getOperationsEvent("SwitchProduct").getOperationsEventIndex();
            logger.info("operationEventIndex for switch prodcut:: " + operationEventIndex);
            DynamicQuery queryFetchOperationsHsitory = OperationsHistoryLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex))
                    .add(PropertyFactoryUtil.forName("operationsEventIndex").eq(operationEventIndex));
            Order defaultOrder = OrderFactoryUtil.desc("eventLogIndex");
            queryFetchOperationsHsitory.addOrder(defaultOrder);
            List operationsHistoryList = ServicesTransactionsLocalServiceUtil.dynamicQuery(queryFetchOperationsHsitory);
            if (operationsHistoryList.size() > 0)
            {
                logger.info("operationsHistoryList for switch prodcut:: " + operationsHistoryList.get(0));
                OperationsHistory operationsHistory = (OperationsHistory) operationsHistoryList.get(0);
                if (operationsHistory.getUpdateSummary().contains("userActive=false"))
                {
                    return "InActive";
                }
            }
        }
        catch (NoSuchOperationsEventException e)
        {
            logger.error("Error in fetching operationsHistory");
        }
        catch (SystemException e)
        {
            logger.error("Error in fetching operationsHistory");
        }
        return oldState;
    }


    /**
     * Parses a JSONObject and converts it to a string representation. This utility method
     * is often used to transform JSON data into a format suitable for logging or further
     * processing.
     *
     * @param json The JSONObject to parse.
     * @return A string representation of the JSON object.
     *
     * @AIGeneratedComment.
     */
    private String parseJsonObject(JSONObject json)
    {
        logger.debug("parseJsonObject invoked");
        String remaiderValue = null;
        String monthlyString = null;
        String accumulatedUsage = json.getString("accumulatedUsage");
        if (!accumulatedUsage.isEmpty())
        {
            try
            {
                String values = JSONFactoryUtil.createJSONObject(JSONFactoryUtil.createJSONObject(accumulatedUsage).getString("monthly"))
                        .getString("data");
                logger.debug("parseJsonObject values " + values);
                String valuesArray[] = values.split(StringPool.QUOTE);
                String month = valuesArray[1];
                monthlyString = JSONFactoryUtil.createJSONObject(values).getString(month);
                String monthlyStringArray[] = monthlyString.split(StringPool.COMMA);
                for (String aaa : monthlyStringArray)
                {
                    if (aaa.contains("remainder"))
                    {
                        String remainderArray[] = aaa.replace(StringPool.QUOTE, StringPool.BLANK)
                                .replace(StringPool.CLOSE_CURLY_BRACE, StringPool.BLANK).replace("]", StringPool.BLANK).split(StringPool.COLON);
                        remaiderValue = remainderArray[1];
                        logger.debug("remaiderValue:: [" + remaiderValue + "]");
                    }
                }
            }
            catch (JSONException e)
            {
                logger.error(e);
            }
        }
        return remaiderValue;
    }


    /**
     * Retrieves the limits for various services and counters from the PCRF system. This
     * method is used to fetch real-time data on usage limits, such as allowed data
     * volume, call minutes, etc. It plays a critical role in enforcing policy control and
     * ensuring subscribers do not exceed their entitlements.
     *
     * @param ctx The delegate context providing necessary information for fetching
     *            limits.
     * @return A JSONObject containing the limits for the requested services and counters.
     *
     * @AIGeneratedComment.
     */
    public JSONObject getLimits(DelegateContext ctx)
    {
        logger.debug("getLimits invoked");
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String subscriberId = (String) ctx.getValue("subscriberId");
        String url = provisioningTargets.getWebServiceEndPoint() + "subscriptions/" + subscriberId + "/limits";
        RestResponse response = restClient.get(url);
        if (response.getStatusCode() == 200)
        {
            response.setStatusCode(0);
            json.put("accumulatedUsage", response.getResponseObject().toString());
            logger.debug(json.toString());
        }
        else
        {
            json.put("accumulatedUsage", StringPool.BLANK);
        }
        return json;
    }


    /**
     * Updates the remainder value of PCRF data for a specific subscriber. This method is
     * typically called after a billing cycle or when a subscriber's data balance is
     * recalculated. It ensures that the PCRF system has the latest data balance remainder
     * for accurate accounting and billing.
     *
     * @param subscriberId The unique identifier of the subscriber whose PCRF data
     *            remainder value is being updated.
     * @return A string indicating the success or failure of the update operation.
     *
     * @AIGeneratedComment.
     */
    public String updatePCRFDataRemainderValue(String subscriberId)
    {
        boolean carryOverBanks = false;
        String flag = "Success";
        carryOverBanks = checkCarryOverBanksFlag(subscriberId);
        if (carryOverBanks)
        {
            logger.debug("updatePCRFDataRemainderValue invoked as carry over banks flag is true ");
            getAccumulators(subscriberId);
            String remainderValue = StringPool.BLANK;
            Subscriber subscriber;
            try
            {
                subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberId);
                remainderValue = subscriber.getCustomField9();
                if (remainderValue.equalsIgnoreCase(NONE) || StringUtils.isEmpty(remainderValue))
                {
                    logger.debug("Update PCRF data not invoked as remainderValue is " + remainderValue);
                }
                else
                {
                    logger.debug("remainderValue for PCRF data stored is:: " + remainderValue);
                    flag = updatePCRFData(remainderValue, subscriberId);
                    if (flag.equalsIgnoreCase("Success"))
                    {
                        subscriber.setCustomField9(StringPool.BLANK);
                        SubscriberLocalServiceUtil.updateSubscriber(subscriber);
                        logUserBankLog(remainderValue, String.valueOf(subscriber.getSubscriberIndex()));
                    }
                }
            }
            catch (NumberFormatException e)
            {
                logger.error(e);
            }
            catch (PortalException e)
            {
                logger.error(e);
            }
            catch (AlepoRollBackException e)
            {
                logger.error(e);
            }
            catch (AlepoCustomException e)
            {
                logger.error(e);
            }
            catch (SystemException e)
            {
                logger.error(e);
            }
        }
        else
        {
            logger.debug("updatePCRFDataRemainderValue NOT invoked as carry over banks flag is false ");
        }
        return flag;
    }


    /**
     * Updates the data balance for a subscriber in the PCRF system. This method sends a
     * request to the PCRF to adjust the subscriber's data volume balance. It is used when
     * changes to the data balance are necessary, such as after a top-up or a deduction.
     *
     * @param volumeToUpdate The new data volume to be set for the subscriber.
     * @param subscriberId The unique identifier of the subscriber whose data balance is
     *            being updated.
     * @return A string message indicating the outcome of the balance update operation.
     * @throws AlepoCustomException If an error occurs while updating the data balance.
     *
     * @AIGeneratedComment.
     */
    public String updatePCRFData(String volumeToUpdate, String subscriberId) throws AlepoCustomException
    {
        String uri = "/accumulators/monthly/credit";
        String operation = "CreditPCRFData";
        return executePCRFAPI(volumeToUpdate, subscriberId, uri, operation);
    }


    /**
     * Debits a specified volume of data from the PCRF system for a subscriber. This
     * method communicates with the PCRF to reduce the data balance by the given volume
     * amount. It is typically used in scenarios where data usage needs to be accounted
     * for.
     *
     * @param volumeToUpdate The volume of data to be debited from the subscriber's
     *            balance.
     * @param subscriberId The unique identifier of the subscriber whose data is being
     *            debited.
     * @return A confirmation message indicating the success or failure of the operation.
     * @throws AlepoCustomException If an error occurs during the debit operation.
     *
     * @AIGeneratedComment.
     */
    public String debitPCRFData(String volumeToUpdate, String subscriberId) throws AlepoCustomException
    {
        String uri = "/accumulators/monthly/debit";
        String operation = "DeditPCRFData";
        return executePCRFAPI(volumeToUpdate, subscriberId, uri, operation);
    }


    /**
     * Executes a PCRF (Policy and Charging Rules Function) API operation for a given
     * subscriber. This method is responsible for sending a request to the PCRF system to
     * update the data volume, or perform other specified operations, based on the
     * provided URI and operation type.
     *
     * @param volumeToUpdate The amount of data volume to update in the PCRF system.
     * @param subscriberId The unique identifier of the subscriber for whom the operation
     *            is being performed.
     * @param uri The endpoint URI for the PCRF API operation.
     * @param operation The type of operation to perform (e.g., 'update', 'delete').
     * @return The response from the PCRF system as a String.
     * @throws AlepoCustomException If an error occurs during the API operation.
     *
     * @AIGeneratedComment.
     */
    public String executePCRFAPI(String volumeToUpdate, String subscriberId, String uri, String operation) throws AlepoCustomException
    {
        String status = "Failed";
        DelegateResponse delegateResponse = new DelegateResponse();
        String url = provisioningTargets.getWebServiceEndPoint() + "subscriptions/" + subscriberId + uri;
        logger.debug("Execute Rest PCRF URL : " + url);
        restClient.addParameter("volume", volumeToUpdate);
        RestResponse response = restClient.put(url);
        int statusCode = response.getStatusCode();
        String statusMessage = StringPool.BLANK;
        statusMessage = GetterUtil.getString(response.getStatusMessage(), StringPool.BLANK);
        if (statusCode == 200 || statusCode == 0)
        {
            status = "Success";
            statusMessage = GetterUtil.getString(response.getStatusMessage(), StringPool.BLANK);
            response.setStatusCode(0);
            delegateResponse.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS, statusMessage);
        }
        else
        {
            logger.error("Failed to execute PCRF API StatusCode : " + statusCode);
            throw new AlepoCustomException(operation, ProvisioningErrorKeys.KEY_FAILED_TO_EXECUTE_COMMANDS, statusMessage);
        }
        return status;
    }


    /**
     * Logs the remainder value for a user's bank. This method is used to record the
     * remaining balance of a user's data or currency bank after a transaction has been
     * processed.
     *
     * @param remaiderValue The value remaining in the user's bank after a transaction.
     * @param subscriberIndex The unique identifier for the subscriber whose bank log is
     *            being updated.
     *
     * @AIGeneratedComment.
     */
    private void logUserBankLog(String remaiderValue, String subscriberIndex)
    {
        try
        {
            UserBankLog userBankLog = UserBankLogLocalServiceUtil.createUserBankLog(CounterLocalServiceUtil.increment(UserBankLog.class.getName()));
            userBankLog.setCreateDate(new Date());
            userBankLog.setUserIndex(Integer.parseInt(subscriberIndex));
            userBankLog.setBankTypeIndex(0);
            userBankLog.setType(1);
            userBankLog.setTransactionValue(Double.parseDouble(remaiderValue));
            userBankLog.setRemark("On Plan switch pcrf rollover value");
            userBankLog.setCreator(0);
            userBankLog.setOperationsEventIndex(0);
            UserBankLogLocalServiceUtil.addUserBankLog(userBankLog);
            logger.debug("userbank logged:: " + userBankLog.toString());
        }
        catch (NumberFormatException e)
        {
            logger.error("faield UserBanklog");
            logger.error(e.getMessage());
        }
        catch (SystemException e)
        {
            logger.error("faield UserBanklog");
            logger.error(e.getMessage());
        }
    }
}
