package com.alepo.se.crm.subscriber.activity.porcessor.inventory;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.model.StockTransferHistory;
import com.alepo.se.crm.inventory.model.StockTransferItems;
import com.alepo.se.crm.inventory.model.StockTransferNoteDetail;
import com.alepo.se.crm.inventory.model.StockTransferNotes;
import com.alepo.se.crm.inventory.model.StockTransferPolicyDetail;
import com.alepo.se.crm.inventory.processor.InventoryTransferData;
import com.alepo.se.crm.inventory.processor.InventoryTransferHelper;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferHistoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferItemsLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferNoteDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferNotesLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferPolicyDetailLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferPolicyLocalServiceUtil;
import com.alepo.se.crm.inventory.service.persistence.StockTransferNoteDetailUtil;
import com.alepo.se.crm.inventory.util.InventoryTransferTask;
import com.alepo.se.crm.inventory.util.InventoryTransferTaskData;
import com.alepo.se.crm.reseller.constants.AffiliateState;
import com.alepo.se.crm.reseller.constants.ResellerErrorCode;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.processor.AffiliateAllowedStateUtil;
import com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.exception.NoSuchSubscriberException;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.pojo.LogWriterVO;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.Subscriber;


public class InventoryTransferFacade
{

    /** The logger. */
    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    private Map<String, String> statusMap = new HashMap<String, String>();
    protected Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    protected DecimalFormat df = new DecimalFormat(constantsMap.get("currencyFormat"));
    private static final String inventoryLockInsert = "insert into inventoryLockRecords values ";
    private static final String inventoryLockDelete = "delete from inventoryLockRecords where inventoryIndex in (";


    public static InventoryTransferFacade getInstance()
    {
        return new InventoryTransferFacade();
    }


    /**
     * The method transferInventory manages inventory transfer movement from one location
     * to another. one location to another.
     * 
     * @param context the context
     * @param the response DelegateResponse
     * @throws AlepoCustomException the alepo custom exception
     */
    public void transferInventory(DelegateContext ctx, DelegateResponse response) throws PortalException, SystemException, AlepoCustomException
    {
        String logFilePath = "";
        Map<String, String[]> parameterMap = ctx.getHTTPParameterMap();
        String transferFrom = String.valueOf(parameterMap.get("transferFrom")[0]);
        String transferTo = String.valueOf(parameterMap.get("transferTo")[0]);
        String transferType = String.valueOf(parameterMap.get("transferType")[0]);
        String issuedBy = String.valueOf(parameterMap.get("issuedBy")[0]);
        String comment = String.valueOf(parameterMap.get("comment")[0]);
        String[] inventoryIndexArray = parameterMap.get("inventoryIndex");
        logger_.debug(" transferFrom :" + transferFrom + "\n transferTo :" + transferTo + "\n issuedBy :" + issuedBy + "\n comment :" + comment
                + "\n inventoryIndexArray " + Arrays.toString(inventoryIndexArray));
        long noteIndex = ctx.containsKey("noteIndex")
                ? Long.parseLong(ctx.getStringValue("noteIndex"))
                : CounterLocalServiceUtil.increment(StockTransferNotes.class.getName());
        ctx.setValue("noteIndex", noteIndex);
        statusMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "InventoryStatus");
        ctx.setValue("validateAutoAccept", true);
        try
        {
            if (PropsUtil.get("ServiceProviderName").equalsIgnoreCase(transferTo))
            {
                ctx.setValue("validateAutoAccept", false);
            }
        }
        catch (Exception e)
        {
            logger_.debug(e.getMessage());
        }
        /**
         * First Insert the stock transfer Items , If all inserted successfully then
         * insert stock note.
         */
        long successCount = 0;
        if (inventoryIndexArray.length > 50)
        {
            successCount = insertStockTransferItemsExecutor(transferTo, noteIndex, inventoryIndexArray, ctx);
            calculateChargesForTransfer(ctx);
        }
        else
        {
            successCount = insertStockTransferItems(transferTo, noteIndex, inventoryIndexArray, ctx);
        }
        /**
         * Inserting StockTransferNotes entry after all items are transfered.
         */
        if (successCount > 0)
        {
            StockTransferNotes transferNote = StockTransferNotesLocalServiceUtil.createStockTransferNotes(noteIndex);
            transferNote.setTransferType(transferType);
            transferNote.setCreationTime(new Date());
            transferNote.setCreatedBy(issuedBy);
            transferNote.setIssuedBy(issuedBy);
            transferNote.setIssuedWhen(new Date());
            transferNote.setTransferFrom(transferFrom);
            transferNote.setTransferTo(transferTo);
            transferNote.setComment(comment);
            transferNote.setStatus((int) ctx.getValue("StockTransferNoteStatus"));
            StockTransferNotesLocalServiceUtil.addStockTransferNotes(transferNote);
            StockTransferHistory stockTransferHistory = StockTransferHistoryLocalServiceUtil
                    .createStockTransferHistory(CounterLocalServiceUtil.increment(StockTransferHistory.class.getName()));
            stockTransferHistory.setStockTransferId(transferNote.getNoteIndex());
            stockTransferHistory.setStatus(transferNote.getStatus());
            stockTransferHistory.setPerformedBy(ctx.getStringValue("performedBy"));
            stockTransferHistory.setTransactionDate(ctx.getDateStamp());
            StockTransferHistoryLocalServiceUtil.addStockTransferHistory(stockTransferHistory);
            logger_.info("Added history for : " + stockTransferHistory.getStockTransferId() + " " + stockTransferHistory.getPerformedBy() + " "
                    + stockTransferHistory.getTransactionDate());
            response.setValue("noteIndex", noteIndex);
            response.setValue("successCount", successCount);
            response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESSFULLY_TRANSFERED, Long.toString(noteIndex));
        }
        else
        {
            String failedCount = "";
            if (ctx.containsKey("failedCount"))
            {
                failedCount = GetterUtil.getString(String.valueOf(ctx.getValue("failedCount")));
            }
            response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY, failedCount, logFilePath);
        }
    }


    /**
     * Inserts the stock transfer items.
     *
     * @param transferTo the transfer to
     * @param noteIndex the note index
     * @param inventoryIndexArray the inventory index array
     * @param context the context
     * @return the long
     * @throws Exception
     */
    private long insertStockTransferItems(String transferTo, long noteIndex, String[] inventoryIndexArray, DelegateContext context)
            throws PortalException, SystemException, AlepoCustomException
    {
        long successCount = 0, failedCount = 0;
        List<LogWriterVO> listLogWriterVO = new ArrayList<LogWriterVO>();
        Map<String, Integer> autoAcceptMap = new HashMap<String, Integer>();
        int status = 5;
        int StockTransferNoteStatus = 0;
        for (String inventoryIndex : inventoryIndexArray)
        {
            Long inventoryRepositoryIndex = GetterUtil.getLong(inventoryIndex);
            logger_.debug("inventoryRepositoryIndex is :" + inventoryRepositoryIndex);
            /**
             * Update Location of the inventory
             */
            InventoryRepository inventoryRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(inventoryRepositoryIndex);
            if (!inventoryRepository.getLocation().equalsIgnoreCase(context.getStringValue("transferFrom")))
            {
                throw new AlepoCustomException(context.getOperationCode(), "Inventory " + inventoryRepository.getInventoryItem()
                        + " does not belong to affiliate " + context.getStringValue("transferFrom"));
            }
            if ((boolean) context.getValue("validateAutoAccept"))
            {
                status = getInventoryStatus((long) inventoryRepository.getInventoryTypeIndex(), autoAcceptMap, context);
            }
            if (inventoryRepository.getLocation().equalsIgnoreCase(transferTo))
            {
                throw new AlepoCustomException(context.getOperationCode(), InventoryErrorKeys.KEY_CAN_NOT_TRANSFER_TO_SAME_AFFILIATE);
            }
            if (inventoryRepository.getStatus() != 0 && inventoryRepository.getStatus() != 7)
            {
                logger_.debug("Inventory items are in use by the subscriber" + inventoryRepository.getInventoryItem());
                LogWriterVO logWriterVO = new LogWriterVO();
                logWriterVO.setErrorCode("999");
                if (inventoryRepository.getStatus() == 1)
                {
                    logWriterVO.setErrorMessage("Inventory item is in use by the subscriber : ");
                    logWriterVO.setColumnList("Inventory item is in use by the subscriber >> UserIndex : " + inventoryRepository.getUserIndex()
                            + " , InventoryItem : " + inventoryRepository.getInventoryItem());
                }
                else
                {
                    logWriterVO.setErrorMessage("Inventory item can't be transfered : ");
                    logWriterVO.setColumnList("Inventory item is in status : " + statusMap.get(String.valueOf(inventoryRepository.getStatus()))
                            + " , InventoryItem : " + inventoryRepository.getInventoryItem());
                }
                listLogWriterVO.add(logWriterVO);
                failedCount++;
            }
            else
            {
                inventoryRepository.setStatus(status);
                inventoryRepository.setLocation(transferTo);
                InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventoryRepository);
                /**
                 * Insert StockTransferItems entry
                 */
                StockTransferItems inventoryTransferItemsImpl = StockTransferItemsLocalServiceUtil
                        .createStockTransferItems(CounterLocalServiceUtil.increment(StockTransferItems.class.getName()));
                inventoryTransferItemsImpl.setItemIndex(inventoryRepositoryIndex);
                inventoryTransferItemsImpl.setNoteIndex(noteIndex);
                StockTransferItemsLocalServiceUtil.addStockTransferItems(inventoryTransferItemsImpl);
                successCount++;
            }
        }
        if (failedCount > 0)
        {
            String complete_path = "";
            try
            {
                complete_path = LogWriterVO.writeLogFile(listLogWriterVO, true);
                logger_.info("adding errorlogs to log file, log file written at :" + complete_path);
                context.setValue("logFilePath", complete_path);
            }
            catch (Exception e)
            {
                logger_.error("cannot write file for userImport/BatchOperation");
                logger_.error(e.getMessage(), e);
            }
        }
        context.setValue("performedBy", context.getUser().getScreenName());
        if (status == 0)
        {
            StockTransferNoteStatus = 1;
            context.setValue("performedBy", "Auto Accepted");
        }
        context.setValue("successCount", successCount);
        context.setValue("failedCount", failedCount);
        context.setValue("StockTransferNoteStatus", StockTransferNoteStatus);
        return successCount;
    }


    @SuppressWarnings("unused")
    private int getInventoryStatus(long inventoryTypeIndex, Map<String, Integer> autoAcceptMap, DelegateContext ctx)
            throws PortalException, SystemException, AlepoCustomException
    {
        InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(inventoryTypeIndex);
        autoAcceptMap.put(String.valueOf(inventoryType.getIsAutoAccept()), 1);
        if (autoAcceptMap.size() > 1)
        {
            throw new AlepoCustomException(ctx.getOperationCode(),
                    InventoryErrorKeys.CANNOT_TRANSFER_INVENTORY_ITEMS_WITH_DIFFERENT_AUTOACCEPT_VALUE);
        }
        if (inventoryType.getIsAutoAccept())
        {
            return 0;
        }
        return 5;
    }


    /**
     * Inserts the stock transfer items in parallel manner.
     *
     * @param transferTo the transfer to
     * @param noteIndex the note index
     * @param inventoryIndexArray the inventory index array
     * @param context the context
     * @return the long
     * @throws AlepoCustomException the alepo custom exception
     */
    private long insertStockTransferItemsExecutor(String transferTo, long noteIndex, String[] inventoryIndexArray, DelegateContext context)
            throws PortalException, SystemException, AlepoCustomException
    {
        int StockTransferNoteStatus = 0;
        /** The InventoryTransferTask executor. */
        ExecutorService inventoryTransferTaskExecutor = Executors.newFixedThreadPool(40);
        InventoryTransferTask.initializeData(transferTo, noteIndex, statusMap, context);
        InventoryTransferTaskData inventoryTransferTaskData = InventoryTransferTask.getinventoryTransferTaskData();
        if (!context.getStringValue("modeType").equals("waivecharge"))
        {
            InventoryTransferTask.setInventoryTransferDataMap();
        }
        for (String inventoryIndex : inventoryIndexArray)
        {
            if (inventoryTransferTaskData.isThrowCustomException())
            {
                inventoryTransferTaskExecutor.shutdownNow();
                throw new AlepoCustomException(context.getOperationCode(), inventoryTransferTaskData.getErrorMessageKey());
            }
            InventoryTransferTask inventoryTransferTask = new InventoryTransferTask(inventoryIndex);
            inventoryTransferTaskExecutor.execute(inventoryTransferTask);
        }
        try
        {
            logger_.info("shutdown requested..");
            inventoryTransferTaskExecutor.shutdown();
            logger_.info("waiting  for all tasks to get completed....");
            inventoryTransferTaskExecutor.awaitTermination(Long.MAX_VALUE, TimeUnit.SECONDS);
            if (inventoryTransferTaskData.getFailedCount() > 0)
            {
                String complete_path = "";
                complete_path = LogWriterVO.writeLogFile(inventoryTransferTaskData.getListLogWriterVO(), true);
                logger_.info("adding errorlogs to log file, log file written at :" + complete_path);
                context.setValue("logFilePath", complete_path);
            }
        }
        catch (Exception e)
        {
            logger_.error("cannot write file for userImport/BatchOperation");
            logger_.error(e.getMessage(), e);
        }
        context.setValue("performedBy", context.getUser().getScreenName());
        if (inventoryTransferTaskData.getStatus() == 0)
        {
            StockTransferNoteStatus = 1;
            context.setValue("performedBy", "Auto Accepted");
        }
        context.setValue("StockTransferNoteStatus", StockTransferNoteStatus);
        context.setValue("Old_InventoryRepositoryList", inventoryTransferTaskData.getOld_InventoryRepositoryList());
        context.setValue("delete_deleteStockTransferItemList", "true");
        context.setValue("transferCharge", inventoryTransferTaskData.getInventoryTransferDataMap());
        context.setValue("successCount", inventoryTransferTaskData.getSuccessCount());
        context.setValue("failedCount", inventoryTransferTaskData.getFailedCount());
        return inventoryTransferTaskData.getSuccessCount();
    }


    /**
     * The method fetchPolicyForTransfer manages inventory transfer operation from one
     * location to another.
     * 
     * @param context the context
     * @throws AlepoCustomException
     */
    public void fetchPolicyForTransfer(DelegateContext ctx) throws AlepoCustomException
    {
        String modeType = ctx.getStringValue("modeType");
        if (modeType.equalsIgnoreCase("override"))
        {
            overRideInventoryTransferCost(ctx);
        }
        else if (modeType.equalsIgnoreCase("nooverride"))
        {
            noOverRideInventoryCost(ctx);
        }
        else if (modeType.equalsIgnoreCase("waivecharge"))
        {
            noOverRideInventoryCost(ctx);
        }
    }


    private void overRideInventoryTransferCost(DelegateContext ctx) throws AlepoCustomException
    {
        try
        {
            Map<Long, InventoryTransferData> InventoryTransferDataMap = new HashMap<Long, InventoryTransferData>();
            String[] inventoryIndexArray = ctx.getStringValue("inventoryIndex").split(",", -1);
            if (inventoryIndexArray.length > 50)
            {
                // inventory transfer will be multithreaded
                ctx.setValue("transferCharge", InventoryTransferDataMap);
                return;
            }
            List<String> inventoryTypeIndexArray = Arrays.asList(ctx.getStringValue("inventoryTypeIndex").split(",", -1));
            String[] discounts = ctx.getStringValue("discount").split(",", -1);
            String[] discountType = ctx.getStringValue("discountType").split(",", -1);
            String[] taxTypeIndex = ctx.getStringValue("taxTypeIndex").split(",", -1);
            int j = 0;
            if (inventoryTypeIndexArray.size() == discounts.length && discounts.length == discountType.length
                    && discountType.length == taxTypeIndex.length && inventoryIndexArray != null)
            {
                for (int i = 0; i < inventoryIndexArray.length; i++)
                {
                    long inventoryIndex = Long.parseLong(inventoryIndexArray[i]);
                    InventoryRepository iRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(inventoryIndex);
                    if (iRepository != null)
                    {
                        if (InventoryTransferDataMap.containsKey((long) iRepository.getInventoryTypeIndex()))
                        {
                            InventoryTransferData data = InventoryTransferDataMap.get((long) iRepository.getInventoryTypeIndex());
                            data.count = data.count + 1;
                            InventoryTransferDataMap.put((long) iRepository.getInventoryTypeIndex(), data);
                        }
                        else
                        {
                            j = inventoryTypeIndexArray.indexOf(String.valueOf(iRepository.getInventoryTypeIndex()));
                            if (j > -1)
                            {
                                InventoryTransferData data = new InventoryTransferData();
                                data.cost = GetterUtil.getDouble(ctx.getStringValue(iRepository.getInventoryTypeIndex() + "_cost"), 0);
                                data.discount = GetterUtil.getDouble(discounts[j], 0);
                                data.discountType = GetterUtil.getInteger(discountType[j], 0);
                                data.taxTypeIndex = GetterUtil.getInteger(taxTypeIndex[j], 0);
                                data.inventoryTypeIndex = GetterUtil.getInteger(inventoryTypeIndexArray.get(j), 0);
                                data.count = 1;
                                InventoryTransferDataMap.put((long) iRepository.getInventoryTypeIndex(), data);
                            }
                            else
                            {
                                throw new AlepoCustomException(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY);
                            }
                        }
                    }
                    else
                    {
                        throw new AlepoCustomException(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY);
                    }
                }
            }
            else
            {
                logger_.info("invalid data received");
                throw new AlepoCustomException(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY);
            }
            ctx.setValue("transferCharge", InventoryTransferDataMap);
        }
        catch (Exception e)
        {
            logger_.info(e.getMessage());
            throw new AlepoCustomException(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY);
        }
    }


    private void noOverRideInventoryCost(DelegateContext ctx)
    {
        String transferFrom = ctx.getStringValue("transferFrom");
        String[] inventoryIndexArray = ctx.getStringValue("inventoryIndex").split(",", -1);
        Map<Long, StockTransferPolicyDetail> details = null;
        Affiliates affiliates = null;
        try
        {
            affiliates = AffiliatesLocalServiceUtil.getAffiliates(transferFrom);
            if (affiliates != null)
            {
                details = StockTransferPolicyDetailLocalServiceUtil.getInventoryTypeWiseCostForAffiliate(affiliates.getAffiliateIndex(),
                        affiliates.getPolicyIndex(), inventoryIndexArray);
                prepairData(details, ctx, inventoryIndexArray);
            }
        }
        catch (Exception e)
        {
            logger_.info(e.getMessage());
        }
    }


    private void prepairData(Map<Long, StockTransferPolicyDetail> details, DelegateContext ctx, String[] inventoryIndexArray)
    {
        try
        {
            logger_.info("stock transfer policy details.. " + details);
            Map<Long, InventoryTransferData> InventoryTransferDataMap = new HashMap<Long, InventoryTransferData>();
            long policyIndex = 0l;
            for (Entry<Long, StockTransferPolicyDetail> entry : details.entrySet())
            {
                InventoryTransferDataMap.put(entry.getKey(), new InventoryTransferData(entry.getValue()));
                policyIndex = entry.getValue().getPolicyIndex();
            }
            if (inventoryIndexArray.length > 50)
            {
                // inventory transfer will be multithreaded
                ctx.setValue("policyIndex", policyIndex);
                ctx.setValue("transferCharge", InventoryTransferDataMap);
                return;
            }
            for (String inventoryIndex : inventoryIndexArray)
            {
                InventoryRepository iRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(GetterUtil.getLong(inventoryIndex));
                if (iRepository != null)
                {
                    if (InventoryTransferDataMap.containsKey((long) iRepository.getInventoryTypeIndex()))
                    {
                        InventoryTransferData data = InventoryTransferDataMap.get((long) iRepository.getInventoryTypeIndex());
                        data.count = data.count + 1;
                        InventoryTransferDataMap.put((long) iRepository.getInventoryTypeIndex(), data);
                    }
                }
            }
            ctx.setValue("policyIndex", policyIndex);
            ctx.setValue("transferCharge", InventoryTransferDataMap);
        }
        catch (Exception e)
        {
            logger_.info(e.getMessage());
        }
    }


    /**
     * The method validateTransferAllowed manages Affiliate transfer operation from one
     * location to another.
     * 
     * @param context the context
     * @throws AlepoCustomException the alepo custom exception
     */
    public void validateTransferAllowed(DelegateContext ctx) throws SystemException, AlepoCustomException
    {
        Affiliates transferFrom = null, transferTo = null;
        try
        {
            transferFrom = AffiliatesLocalServiceUtil.getAffiliates(String.valueOf(ctx.getValue("transferFrom", "")));
            transferTo = AffiliatesLocalServiceUtil.getAffiliates(String.valueOf(ctx.getValue("transferTo", "")));
        }
        catch (SystemException e)
        {
            logger_.info(e.getMessage());
        }
        if (transferFrom != null && transferTo != null)
        {
            if (!StockTransferPolicyLocalServiceUtil.isAllowExternalToInternalTransfers(transferFrom.getAffiliateIndex()))
            {
                Integer fromPartnerType = transferFrom.getPartnerType();
                Integer toPartnerType = transferTo.getPartnerType();
                fromPartnerType = fromPartnerType != null ? fromPartnerType : 0;
                toPartnerType = toPartnerType != null ? toPartnerType : 0;
                if (fromPartnerType.intValue() == 3 && toPartnerType.intValue() == 1)
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), InventoryErrorKeys.KEY_CAN_NOT_TRANSFER_EXTERNAL_TO_INTERNAL);
                }
            }
            if (!StockTransferPolicyLocalServiceUtil.isAllowTransfersUpwardsInHierarchy(transferFrom.getAffiliateIndex()))
            {
                List<Affiliates> upwardAffiliateList = new ArrayList<>();
                upwardAffiliateList.addAll(AffiliateHierarchyLocalServiceUtil.getUpwardsAffiliateHierarchy(transferFrom.getAffiliateIndex()));
                for (Affiliates aff : upwardAffiliateList)
                {
                    logger_.info(aff.getAffiliateIndex() + " aff upward list");
                    if (aff.getAffiliateName().equals(transferTo.getAffiliateName()))
                    {
                        throw new AlepoCustomException(ctx.getOperationCode(), InventoryErrorKeys.KEY_CAN_NOT_TRANSFER_UPWARDS_IN_HIERARCHY);
                    }
                }
            }
            if (transferFrom.getAffiliateName().equals(transferTo.getAffiliateName()))
            {
                throw new AlepoCustomException(ctx.getOperationCode(), InventoryErrorKeys.KEY_AIRTIME_TRANSFER_SAME_AFFILIATE);
            }
            else if (!StockTransferPolicyLocalServiceUtil.isAllowedOutsideHierarchcy(transferFrom.getAffiliateIndex()))
            {
                try
                {
                    if (!AffiliatesLocalServiceUtil
                            .getAllAffiliateMapByPartnerCategory(transferFrom.getAffiliateIndex(),
                                    StockTransferPolicyLocalServiceUtil.isAllowExternalToInternalTransfers(transferFrom.getAffiliateIndex()),
                                    transferFrom.getAffiliateIndex(),
                                    StockTransferPolicyLocalServiceUtil.isAllowTransfersUpwardsInHierarchy(transferFrom.getAffiliateIndex()))
                            .containsKey((transferTo.getAffiliateName())))
                    {
                        throw new AlepoCustomException(ctx.getOperationCode(), InventoryErrorKeys.KEY_CAN_NOT_TRANSFER_OUTSIDE_HIERARCHY);
                    }
                }
                catch (AlepoRollBackException e)
                {
                    throw new AlepoCustomException(ctx.getOperationCode(), e);
                }
            }
            ctx.setValue("subscriberId", ctx.getStringValue("transferTo"));
        }
        else
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_AFFILIATE_NOT_FOUND);
        }
    }


    /**
     * The method calculateChargesForTransfer manages inventory transfer operation from
     * one location to another.
     * 
     * @param context the context
     * @throws AlepoCustomException the alepo custom exception
     */
    public void calculateChargesForTransfer(DelegateContext ctx) throws AlepoCustomException
    {
        long noteIndex = 0l;
        Affiliates affilites = null;
        double totalCharge = 0d, total = 0d;
        String modeType = ctx.getStringValue("modeType");
        if (ctx.containsKey("transferCharge") && ctx.containsKey("transferTo"))
        {
            try
            {
                noteIndex = ctx.containsKey("noteIndex")
                        ? Long.parseLong(ctx.getStringValue("noteIndex"))
                        : CounterLocalServiceUtil.increment(StockTransferNotes.class.getName());
                ctx.setValue("noteIndex", noteIndex);
                ctx.setValue("subscriberId", ctx.getStringValue("transferTo"));
                if (PropsUtil.get("ServiceProviderName").equalsIgnoreCase(ctx.getStringValue("transferTo")))
                {
                    logger_.info("skipping charges for Transfer to : warehouse" + ctx.getStringValue("transferTo"));
                    return;
                }
                else
                {
                    affilites = AffiliatesLocalServiceUtil.getAffiliates(ctx.getStringValue("transferTo"));
                    if (affilites == null)
                    {
                        throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_AFFILIATEID_NOT_AVAILABLE);
                    }
                }
                Map<Long, InventoryTransferData> transferCharge = (Map<Long, InventoryTransferData>) ctx.getValue("transferCharge");
                logger_.info("mycharges" + transferCharge);
                for (Entry<Long, InventoryTransferData> entry : transferCharge.entrySet())
                {
                    InventoryTransferData data = entry.getValue();
                    data.total = (data.cost * data.count);
                    InventoryTransferHelper.calculateTaxExclusive(InventoryTransferHelper.getTaxPercent(data), data);
                    if (modeType.equalsIgnoreCase("waivecharge"))
                    {
                        data.totalWaiverAmount += data.taxExclusiveAmount;
                        data.total = 0d;
                        data.tax = InventoryTransferHelper.getTaxPercent(data);
                    }
                    else
                    {
                        InventoryTransferHelper.calculateDiscountTotal(data);
                        InventoryTransferHelper.calculateTaxTotal(InventoryTransferHelper.getTaxPercent(data), data);
                        total = data.calculatedTax + data.total;
                    }
                    totalCharge += total;
                    StockTransferNoteDetail noteDetail = StockTransferNoteDetailUtil
                            .create(CounterLocalServiceUtil.increment(StockTransferNoteDetail.class.getName()));
                    noteDetail.setCost(GetterUtil.getDouble(df.format(data.cost), 0));
                    noteDetail.setDiscount(GetterUtil.getDouble(df.format(data.discount), 0));
                    noteDetail.setDiscountType(data.discountType);
                    noteDetail.setQuantity((long) data.count);
                    noteDetail.setCalculatedDiscount(GetterUtil.getDouble(df.format(data.calculatedDiscount), 0));
                    noteDetail.setTax(GetterUtil.getDouble(df.format(data.tax), 0));
                    noteDetail.setCalculatedTax(GetterUtil.getDouble(df.format(data.calculatedTax), 0));
                    noteDetail.setTotal(GetterUtil.getDouble(df.format(total), 0));
                    noteDetail.setNoteIndex(noteIndex);
                    noteDetail.setTaxExclusiveAmount(GetterUtil.getDouble(df.format(data.taxExclusiveAmount)));
                    noteDetail.setInventoryTypeIndex(data.inventoryTypeIndex);
                    noteDetail.setTotalWaiverAmount(data.totalWaiverAmount);
                    noteDetail.setTaxTypeIndex(data.taxTypeIndex);
                    logger_.info("noteDetail" + noteDetail);
                    logger_.info("totalCharge" + totalCharge);
                    StockTransferNoteDetailLocalServiceUtil.addStockTransferNoteDetail(noteDetail);
                }
                ctx.setValue("chargeAmount", totalCharge);
            }
            catch (Exception e)
            {
                logger_.info(e.getMessage());
                throw new AlepoCustomException(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY);
            }
        }
    }


    /**
     * The method validateAffiliateBalance manages to validate affiliate balance of
     * affliate from where transfer operation happening.
     * 
     * @param context the context
     * @throws AlepoCustomException the alepo custom exception
     */
    public void validateAffiliateBalance(DelegateContext ctx) throws PortalException, AlepoCustomException
    {
        double chargeAmount = GetterUtil.getDouble(ctx.getStringValue("chargeAmount"));
        Subscriber subscriber = null;
        String ispName = StringPool.BLANK;
        try
        {
            ispName = PropsUtil.get("ServiceProviderName");
        }
        catch (Exception e)
        {
            logger_.error(e.getMessage());
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED);
        }
        double currentBalance = 0d;
        try
        {
            String transferFrom = String.valueOf(ctx.getValue("transferFrom"));
            String transferTo = String.valueOf(ctx.getValue("transferTo"));
            Affiliates transferFromAffiliate = AffiliatesLocalServiceUtil.getAffiliates(transferFrom);
            Affiliates transferToAffiliate = AffiliatesLocalServiceUtil.getAffiliates(transferTo);
            boolean debitBalanceForPartnerType = debitBalanceForSourceAndDestPartnerType(transferFromAffiliate.getPartnerType(),
                    transferToAffiliate.getPartnerType());
            if (!transferTo.equalsIgnoreCase(ispName) && debitBalanceForPartnerType && chargeAmount > 0)
            {
                String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc",
                        "associateAffiliateWithPlan");
                boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
                if (isAssociateAffiliateWithPlan)
                {
                    subscriber = SubscriberLocalServiceUtil.getSubscriber(String.valueOf(ctx.getValue("subscriberId")));
                    currentBalance = subscriber.balanceWithMaxDebt();
                }
                else
                {
                    Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(String.valueOf(ctx.getValue("subscriberId")));
                    currentBalance = affiliate.balanceWithMaxDebt();
                }
                logger_.info("Affiliate current balance : " + currentBalance + " charge amount :+" + chargeAmount
                        + ", effective balance after deduction " + (currentBalance - chargeAmount));
                if (currentBalance < chargeAmount)
                {
                    // insufficient balance
                    throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_INSUFFICIENT_BALANCE,
                            String.valueOf(currentBalance), String.valueOf(chargeAmount));
                }
            }
        }
        catch (NoSuchSubscriberException e)
        {
            logger_.trace(e);
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_FETCH_SUBSCRIBER_DETAIL);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_TO_FETCH_SUBSCRIBER_DETAIL);
        }
    }


    /**
     * Returns the debit balance for partner type.
     * 
     * @param j
     * 
     * @param i
     * 
     * @return the debit balance for partner type
     * @throws SystemException the system exception
     * @throws AlepoCustomException the alepo custom exception
     */
    public static boolean debitBalanceForSourceAndDestPartnerType(int sourcePartnerType, int destPartnerType)
            throws SystemException, AlepoCustomException
    {
        Map<String, String> configuration = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "DebitBalanceForPartnerType");
        String debitBalanceForDestPartnerType = configuration.get(String.valueOf(sourcePartnerType));
        return debitBalanceForDestPartnerType != null
                ? Arrays.asList(debitBalanceForDestPartnerType.split(",")).stream().map(s -> Integer.parseInt(s))
                        .anyMatch(i -> (i == destPartnerType))
                : false;
    }


    /**
     * the method validateAffiliateAccountStatus checks affiliate account status if they
     * are allowed to transfer in that state
     * 
     * @param ctx
     * @throws AlepoCustomException
     * @throws SystemException
     * @throws PortalException
     */
    public void validateAffiliateAccountStatus(DelegateContext ctx) throws AlepoCustomException, SystemException, PortalException
    {
        Affiliates transferFrom = AffiliatesLocalServiceUtil.getAffiliates(String.valueOf(ctx.getValue("transferFrom", "")));
        Affiliates transferTo = AffiliatesLocalServiceUtil.getAffiliates(String.valueOf(ctx.getValue("transferTo", "")));
        validateAffiliateState(transferFrom, transferTo, ctx.getStringValue("configurationParams"), ctx.getOperationCode());
    }


    /**
     * This method checks affiliate account state is equal to configured allowed state.
     * 
     * @param ctx
     * @throws AlepoCustomException
     * @throws SystemException
     * @throws PortalException
     */
    public void validateIdentifierAffiliateAccountStatus(DelegateContext ctx) throws AlepoCustomException, SystemException, PortalException
    {
        Affiliates transferFromIdentifier = AffiliatesLocalServiceUtil.getAffiliatesByServiceIdentifier(String.valueOf(ctx.getValue("from")));
        if (null == transferFromIdentifier)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_FROM_AFFILIATE_MSISDN_NOT_FOUND,
                    String.valueOf(ctx.getValue("from")));
        }
        Affiliates transferToIdentifier = AffiliatesLocalServiceUtil.getAffiliatesByServiceIdentifier(String.valueOf(ctx.getValue("to")));
        if (null == transferToIdentifier)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), ResellerErrorCode.KEY_TO_AFFILIATE_MSISDN_NOT_FOUND,
                    String.valueOf(ctx.getValue("to")));
        }
        validateAffiliateState(transferFromIdentifier, transferToIdentifier, ctx.getStringValue("configurationParams"), ctx.getOperationCode());
    }


    /**
     * This method check the affiliate allowed state to transfer.
     * 
     * @param transferFrom
     * @param transferTo
     * @param affiliateAllowedStates
     * @param operationCode
     * @throws AlepoCustomException
     * @throws PortalException
     * @throws SystemException
     */
    private void validateAffiliateState(Affiliates transferFrom, Affiliates transferTo, String affiliateAllowedStates, String operationCode)
            throws AlepoCustomException, PortalException, SystemException
    {
        try
        {
            AffiliateAllowedStateUtil.checkAffiliateState(transferFrom, affiliateAllowedStates);
            AffiliateAllowedStateUtil.checkAffiliateState(transferTo, affiliateAllowedStates);
        }
        catch (AlepoRollBackException e)
        {
            String args[] = {AffiliateState.valueOf(transferFrom.getAccountStatus()).toString(),
                    AffiliateState.valueOf(transferTo.getAccountStatus()).toString()};
            throw new AlepoCustomException(operationCode, ResellerErrorCode.AFFILIATE_INVENTORY_TRANSFER_OPERATION_NOT_ALLOWED_IN_CURRENT_STATE,
                    args);
        }
    }


    public void lockInventories(DelegateContext ctx) throws AlepoCustomException
    {
        StringBuilder query = new StringBuilder(inventoryLockInsert);
        String inventories = ctx.getStringValue("inventoryIndex");
        for (String index : inventories.split(","))
        {
            query.append(StringPool.COMMA);
            query.append(StringPool.OPEN_PARENTHESIS);
            query.append(index);
            query.append(StringPool.CLOSE_PARENTHESIS);
        }
        String queryToexecute = query.toString().replaceFirst(",", "");
        logger_.debug("queryToexecute:" + queryToexecute);
        try
        {
            CustomQueryLocalServiceUtil.queryExecute(queryToexecute, null);
        }
        catch (SystemException e)
        {
            logger_.debug(e.getMessage());
            throw new AlepoCustomException("Requested inventories are in process of getting transferred");
        }
    }


    public void unLockInventories(DelegateContext ctx)
    {
        StringBuilder query = new StringBuilder(inventoryLockDelete);
        String inventories = ctx.getStringValue("inventoryIndex");
        query.append(inventories);
        query.append(StringPool.CLOSE_PARENTHESIS);
        String queryToexecute = query.toString();
        logger_.debug("queryToexecute:" + queryToexecute);
        try
        {
            CustomQueryLocalServiceUtil.queryExecute(queryToexecute, null);
        }
        catch (SystemException e)
        {
            logger_.debug(e.getMessage());
        }
    }
}
