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
import com.alepo.se.crm.subscriber.model.ServicesTransactions;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.pojo.ServiceRequest;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;


public class EsimActivityUtil
{

    private static final Log logger = LogFactoryUtil.getLog(EsimActivityUtil.class);
    private static final Pattern EID_HEX_PATTERN = Pattern.compile("^[0-9A-Fa-f]{32}$");


    private static boolean isLocalInventoryFlow()
    {
        return GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("eSim Configurations", "enableLocalInventory", StringPool.BLANK), true);
    }


    public static void processEsimInventoryAllocation(DelegateContext ctx, ServiceRequest serviceRequest)
    {
        Map<String, String> eSimServiceParameters = serviceRequest.getInputDataParameters();
        validateESimServiceParameters(ctx.getOperationCode(), eSimServiceParameters);
        String eidValue = eSimServiceParameters.get(StringPoolExt.EID);
        String iccidValue = eSimServiceParameters.get(StringPoolExt.ICCID);
        String msisdnValue = eSimServiceParameters.get(StringPoolExt.MSISDN);
        if (StringUtils.isBlank(msisdnValue) && ctx.getOperationCode().equalsIgnoreCase(PipelineOperationsConstants.ADDSUBSCRIBER))
        {
            InventoryRepository msisdnInventory = selectRandomMSISDN(ctx.getOperationCode(), ctx);
            eSimServiceParameters.put(StringPoolExt.MSISDN, msisdnInventory.getInventoryItem());
        }
        if (isLocalInventoryFlow())
        {
            processLocalInventory(eidValue, iccidValue, ctx, eSimServiceParameters, serviceRequest);
        }
        else
        {
            processExternalInventory(eidValue, ctx, eSimServiceParameters, serviceRequest);
        }
        eSimServiceParameters.put(StringPoolExt.ESIM, StringPoolExt.ESIM_TRUE);
    }


    private static void processLocalInventory(String eidValue, String iccidValue, DelegateContext ctx, Map<String, String> eSimServiceParameters,
            ServiceRequest serviceRequest)
    {
        InventoryRepository inventory = null;
        if (StringUtils.isBlank(iccidValue))
        {
            inventory = selectRandomICCID(ctx.getOperationCode(), ctx);
            String imsiValue = getIMSIFromBundledInventory(inventory, serviceRequest);
            eSimServiceParameters.put(StringPoolExt.ICCID, inventory.getInventoryItem());
            eSimServiceParameters.put(StringPoolExt.IMSI, imsiValue);
        }
        else
        {
            inventory = validateAndRetrieveInventory(eidValue, iccidValue, ctx);
            String imsiValue = eSimServiceParameters.get(StringPoolExt.IMSI);
            if (StringUtils.isBlank(imsiValue))
            {
                imsiValue = getIMSIFromBundledInventory(inventory, serviceRequest);
                eSimServiceParameters.put(StringPoolExt.IMSI, imsiValue);
            }
        }
        ctx.setValue("EID", eidValue);
        ctx.setValue("ICCID", inventory.getInventoryItem());
        DelegateResponse downloadOrderResponse = DelegateHandler.getInstance().process(ctx, PipelineOperationsConstants.ESIMDOWNLOADORDER);
        if (downloadOrderResponse.getStatusCode() == 0)
        {
            inventory.setEsimStatus(InventoryState.LINKED.getIntValue());
            InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventory);
            logOperationsHistory(ctx, PipelineOperationsConstants.ESIMDOWNLOADORDER);
        }
        else
        {
            logger.error(downloadOrderResponse.getStatusMessage());
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_ERROR_SMDP_DOWNLOAD_ORDER, downloadOrderResponse.getStatusMessage());
        }
    }


    private static void processExternalInventory(String eidValue, DelegateContext ctx, Map<String, String> eSimServiceParameters,
            ServiceRequest serviceRequest)
    {
        ctx.setValue("EID", eidValue);
        // Pass operator specific profileType
        ctx.setValue("profileType", getProfileType(ctx));
        DelegateResponse downloadOrderResponse = DelegateHandler.getInstance().process(ctx, PipelineOperationsConstants.ESIMDOWNLOADORDER);
        if (downloadOrderResponse.getStatusCode() == 0)
        {
            JSONObject jsonResponse = (JSONObject) downloadOrderResponse.getKeyparamMap().get("responseBody");
            String iccidValue = jsonResponse.getString("iccid");
            logger.info("ICCID received in SMDP response: " + iccidValue);
            InventoryRepository inventory = validateAndRetrieveInventory(eidValue, iccidValue, ctx);
            inventory.setEsimStatus(InventoryState.LINKED.getIntValue());
            InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventory);
            String imsiValue = getIMSIFromBundledInventory(inventory, serviceRequest);
            eSimServiceParameters.put(StringPoolExt.ICCID, iccidValue);
            eSimServiceParameters.put(StringPoolExt.IMSI, imsiValue);
            logOperationsHistory(ctx, PipelineOperationsConstants.ESIMDOWNLOADORDER);
        }
        else
        {
            logger.error(downloadOrderResponse.getStatusMessage());
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_ERROR_SMDP_DOWNLOAD_ORDER, downloadOrderResponse.getStatusMessage());
        }
    }


    private static String getProfileType(DelegateContext ctx)
    {
        SubscriberDetail subscriberDetail = (SubscriberDetail) ctx.getValue(SubscriberDetail.class.getName());
        String userCategory = subscriberDetail.getUserCategoryName();
        if (StringUtils.isBlank(userCategory))
        {
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_MANDATORY_PROFILE_TYPE_MISSING);
        }
        return userCategory;
    }


    private static String getIMSIFromBundledInventory(InventoryRepository inventory, ServiceRequest serviceRequest)
    {
        ServiceParameters serviceParameter = ServiceParametersLocalServiceUtil.findParameterServiceAndServiceOptions(StringPoolExt.IMSI,
                (int) serviceRequest.getServiceIndex(), (int) serviceRequest.getServiceOptionIndex());
        String defaultValue = serviceParameter.getDefaultValue();
        // defaultValue will be like <INV:ICCID:InputData1>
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


    private static InventoryRepository selectRandomICCID(String operation, DelegateContext ctx)
    {
        return selectRandomInventory(operation, ctx, StringPoolExt.ICCID);
    }


    private static InventoryRepository selectRandomInventory(String operation, DelegateContext ctx, String inventoryTypeName)
    {
        try
        {
            String queryId = StringPool.BLANK;
            /*
             * operations1 is set of operations which use query
             * "INVENTORY_ALLOCATION.LIST" for listing eligible inventories for allocation
             * from UI. operations2 is set of operations which use query
             * "INVENTORY_ALLOCATION_SERVICES.LIST" for listing eligible inventories for
             * allocation from UI
             */
            Set<String> operations1 = Set.of(PipelineOperationsConstants.ADDSUBSCRIBER.toUpperCase(),
                    PipelineOperationsConstants.ADDSUBSCRIPTIONSERVICE.toUpperCase());
            Set<String> operations2 = Set.of(PipelineOperationsConstants.PURCHASESERVICE.toUpperCase(),
                    PipelineOperationsConstants.UPDATESUBSCRIBERSERVICE.toUpperCase(), PipelineOperationsConstants.REPLACESIM.toUpperCase());
            operation = operation.toUpperCase();
            if (operations1.contains(operation))
            {
                queryId = "INVENTORY_ALLOCATION.LIST";
            }
            else if (operations2.contains(operation))
            {
                queryId = "INVENTORY_ALLOCATION_SERVICES.LIST";
            }
            Map<String, Object> filterClause = new HashMap<>();
            Map<String, String> placeholders = new HashMap<>();
            InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(inventoryTypeName);
            filterClause.put("inventorytype.inventorytypeindex", inventoryType.getInventoryTypeIndex());
            placeholders.put("@userIndex@", ctx.getStringValue("subscriberIndex"));
            List<InventoryRepository> inventoryRepositoryList = InventoryRepositoryLocalServiceUtil.getInventoryRepositoryListByCustomQuery(queryId,
                    filterClause, placeholders);
            if (inventoryRepositoryList.size() <= 0)
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVENTORY_UNAVAILABLE, inventoryTypeName);
            }
            return inventoryRepositoryList.get(0);
        }
        catch (NoSuchInventoryTypeException e)
        {
            logger.error("Inventory type " + inventoryTypeName + " does not exist: " + e.getMessage(), e);
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVENTORY_TYPE_DOES_NOT_EXIST, inventoryTypeName);
        }
        catch (SystemException e)
        {
            logger.error("Failed to get Inventory type " + inventoryTypeName + ": " + e.getMessage(), e);
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_FAILED_TO_ALLOCATE_RANDOM_INVENTORY, inventoryTypeName);
        }
    }


    private static InventoryRepository selectRandomMSISDN(String operation, DelegateContext ctx)
    {
        return selectRandomInventory(operation, ctx, StringPoolExt.MSISDN);
    }


    private static void validateESimServiceParameters(String operation, Map<String, String> eSimServiceParameters) throws AlepoRollBackException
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
            if (!operation.equalsIgnoreCase(PipelineOperationsConstants.ADDSUBSCRIBER)
                    && !operation.equalsIgnoreCase(PipelineOperationsConstants.UPDATESUBSCRIBERSERVICE)
                    && !operation.equalsIgnoreCase(PipelineOperationsConstants.REPLACESIM))
            {
                throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_MSISDN_NOT_FOUND_OR_IS_EMPTY);
            }
        }
    }


    private static InventoryRepository validateAndRetrieveInventory(String eidValue, String iccidValue, DelegateContext ctx)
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
                processESimCancelOrder(eidValue, iccidValue, ctx.getStringValue("subscriberIndex"), null, false, true);
            }
            throw new AlepoRollBackException(SubscriberActivityErrorKeys.KEY_INVENTORY_IS_UNAVAILABLE, iccidValue);
        }
    }


    private static void logOperationsHistory(DelegateContext ctx, String operation)
    {
        try
        {
            OperationsEvent event = OperationsEventLocalServiceUtil.getOperationsEvent(operation);
            if (event != null && event.isOperationHistorySupported())
            {
                SubscriberOperationsHistoryUtil.writeOperationsHistory(event.getCommandName(), event, ctx);
            }
        }
        catch (NoSuchOperationsEventException | SystemException e)
        {
            logger.error("Failed to log operations history: " + e.getMessage());
        }
    }


    public static DelegateResponse processESimCancelOrder(String eid, String iccid, String subscriberIndex, InventoryRepository inventory,
            boolean isUpdateInventory, boolean isLogOperationsHistory)
    {
        logger.info("Processing eSimCancelOrder operation with ICCID: " + iccid);
        DelegateContext cancelOrderCtx = new DelegateContext();
        cancelOrderCtx.setValue("eid", eid);
        cancelOrderCtx.setValue("iccid", iccid);
        cancelOrderCtx.setValue("finalProfileStatusIndicator", StringPoolExt.AVAILABLE);
        cancelOrderCtx.setValue("subscriberIndex", subscriberIndex);
        cancelOrderCtx.setOperationCode(PipelineOperationsConstants.ESIMCANCELORDER);
        DelegateResponse cancelOrderResponse = DelegateHandler.getInstance().process(cancelOrderCtx);
        if (isUpdateInventory && cancelOrderResponse.getStatusCode() == 0)
        {
            inventory.setEsimStatus(InventoryState.AVAILABLE.getIntValue());
            InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventory);
            logger.info("eSim Profile status for ICCID " + iccid + " is updated to Available");
        }
        if (isLogOperationsHistory)
        {
            logOperationsHistory(cancelOrderCtx, PipelineOperationsConstants.ESIMCANCELORDER);
        }
        return cancelOrderResponse;
    }


    public static boolean isESimSwitchRequest(ServicesTransactions servicesTransaction, Map<String, String> serviceParameters)
    {
        boolean isESimSwitchRequest = false;
        if (serviceParameters != null && StringUtils.isNotBlank(serviceParameters.get(StringPoolExt.EID)))
        {
            String newEID = serviceParameters.get(StringPoolExt.EID);
            String oldEID = servicesTransaction.getServiceParameterValue(StringPoolExt.EID);
            if (!StringUtils.equals(newEID.trim(), oldEID.trim()))
            {
                isESimSwitchRequest = true;
            }
        }
        return isESimSwitchRequest;
    }
}
