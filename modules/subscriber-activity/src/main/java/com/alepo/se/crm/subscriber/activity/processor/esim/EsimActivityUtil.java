package com.alepo.se.crm.subscriber.activity.processor.esim;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.crm.inventory.enums.InventoryState;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryRepositoryException;
import com.alepo.se.crm.inventory.exception.NoSuchInventoryTypeException;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.pc.model.ServiceParameters;
import com.alepo.se.crm.pc.service.ServiceParametersLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsHistoryUtil;
import com.alepo.se.crm.subscriber.pojo.ServiceRequest;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;


public class EsimActivityUtil
{

    private static final Log logger = LogFactoryUtil.getLog(EsimActivityUtil.class);
    private static final Pattern EID_HEX_PATTERN = Pattern.compile("^[0-9A-Fa-f]{32}$");


    private static boolean isLocalInventoryFlow()
    {
        return GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("eSim Configurations", "enableLocalInventory", StringPool.BLANK), false);
    }


    public static void processEsimInventoryAllocation(DelegateContext ctx, Map<String, String> eSimServiceParameters, ServiceRequest serviceRequest)
    {
        validateESimServiceParameters(eSimServiceParameters);
        String eidValue = eSimServiceParameters.get(StringPoolExt.EID);
        String iccidValue = eSimServiceParameters.get(StringPoolExt.ICCID);
        if (isLocalInventoryFlow())
        {
            processLocalInventory(eidValue, iccidValue, ctx);
        }
        else
        {
            processExternalInventory(eidValue, ctx, eSimServiceParameters, serviceRequest);
        }
    }


    private static void processLocalInventory(String eidValue, String iccidValue, DelegateContext ctx)
    {
        InventoryRepository inventory = null;
        if (StringUtils.isBlank(iccidValue))
        {
            inventory = selectRandomICCID(ctx.getOperationCode());
        }
        else
        {
            inventory = validateAndRetrieveInventory(eidValue, iccidValue);
        }
        ctx.setValue("EID", eidValue);
        ctx.setValue("ICCID", inventory.getInventoryItem());
        DelegateResponse downloadOrderResponse = DelegateHandler.getInstance().process(ctx, PipelineOperationsConstants.ESIMDOWNLOADORDER);
        if (downloadOrderResponse.getStatusCode() == 0 || downloadOrderResponse.getStatusCode() == 200)
        {
            inventory.setEsimStatus(InventoryState.LINKED.getIntValue());
            InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventory);
            // TODO: Check whether explicit operations history logging is required
            logOperationsHistory(ctx);
        }
        else
        {
            logger.error("Failed to perform operation eSimDownloadOrder : " + downloadOrderResponse.getStatusMessage());
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_ERROR_DURING_INVENTORY_ALLOCATION);
        }
    }


    private static void processExternalInventory(String eidValue, DelegateContext ctx, Map<String, String> eSimServiceParameters,
            ServiceRequest serviceRequest)
    {
        ctx.setValue("EID", eidValue);
        // Pass operator specific profileType
        ctx.setValue("profileType", StringPool.BLANK);
        DelegateResponse downloadOrderResponse = DelegateHandler.getInstance().process(ctx, PipelineOperationsConstants.ESIMDOWNLOADORDER);
        if (downloadOrderResponse.getStatusCode() == 0 || downloadOrderResponse.getStatusCode() == 200)
        {
            try
            {
                String jsonString = (String) downloadOrderResponse.getKeyparamMap().get("responseBody");
                JSONObject jsonResponse = JSONFactoryUtil.createJSONObject(jsonString);
                String iccidValue = jsonResponse.getString("iccid");
                logger.info("ICCID received in SMDP response: " + iccidValue);
                InventoryRepository inventory = validateAndRetrieveInventory(eidValue, iccidValue);
                inventory.setEsimStatus(InventoryState.LINKED.getIntValue());
                InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventory);
                String imsiValue = getIMSIFromBundledInventory(inventory, serviceRequest);
                eSimServiceParameters.put(StringPoolExt.ICCID, iccidValue);
                eSimServiceParameters.put(StringPoolExt.IMSI, imsiValue);
                logOperationsHistory(ctx);
            }
            catch (JSONException e)
            {
                logger.error("Error while parsing response string to JSON " + e.getMessage(), e);
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_ERROR_DURING_INVENTORY_ALLOCATION);
            }
        }
        else
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_ERROR_DURING_INVENTORY_ALLOCATION);
        }
    }


    private static String getIMSIFromBundledInventory(InventoryRepository inventory, ServiceRequest serviceRequest)
    {
        ServiceParameters serviceParameter = ServiceParametersLocalServiceUtil.findParameterServiceAndServiceOptions(StringPoolExt.IMSI,
                (int) serviceRequest.getServiceIndex(), (int) serviceRequest.getServiceOptionIndex());
        String defaultValue = serviceParameter.getDefaultValue();
        // defaultValue will be like <INV:IMSI:InputData1>
        defaultValue = defaultValue.replace("<", "");
        defaultValue = defaultValue.replace(">", "");
        String[] array = defaultValue.split(":");
        String bundledInventoryName = array[1];
        if (!bundledInventoryName.equalsIgnoreCase(StringPoolExt.ICCID))
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INCORRECT_BUNDLED_INVENTORY_CONFIGURATION, StringPoolExt.ICCID,
                    StringPoolExt.IMSI);
        }
        String columnName = array[2];
        String IMSIValue = (String) UIHelper.getValue(inventory, columnName);
        return IMSIValue;
    }


    private static InventoryRepository selectRandomICCID(String operation)
    {
        try
        {
            String queryId = StringPool.BLANK;
            if (operation.equalsIgnoreCase(PipelineOperationsConstants.ADDSUBSCRIBER))
            {
                queryId = "INVENTORY_ALLOCATION.LIST";
            }
            else if (operation.equalsIgnoreCase(PipelineOperationsConstants.PURCHASESERVICE))
            {
                queryId = "INVENTORY_ALLOCATION_SERVICES.LIST";
            }
            Map<String, Object> filterClause = new HashMap<String, Object>();
            InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(StringPoolExt.ICCID);
            filterClause.put("inventorytype.inventorytypeindex", inventoryType.getInventoryTypeIndex());
            List<InventoryRepository> inventoryRepositoryList = InventoryRepositoryLocalServiceUtil.getInventoryRepositoryListByCustomQuery(queryId,
                    filterClause);
            if (inventoryRepositoryList.size() <= 0)
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_ICCID_INVENTORY_UNAVAILABLE);
            }
            return inventoryRepositoryList.get(0);
        }
        catch (NoSuchInventoryTypeException e)
        {
            logger.error("Inventory type ICCID does not exist: " + e.getMessage(), e);
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVENTORY_TYPE_DOES_NOT_EXIST, StringPoolExt.ICCID);
        }
        catch (SystemException | ClassNotFoundException e)
        {
            logger.error("Failed to get Inventory type ICCID: " + e.getMessage(), e);
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_FAILED_TO_GET_RANDOM_ICCID);
        }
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


    private static InventoryRepository validateAndRetrieveInventory(String eidValue, String iccidValue)
    {
        try
        {
            InventoryRepository inventory = InventoryRepositoryLocalServiceUtil.getInventoryRepository(iccidValue);
            if (inventory.getEsimStatus() != 0 || inventory.getStatus() != 0)
            {
                logger.error("eSIM Profile status for ICCID " + iccidValue + " is not in Available State");
                throw new NoSuchInventoryRepositoryException();
            }
            return inventory;
        }
        catch (SystemException | NoSuchInventoryRepositoryException e)
        {
            if (!isLocalInventoryFlow())
            {
                processESimCancelOrder(eidValue, iccidValue);
            }
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVENTORY_IS_UNAVAILABLE, iccidValue);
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
            logger.error("Failed to log operations history for eSimDownloadOrder : " + e.getMessage());
        }
    }


    public static DelegateResponse processESimCancelOrder(String eid, String iccid)
    {
        DelegateResponse cancelOrderResponse = new DelegateResponse();
        logger.info("Processing eSimCancelOrder operation with ICCID: " + iccid);
        DelegateContext cancelOrderContext = new DelegateContext();
        cancelOrderContext.setValue("eid", eid);
        cancelOrderContext.setValue("iccid", iccid);
        cancelOrderContext.setValue("finalProfileStatusIndicator", "AVAILABLE");
        cancelOrderResponse = DelegateHandler.getInstance().process(cancelOrderContext, PipelineOperationsConstants.ESIMCANCELORDER);
        return cancelOrderResponse;
    }


    public static void updateESimProfileStatusToAvailable(String iccid)
    {
        InventoryRepository inventory = InventoryRepositoryLocalServiceUtil.getInventoryRepository(iccid);
        inventory.setEsimStatus(InventoryState.AVAILABLE.getIntValue());
        InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventory);
        logger.info("ICCID eSim Profile status is updated to Available");
    }
}
