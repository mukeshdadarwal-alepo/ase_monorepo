package com.alepo.se.crm.subscriber.activity.processor.esim;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;

import com.liferay.portal.kernel.util.GetterUtil;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonObject;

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
        boolean enableLocalInventory = GetterUtil
                .getBoolean(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "eSim Configurations", "enableLocalInventory"));
        String contextData = ctx.getKeyparamMap().toString();
        String iccIDValue = null, eidValue = null;
        Matcher matcher = Pattern.compile("([\\w\\s]+)_parameters=EID=(\\d+);MSISDN=\\d+;ICCID=(\\d+)").matcher(contextData);
        if (matcher.find())
        {
            eidValue = matcher.group(2);
            if (enableLocalInventory)
            {
                iccIDValue = matcher.group(3);
            }
        }
        esimContext.setOperationCode("eSimDownloadOrder");
        esimContext.setValue("EID", eidValue);
        if (enableLocalInventory)
        {
            esimContext.setValue("ICCID", iccIDValue);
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
        else
        {
            DelegateResponse downloadOrderResponse = DelegateHandler.getInstance().process(esimContext);
            if (downloadOrderResponse.getStatusCode() == 0 || downloadOrderResponse.getStatusCode() == 200)
            {
                try
                {
                    String responseBody = downloadOrderResponse.getKeyparamMap().toString();
                    JsonElement jsonElement = new JsonParser().parse(responseBody);
                    JsonObject jsonObject = jsonElement.getAsJsonObject();
                    // Navigate to "ResponseBody.body.iccid"
                    JsonObject responseBodyObj = jsonObject.getAsJsonObject("ResponseBody").getAsJsonObject("body");
                    String iccid = responseBodyObj.get("iccid").getAsString();
                    updateInventory(iccid, ctx);
                    //inventory Allocation logic for external system starts here
                }
                catch (Exception e)
                {
                    logger.error("Error parsing ICCID from response: " + e.getMessage());
                    throw new AlepoRollBackException("Error Occur during Inventory Allocation On SMDP", e.getMessage());
                }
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
                inventory.setInputData2("Linked");
                inventory.setStatus(1);
                InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventory);
                esimContext.setOperationCode("addSubscriber");
                esimContext.setValue(Subscriber.class.getName(), ctx.getValue(Subscriber.class.getName()));
                esimContext.setValue(SubscriberDetail.class.getName(), ctx.getValue(SubscriberDetail.class.getName()));
            }
        }
        catch (Exception e)
        {
            logger.error("Error parsing ICCID from response: " + e.getMessage());
            throw new AlepoRollBackException("Error Occur during Inventory Allocation On SMDP", e.getMessage());
        }
    }
}
