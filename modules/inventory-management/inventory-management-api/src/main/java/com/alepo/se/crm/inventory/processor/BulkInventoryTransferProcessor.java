package com.alepo.se.crm.inventory.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.StockTransferItems;
import com.alepo.se.crm.inventory.model.StockTransferNotes;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferItemsLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferNotesLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.utils.pojo.LogWriterVO;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.osgi.service.component.annotations.Component;


/**
 * The BulkInventoryTransferProcessor class is responsible for handling bulk inventory
 * transfer requests. It extends the RequestProcessor class, inheriting its request
 * handling capabilities, and provides specialized methods for processing large-scale
 * inventory transfers between locations or affiliates.
 *
 * @AIGeneratedComment.
 */
@Component(service = RequestProcessorAbstract.class)
public class BulkInventoryTransferProcessor extends RequestProcessor
{

    /**
     * A map to keep track of various status codes and their corresponding status
     * messages. This allows for a centralized management of status descriptions that can
     * be used throughout the processor.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> StockTransferTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "StockTransferType");
    private Map<String, String> statusMap = new HashMap<String, String>();
    @SuppressWarnings("unchecked")
    private List<String>[] dataItemArray = (List<String>[]) new List<?>[5];
    /**
     * A map to hold the index of columns by their names for quick lookup. This is
     * particularly useful when dealing with database operations where columns are
     * referred to by name.
     *
     * @AIGeneratedComment.
     */
    private String[] columns = new String[5];
    /**
     * A map to store and quickly access affiliate names associated with their respective
     * identifiers. This is utilized to maintain a reference between the affiliate's
     * identifier and its human-readable name.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Integer> columnNameIndex = new HashMap<String, Integer>();
    private Map<String, String> affiliateNameMap = new HashMap<String, String>();
    List<Affiliates> affiliateList = AffiliatesLocalServiceUtil.getAffiliateses(0, AffiliatesLocalServiceUtil.getAffiliatesesCount());


    /**
     * Constructor for the BulkInventoryTransferProcessor. It initializes the processor
     * and sets up necessary configurations. Exception handling is included to manage any
     * issues that arise during initialization.
     *
     * @throws Exception If an error occurs during the processor's initialization.
     *
     * @AIGeneratedComment.
     */
    public BulkInventoryTransferProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request for bulk inventory transfer. This method serves as
     * an entry point for handling the transfer request, initiating the validation and
     * transfer process, and returning the appropriate response.
     *
     * @param ctx The delegate context that encapsulates the request and environment data.
     * @return A DelegateResponse object that contains the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return transferBulkInventory(ctx);
    }


    /**
     * Parses the provided buffered reader input as a template for generating stock
     * transfer records. This method is responsible for reading and interpreting the
     * template structure, which is used for formatting the transfer records.
     *
     * @param br The BufferedReader that reads from the template source.
     *
     * @AIGeneratedComment.
     */
    private void templateParser(BufferedReader br)
    {
        String line = "";
        boolean first = true;
        int index = 0;
        int dataIndex = 0;
        for (int i = 0; i < 5; i++)
        {
            dataItemArray[i] = null;
            dataItemArray[i] = new ArrayList<>();
        }
        columnNameIndex = null;
        columnNameIndex = new HashMap<String, Integer>();
        try
        {
            while ((line = br.readLine()) != null)
            {
                if (first)
                {
                    columns = line.split("\\|", -1);
                    if (columns.length > 1)
                    {
                        first = false;
                        for (String str : columns)
                        {
                            if (!(str.isEmpty()))
                            {
                                columnNameIndex.put(str.replace("@", "").trim(), index);
                                index++;
                            }
                        }
                        logger_.debug("Import Header [" + columnNameIndex.toString() + "]");
                    }
                }
                else
                {
                    String[] dataArray = line.split("\\|", -1);
                    logger_.debug("Data Array" + line);
                    try
                    {
                        if (dataArray.length > 1)
                        {
                            dataIndex = 0;
                            for (String str : dataArray)
                            {
                                if (!(str.isEmpty()))
                                {
                                    dataItemArray[dataIndex].add(str.trim());
                                    dataIndex++;
                                }
                            }
                        }
                    }
                    catch (Exception e)
                    {
                    }
                }
            }
            br.close();
        }
        catch (IOException e)
        {
            logger_.error(e);
        }
    }


    /**
     * Processes the bulk inventory transfer request within the given delegate context.
     * This method orchestrates the entire transfer operation by invoking various helper
     * methods, ensuring the transfer complies with business rules, and preparing the
     * response.
     *
     * @param ctx The delegate context that contains information and state for the current
     *            request.
     * @return A DelegateResponse object encapsulating the result of the bulk transfer
     *         operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse transferBulkInventory(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            String logFilePath = "";
            boolean transferTypeCheck = true;
            int methodCode = 0;
            Object[] inventoryItemArray = null;
            Object[] inventoryserialNumberArray = null;
            for (Iterator<Affiliates> iterator = affiliateList.iterator(); iterator.hasNext();)
            {
                Affiliates affiliates = iterator.next();
                affiliateNameMap.put(affiliates.getAffiliateName(), "value");
            }
            affiliateNameMap.put(PropsUtil.get("ServiceProviderName"), "value");
            Map<String, Object> KeyparamMap = ctx.getKeyparamMap();
            BufferedReader br = (BufferedReader) KeyparamMap.get("BufferedReader");
            templateParser(br);
            br = null;
            Object[] inventoryArray = null;
            Map<String, String[]> parameterMap = ctx.getHTTPParameterMap();
            String transferFrom = dataItemArray[columnNameIndex.get("transferFrom")].get(0);
            String transferTo = dataItemArray[columnNameIndex.get("transferTo")].get(0);
            String transferType = dataItemArray[columnNameIndex.get("transferType")].get(0);
            Set<Entry<String, String>> transferTypeSet = StockTransferTypeMap.entrySet();
            for (Entry<String, String> entry : transferTypeSet)
            {
                if (transferType.equals(entry.getValue()))
                {
                    transferType = entry.getKey();
                    transferTypeCheck = false;
                    break;
                }
            }
            String affiliatecheck = affiliateNameMap.get(transferTo);
            if (affiliatecheck.isEmpty() || transferTypeCheck)
            {
                throw new SystemException("Invalid affiliate OR transferType");
            }
            String issuedBy = String.valueOf(parameterMap.get("issuedBy")[0]);
            String comment = String.valueOf(parameterMap.get("comment")[0]);
            if (columnNameIndex.get("inventoryItem") != null)
            {
                inventoryItemArray = dataItemArray[columnNameIndex.get("inventoryItem")].toArray();
                inventoryArray = inventoryItemArray;
            }
            else if (columnNameIndex.get("serialNumber") != null)
            {
                methodCode = 1;
                inventoryserialNumberArray = dataItemArray[columnNameIndex.get("serialNumber")].toArray();
                inventoryArray = inventoryserialNumberArray;
            }
            KeyparamMap.clear();
            logger_.debug(" transferFrom check:" + transferFrom + "\n transferTo :" + transferTo + "\n issuedBy :" + issuedBy + "\n comment :"
                    + comment + "\n inventoryItemArray " + Arrays.toString(inventoryItemArray) + "\n inventoryserialNumberArray: "
                    + Arrays.toString(inventoryserialNumberArray) + "\n inventoryArray: " + Arrays.toString(inventoryArray) + "\n methodCode: "
                    + methodCode);
            long noteIndex = CounterLocalServiceUtil.increment(StockTransferNotes.class.getName());
            statusMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "InventoryStatus");
            /**
             * First Insert the stock transfer Items , If all inserted successfully then
             * insert stock note.
             */
            long successCount = insertStockTransferItems(transferTo, noteIndex, inventoryArray, ctx, methodCode);
            /**
             * Inserting StockTransferNotes entry after all items are transfered.
             */
            if (ctx.containsKey("logFilePath"))
            {
                logFilePath = GetterUtil.getString(String.valueOf(ctx.getValue("logFilePath")));
                response.setValue("logFilePath", logFilePath);
            }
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
                StockTransferNotesLocalServiceUtil.addStockTransferNotes(transferNote);
                response.setValue("noteIndex", noteIndex);
                response.setValue("successCount", successCount);
                response.setStatusKey(operation, InventoryErrorKeys.KEY_SUCCESSFULLY_TRANSFERED, Long.toString(noteIndex));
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
        catch (AlepoCustomException ex)
        {
            logger_.error(ex.getMessage());
            response.setStatus(ex);
        }
        catch (SystemException e)
        {
            logger_.error(e.getMessage());
            response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY, "ALL");
        }
        catch (PortalException e)
        {
            logger_.error(e);
        }
        catch (Exception e)
        {
            logger_.warn("Error occurred in transferring inventory in bulk: " + e.getMessage());
        }
        return response;
    }


    /**
     * Inserts stock transfer items into the system based on the provided transferTo
     * location, noteIndex, and inventory details. This method handles the database
     * interactions required to record the details of stock items being transferred. It
     * assigns the transfer to a specific note index and uses the given method code for
     * processing logic.
     *
     * @param transferTo The destination location where the stock is being transferred to.
     * @param noteIndex The index of the note associated with this stock transfer.
     * @param inventoryArray An array of inventory items to be transferred.
     * @param context The delegate context for the current operation.
     * @param methodCode An integer code representing the method of transfer.
     * @return The generated identifier for the stock transfer record.
     *
     * @AIGeneratedComment.
     */
    private long insertStockTransferItems(String transferTo, long noteIndex, Object[] inventoryArray, DelegateContext context, int methodCode)
            throws AlepoCustomException, PortalException
    {
        long successCount = 0, failedCount = 0;
        try
        {
            List<LogWriterVO> listLogWriterVO = new ArrayList<LogWriterVO>();
            for (Object inventoryItem : inventoryArray)
            {
                logger_.debug("inventoryItem is :" + inventoryItem);
                /**
                 * Update Location of the inventory
                 */
                InventoryRepository inventoryRepository = null;
                if (methodCode == 0)
                {
                    inventoryRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(inventoryItem + "");
                }
                else if (methodCode == 1)
                {
                    inventoryRepository = InventoryRepositoryLocalServiceUtil.getInventoryBySerialNumber(inventoryItem + "");
                }
                if (inventoryRepository.getLocation().equalsIgnoreCase(transferTo))
                {
                    throw new AlepoCustomException(operation, InventoryErrorKeys.KEY_CAN_NOT_TRANSFER_TO_SAME_AFFILIATE);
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
                    inventoryRepository.setStatus(5);
                    inventoryRepository.setLocation(transferTo);
                    InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventoryRepository);
                    /**
                     * Insert StockTransferItems entry
                     */
                    StockTransferItems inventoryTransferItemsImpl = StockTransferItemsLocalServiceUtil
                            .createStockTransferItems(CounterLocalServiceUtil.increment(StockTransferItems.class.getName()));
                    inventoryTransferItemsImpl.setItemIndex(inventoryRepository.getInventoryRepositoryIndex());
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
            context.setValue("successCount", successCount);
            context.setValue("failedCount", failedCount);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(operation, InventoryErrorKeys.KEY_FAILED_TO_INSERT_TRANSFER_ITEMS, e);
        }
        return successCount;
    }
}