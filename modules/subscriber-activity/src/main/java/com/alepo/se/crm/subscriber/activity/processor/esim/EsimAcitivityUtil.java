package com.alepo.se.crm.subscriber.activity.processor.esim;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.inventory.enums.InventoryState;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;

import com.liferay.portal.kernel.util.GetterUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonObject;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


public class EsimAcitivityUtil
{

    private static final Log logger = LogFactoryUtil.getLog(EsimAcitivityUtil.class);
    private static final String EID_PATTERN_REGEX = "^[0-9A-Fa-f]{32}$";
    private static final Pattern EID_HEX_PATTERN = Pattern.compile(EID_PATTERN_REGEX);
    private static final Pattern PARAMETERS_PATTERN = Pattern.compile("([^=]+)_[Pp]arameters=([^,}]+)");


    public static void processEsimInventoryAllocation(DelegateContext ctx)
    {
        try
        {
            DelegateContext esimContext = new DelegateContext();
            String contextData = ctx.getKeyparamMap().toString();
            logger.debug("Processing context data: " + contextData);
            String[] parameters = findParametersFromContext(contextData);
            String eidValue = parameters[0];
            String iccIDValue = parameters[1];
            validateEID(eidValue);
            logger.debug("Found EID value: " + eidValue);
            logger.debug("Found ICCID value: " + iccIDValue);
            esimContext.setOperationCode("eSimDownloadOrder");
            esimContext.setValue("EID", eidValue);
            if (getInventoryConfiguration() && iccIDValue != null && !iccIDValue.isEmpty())
            {
                esimContext.setValue("ICCID", iccIDValue);
                processLocalInventory(iccIDValue, ctx, esimContext);
            }
            else
            {
                processExternalInventory(ctx, esimContext);
            }
        }
        catch (AlepoRollBackException e)
        {
            logger.error("Error in processEsimInventoryAllocation: " + e.getMessage(), e);
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_ERROR_DURING_INVENTORY_ALLOCATION, e.getErrorKey());
        }
    }


    public static boolean getInventoryConfiguration()
    {
        return GetterUtil
                .getBoolean(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "eSim Configurations", "enableLocalInventory"));
    }


    private static void validateEID(String eidValue) throws AlepoRollBackException
    {
        if (eidValue == null || eidValue.trim().isEmpty())
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_EID_CANNOT_BE_NULL_OR_EMPTY, "");
        }
        // Check for length
        if (eidValue.length() != 32)
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_EID_CHARACTER_LENGTH, eidValue);
        }
        // Check for spaces
        if (eidValue.contains(" "))
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_EID_CONTAINS_SPACES, eidValue);
        }
        // Check for hex characters using pattern
        if (!EID_HEX_PATTERN.matcher(eidValue).matches())
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_EID_HEX_VALIDATION, eidValue);
        }
    }


    private static String[] findParametersFromContext(String contextData)
    {
        Matcher matcher = PARAMETERS_PATTERN.matcher(contextData);
        String eidValue = null;
        String iccidValue = null;
        while (matcher.find())
        {
            String serviceName = matcher.group(1);
            String paramString = matcher.group(2);
            logger.debug("Found parameters string for service " + serviceName + ": " + paramString);
            paramString = paramString.trim();
            if (paramString.endsWith(","))
            {
                paramString = paramString.substring(0, paramString.length() - 1);
            }
            // Check if this parameter string contains EID
            if (containsEID(paramString))
            {
                // Extract values from the relevant parameter string
                String[] params = paramString.split(";");
                for (String param : params)
                {
                    String[] keyValue = param.trim().split("=", 2);
                    if (keyValue.length == 2)
                    {
                        String key = keyValue[0].trim();
                        String value = keyValue[1].trim();
                        if ("EID".equals(key))
                        {
                            eidValue = value;
                        }
                        else if ("ICCID".equals(key))
                        {
                            iccidValue = value;
                        }
                    }
                }
                break; // Found the parameter string with EID, no need to continue
            }
        }
        return new String[]{eidValue, iccidValue};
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


    private static void processLocalInventory(String iccIDValue, DelegateContext ctx, DelegateContext esimContext)
    {
        DelegateResponse downloadOrderResponse = DelegateHandler.getInstance().process(esimContext);
        if (downloadOrderResponse.getStatusCode() == 0 || downloadOrderResponse.getStatusCode() == 200)
        {
            updateInventory(iccIDValue, ctx, esimContext);
        }
        else
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_ERROR_DURING_INVENTORY_ALLOCATION, iccIDValue);
        }
    }


    private static void processExternalInventory(DelegateContext ctx, DelegateContext esimContext)
    {
        DelegateResponse downloadOrderResponse = DelegateHandler.getInstance().process(esimContext);
        if (downloadOrderResponse.getStatusCode() == 0 || downloadOrderResponse.getStatusCode() == 200)
        {
            try
            {
                String responseBody = downloadOrderResponse.getKeyparamMap().toString();
                JsonElement jsonElement = new JsonParser().parse(responseBody);
                JsonObject jsonObject = jsonElement.getAsJsonObject();
                JsonObject responseBodyObj = jsonObject.getAsJsonObject("ResponseBody").getAsJsonObject("body");
                String iccid = responseBodyObj.get("iccid").getAsString();
                logger.info("IccId return:" + iccid);
                updateInventory(iccid, ctx, esimContext);
                Map<String, Object> contextMap = ctx.getKeyparamMap();
                updateIccidInContext(contextMap, iccid);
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


    private static void updateInventory(String iccID, DelegateContext ctx, DelegateContext esimContext)
    {
        try
        {
            InventoryRepository inventory = InventoryRepositoryLocalServiceUtil.getInventoryRepository(iccID);
            if (inventory != null)
            {
                if (getInventoryConfiguration())
                {
                    inventory.setEsimStatus(InventoryState.LINKED.getIntValue());
                }
                else
                {
                    inventory.setEsimStatus(InventoryState.ALLOCATED.getIntValue());
                }
                InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventory);
                esimContext.setOperationCode("addSubscriber");
                esimContext.setValue(Subscriber.class.getName(), ctx.getValue(Subscriber.class.getName()));
                esimContext.setValue(SubscriberDetail.class.getName(), ctx.getValue(SubscriberDetail.class.getName()));
            }
            else
            {
                logger.error("Given IccID is not in inventory");
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVENTORY_NOT_FOUND, iccID);
            }
        }
        catch (AlepoRollBackException e)
        {
            logger.error("Error updating inventory: " + e.getMessage());
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_ERROR_DURING_INVENTORY_ALLOCATION, e.getMessage());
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
}