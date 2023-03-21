package com.alepo.se.crm.provisioning.facade;

import com.alepo.crm.provisioning.rest.client.AlepoRESTClient;
import com.alepo.crm.provisioning.rest.client.AlepoRestClientFactory;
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
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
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
 * The class ExternalAPIMethodCallFacade calls an external API method facade and interact
 * with multiple interfaces and/or components.
 * 
 */
public class PCRFDataRolloverFacade
{

    private final Log logger = LogFactoryUtil.getLog(this.getClass());
    private AlepoRESTClient restClient = null;
    private final static String NONE = "None";
    ProvisioningTargets provisioningTargets = ProvisioningTargetsLocalServiceUtil.createProvisioningTargets(0L);


    public PCRFDataRolloverFacade(String externalSystem) throws AlepoCustomException
    {
        try
        {
            provisioningTargets = ProvisioningTargetsLocalServiceUtil.getProvisioningTargets(externalSystem);
            this.restClient = AlepoRestClientFactory.getInstance().getClient(provisioningTargets.getWebServiceEndPointUser(),
                    provisioningTargets.getWebServiceEndPointPassword(), provisioningTargets.getProvisioningTargetName());
        }
        catch (NoSuchProvisioningTargetsException | SystemException e)
        {
            logger.debug("Failed to initialize rest client for :" + provisioningTargets.getProvisioningTargetName());
            logger.error(e);
            throw new AlepoCustomException("", AdminErrorCodes.KEY_FAILED, e.getMessage());
        }
    }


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


    public String updatePCRFData(String volumeToUpdate, String subscriberId) throws AlepoCustomException
    {
        String uri = "/accumulators/monthly/credit";
        String operation = "CreditPCRFData";
        return executePCRFAPI(volumeToUpdate, subscriberId, uri, operation);
    }


    public String debitPCRFData(String volumeToUpdate, String subscriberId) throws AlepoCustomException
    {
        String uri = "/accumulators/monthly/debit";
        String operation = "DeditPCRFData";
        return executePCRFAPI(volumeToUpdate, subscriberId, uri, operation);
    }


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
