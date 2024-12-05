package com.alepo.se.crm.subscriber.activity.processor.esim;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.inventory.enums.InventoryState;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsHistoryUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Map;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;


public class EsimAcitivityUtil
{

    private static final Log logger = LogFactoryUtil.getLog(EsimAcitivityUtil.class);
    private static final String EID_PATTERN_REGEX = "^[0-9A-Fa-f]{32}$";
    private static final Pattern EID_HEX_PATTERN = Pattern.compile(EID_PATTERN_REGEX);


    public static void processEsimInventoryAllocation(DelegateContext ctx, Map<String, String> eSimServiceParameters)
    {
        validateESimServiceParameters(eSimServiceParameters);
        String eidValue = eSimServiceParameters.get(StringPoolExt.EID);
        String iccidValue = eSimServiceParameters.get(StringPoolExt.ICCID);
        ctx.setValue("EID", eidValue);
        if (getInventoryConfiguration())
        {
            if (StringUtils.isBlank(iccidValue))
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_ICCID_NOT_FOUND_OR_IS_EMPTY);
            }
            ctx.setValue("ICCID", iccidValue);
            processLocalInventory(eidValue, iccidValue, ctx);
        }
        else
        {
            // TODO: Check what should be the profileType value, profileType is required
            // in downloadOrder SMDP API call if ICCID is not passed (in case of external
            // inventory flow)
            // ctx.setValue("profileType", "myProfileType");
            processExternalInventory(eidValue, ctx);
        }
    }


    public static boolean getInventoryConfiguration()
    {
        return GetterUtil
                .getBoolean(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "eSim Configurations", "enableLocalInventory"));
    }


    private static void validateESimServiceParameters(Map<String, String> eSimServiceParameters) throws AlepoRollBackException
    {
        String eidValue = eSimServiceParameters.get(StringPoolExt.EID);
        String iccidValue = eSimServiceParameters.get(StringPoolExt.ICCID);
        String msisdnValue = eSimServiceParameters.get(StringPoolExt.MSISDN);
        logger.debug("Found EID value: " + eidValue);
        logger.debug("Found ICCID value: " + iccidValue);
        logger.debug("Found MSISDN value: " + msisdnValue);
        if (StringUtils.isBlank(eidValue))
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_EID_CANNOT_BE_NULL_OR_EMPTY);
        }
        // Check for length
        if (eidValue.length() != 32)
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_EID_CHARACTER_LENGTH, eidValue);
        }
        // Check for spaces
        if (eidValue.contains(StringPool.SPACE))
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_EID_CONTAINS_SPACES, eidValue);
        }
        // Check for hex characters using pattern
        if (!EID_HEX_PATTERN.matcher(eidValue).matches())
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_EID_HEX_VALIDATION, eidValue);
        }
        if (StringUtils.isBlank(msisdnValue))
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_MSISDN_NOT_FOUND_OR_IS_EMPTY);
        }
    }


    private static boolean containsEID(String paramString)
    {
        String[] params = paramString.split(";");
        for (String param : params)
        {
            String[] keyValue = param.trim().split("=", 2);
            if (keyValue.length > 0 && "EID".equals(keyValue[0].trim()))
            {
                return true;
            }
        }
        return false;
    }


    private static void processLocalInventory(String eidValue, String iccidValue, DelegateContext ctx)
    {
        InventoryRepository inventory = validateAndRetrieveInventory(eidValue, iccidValue);
        DelegateResponse downloadOrderResponse = DelegateHandler.getInstance().process(ctx, PipelineOperationsConstants.ESIMDOWNLOADORDER);
        logOperationsHistory(ctx);
        if (downloadOrderResponse.getStatusCode() == 0 || downloadOrderResponse.getStatusCode() == 200)
        {
            inventory.setEsimStatus(InventoryState.LINKED.getIntValue());
            InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventory);
        }
        else
        {
            logger.error("Failed to perform operation " + PipelineOperationsConstants.ESIMDOWNLOADORDER);
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_ERROR_DURING_INVENTORY_ALLOCATION);
        }
    }


    private static void processExternalInventory(String eidValue, DelegateContext ctx)
    {
        DelegateResponse downloadOrderResponse = DelegateHandler.getInstance().process(ctx, PipelineOperationsConstants.ESIMDOWNLOADORDER);
        logOperationsHistory(ctx);
        if (downloadOrderResponse.getStatusCode() == 0 || downloadOrderResponse.getStatusCode() == 200)
        {
            try
            {
                String responseBody = downloadOrderResponse.getKeyparamMap().toString();
                JsonElement jsonElement = new JsonParser().parse(responseBody);
                JsonObject jsonObject = jsonElement.getAsJsonObject();
                JsonObject responseBodyObj = jsonObject.getAsJsonObject("ResponseBody").getAsJsonObject("body");
                String iccidValue = responseBodyObj.get("iccid").getAsString();
                logger.debug("ICCID received in SMDP response: " + iccidValue);
                InventoryRepository inventory = validateAndRetrieveInventory(eidValue, iccidValue);
                inventory.setEsimStatus(InventoryState.LINKED.getIntValue());
                InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventory);
                Map<String, Object> contextMap = ctx.getKeyparamMap();
                updateIccidInContext(contextMap, iccidValue);
            }
            catch (AlepoRollBackException e)
            {
                logger.error("Error parsing ICCID from response: " + e.getMessage());
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_ERROR_DURING_INVENTORY_ALLOCATION, e.getMessage());
            }
        }
        else
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_ERROR_DURING_INVENTORY_ALLOCATION);
        }
    }


    private static InventoryRepository validateAndRetrieveInventory(String eidValue, String iccidValue)
    {
        try
        {
            InventoryRepository inventory = InventoryRepositoryLocalServiceUtil.getInventoryRepository(iccidValue);
            if (inventory.getEsimStatus() != 0)
            {
                throw new NoSuchInventoryRepositoryException("ESIM Profile status for ICCID " + iccidValue + " is not in Available State");
            }
            return inventory;
        }
        catch (SystemException | NoSuchInventoryRepositoryException e)
        {
            processESimCancelOrder(eidValue, iccidValue);
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVENTORY_NOT_FOUND, iccidValue);
        }
    }


    private static void logOperationsHistory(DelegateContext ctx)
    {
        try
        {
            OperationsEvent event = OperationsEventLocalServiceUtil.getOperationsEvent(PipelineOperationsConstants.ESIMDOWNLOADORDER);
            if (event != null && event.isOperationHistorySupported())
            {
                SubscriberOperationsHistoryUtil.writeOperationsHistory(event.getCommandName(), event, ctx);
            }
        }
        catch (NoSuchOperationsEventException | SystemException e)
        {
            logger.error("Failed to log operations history for " + PipelineOperationsConstants.ESIMDOWNLOADORDER + e.getMessage());
        }
    }


    private static String updateIccidInContext(Map<String, Object> contextMap, String newIccid)
    {
        try
        {
            String targetKey = contextMap.keySet().stream().filter(key -> key.toLowerCase().endsWith("_parameters")).filter(key -> {
                String value = String.valueOf(contextMap.get(key));
                return containsEID(value);
            }).findFirst().orElseThrow(() -> new IllegalStateException(SubscriberActivityErrorKeys.KEY_EID_NOT_FOUND));
            String paramValue = String.valueOf(contextMap.get(targetKey));
            String[] params = paramValue.split(";");
            StringBuilder updatedValue = new StringBuilder();
            boolean iccidFound = false;
            for (int i = 0; i < params.length; i++)
            {
                String param = params[i].trim();
                if (param.startsWith("ICCID="))
                {
                    param = "ICCID=" + newIccid;
                    iccidFound = true;
                }
                updatedValue.append(param);
                if (i < params.length - 1)
                {
                    updatedValue.append(";");
                }
            }
            if (!iccidFound)
            {
                if (updatedValue.length() > 0)
                {
                    updatedValue.append(";");
                }
                updatedValue.append("ICCID=").append(newIccid);
            }
            String result = updatedValue.toString();
            contextMap.put(targetKey, result);
            logger.debug("Updated parameters: " + result);
            return result;
        }
        catch (IllegalStateException | AlepoRollBackException e)
        {
            logger.error("Error updating ICCID in context: " + e.getMessage(), e);
            throw new RuntimeException("Error updating ICCID in context: " + e.getMessage(), e);
        }
    }


    public static DelegateResponse processESimCancelOrder(String eid, String iccid)
    {
        DelegateResponse cancelOrderResponse = new DelegateResponse();
        try
        {
            logger.info("Processing eSimCancelOrder operation with ICCID: " + iccid);
            DelegateContext cancelOrderContext = new DelegateContext();
            cancelOrderContext.setValue("eid", eid);
            cancelOrderContext.setValue("iccid", iccid);
            cancelOrderContext.setValue("finalProfileStatusIndicator", "AVAILABLE");
            cancelOrderResponse = DelegateHandler.getInstance().process(cancelOrderContext, PipelineOperationsConstants.ESIMCANCELORDER);
            InventoryRepository inventory = InventoryRepositoryLocalServiceUtil.getInventoryRepository(iccid);
            inventory.setEsimStatus(InventoryState.AVAILABLE.getIntValue());
            InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventory);
            logger.info("ICCID Esim Profile status is updated to Available");
        }
        catch (SystemException e)
        {
            cancelOrderResponse.setStatusKey(PipelineOperationsConstants.ESIMCANCELORDER, SubscriberActivityErrorKeys.KEY_INVENTORY_NOT_FOUND, iccid);
        }
        return cancelOrderResponse;
    }
}