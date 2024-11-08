package com.alepo.se.crm.subscriber.activity.processor.esim;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.inventory.enums.InventoryState;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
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
    static DelegateContext esimContext = new DelegateContext();


    public static void processEsimInventoryAllocation(DelegateContext ctx)
    {
        try
        {
            boolean enableLocalInventory = GetterUtil.getBoolean(
                    SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "eSim Configurations", "enableLocalInventory"));
            String contextData = ctx.getKeyparamMap().toString();
            logger.debug("Processing context data: " + contextData);
            String[] parameters = findParametersFromContext(contextData);
            String eidValue = parameters[0];
            String iccIDValue = parameters[1];
            if (eidValue == null)
            {
                logger.error("EID not found in context data");
                throw new AlepoRollBackException("EID not found in context data", null);
            }
            logger.debug("Found EID value: " + eidValue);
            logger.debug("Found ICCID value: " + iccIDValue);
            esimContext.setOperationCode("eSimDownloadOrder");
            esimContext.setValue("EID", eidValue);
            if (enableLocalInventory && iccIDValue != null && !iccIDValue.isEmpty())
            {
                esimContext.setValue("ICCID", iccIDValue);
                processLocalInventory(iccIDValue, ctx);
            }
            else
            {
                processExternalInventory(ctx);
            }
        }
        catch (Exception e)
        {
            logger.error("Error in processEsimInventoryAllocation: " + e.getMessage(), e);
            throw new AlepoRollBackException("Error in ESim Inventory Allocation", e.getMessage());
        }
    }


    private static String[] findParametersFromContext(String contextData)
    {
        Pattern pattern = Pattern.compile("([^=]+)_[Pp]arameters=([^,}]+)");
        Matcher matcher = pattern.matcher(contextData);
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


    private static void processLocalInventory(String iccIDValue, DelegateContext ctx)
    {
        DelegateResponse downloadOrderResponse = DelegateHandler.getInstance().process(esimContext);
        if (downloadOrderResponse.getStatusCode() == 0 || downloadOrderResponse.getStatusCode() == 200)
        {
            updateInventory(iccIDValue, ctx);
        }
        else
        {
            throw new AlepoRollBackException("Error Occur during Inventory Allocation On SMDP", iccIDValue);
        }
    }


    private static void processExternalInventory(DelegateContext ctx)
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
                updateInventory(iccid, ctx);
                Map<String, Object> contextMap = ctx.getKeyparamMap();
                updateIccidInContext(contextMap, iccid);
            }
            catch (Exception e)
            {
                logger.error("Error parsing ICCID from response: " + e.getMessage());
                throw new AlepoRollBackException("Error Occur during Inventory Allocation On SMDP", e.getMessage());
            }
        }
    }


    private static void updateInventory(String iccID, DelegateContext ctx)
    {
        try
        {
            InventoryRepository inventory = InventoryRepositoryLocalServiceUtil.getInventoryRepository(iccID);
            if (inventory != null)
            {
                inventory.setStatus(1);
                inventory.setEsimStatus(InventoryState.LINKED.getIntValue());
                InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventory);
                esimContext.setOperationCode("addSubscriber");
                esimContext.setValue(Subscriber.class.getName(), ctx.getValue(Subscriber.class.getName()));
                esimContext.setValue(SubscriberDetail.class.getName(), ctx.getValue(SubscriberDetail.class.getName()));
            }
            else
            {
                logger.error("Given IccID is not in inventory");
                throw new AlepoRollBackException("Inventory not Found in CRM", iccID);
            }
        }
        catch (Exception e)
        {
            logger.error("Error updating inventory: " + e.getMessage());
            throw new AlepoRollBackException("Error Occur during Inventory Update", e.getMessage());
        }
    }


    private static String updateIccidInContext(Map<String, Object> contextMap, String newIccid)
    {
        try
        {
            String targetKey = contextMap.keySet().stream().filter(key -> key.toLowerCase().endsWith("_parameters")).filter(key -> {
                String value = String.valueOf(contextMap.get(key));
                return containsEID(value);
            }).findFirst().orElseThrow(() -> new IllegalStateException("No key found with _parameters suffix containing EID"));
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
        catch (Exception e)
        {
            logger.error("Error updating ICCID in context: " + e.getMessage(), e);
            throw new RuntimeException("Error updating ICCID in context: " + e.getMessage(), e);
        }
    }
}