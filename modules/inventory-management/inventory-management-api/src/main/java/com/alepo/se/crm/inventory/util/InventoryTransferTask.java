package com.alepo.se.crm.inventory.util;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.model.StockTransferItems;
import com.alepo.se.crm.inventory.processor.InventoryTransferData;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferItemsLocalServiceUtil;
import com.alepo.se.utils.pojo.LogWriterVO;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.Map;


/**
 * The InventoryTransferTask class represents a task that can be executed to transfer
 * inventory items.
 *
 * This class implements the Runnable interface, allowing it to be executed by a Thread or
 * ExecutorService. It encapsulates the logic for the transfer operation, including
 * validation, actual transfer, and notification upon completion.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class InventoryTransferTask implements Runnable
{

    String inventoryRepositoryIndex;
    private static InventoryTransferTaskData inventoryTransferTaskData;
    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    private long companyId;


    /**
     * Constructs an InventoryTransferTask with the specified inventory index. This task
     * is responsible for transferring inventory items from one location to another. The
     * inventoryIndex is used to identify the specific inventory to be transferred.
     *
     * @param inventoryIndex The unique identifier for the inventory to be transferred.
     *
     * @AIGeneratedComment.
     */
    public InventoryTransferTask(String inventoryIndex, long companyId)
    {
        this.inventoryRepositoryIndex = inventoryIndex;
        this.companyId = companyId;
    }


    /**
     * The main execution method for the inventory transfer task. It orchestrates the
     * entire process of transferring inventory from one state to another. This method is
     * expected to be run in a separate thread or as part of a scheduled task, handling
     * the necessary steps to complete the transfer.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void run()
    {
        try
        {
            CompanyThreadLocal.setCompanyId(this.companyId);
            long inventoryRepositoryIndex = GetterUtil.getLong(this.inventoryRepositoryIndex);
            InventoryRepository inventoryRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(inventoryRepositoryIndex);
            getInventoryStatus((long) inventoryRepository.getInventoryTypeIndex());
            if (inventoryRepository.getLocation().equalsIgnoreCase(inventoryTransferTaskData.getTransferTo()))
            {
                throw new AlepoCustomException(inventoryTransferTaskData.getContext().getOperationCode(),
                        InventoryErrorKeys.KEY_CAN_NOT_TRANSFER_TO_SAME_AFFILIATE);
            }
            if (inventoryRepository.getStatus() != 0 && inventoryRepository.getStatus() != 7)
            {
                logger_.debug("Inventory items are in use by the subscriber" + inventoryRepository.getInventoryItem());
                if (inventoryRepository.getStatus() == 1)
                {
                    writeErrorLog(inventoryTransferTaskData.getInventoryitemInUse(), inventoryTransferTaskData.getInventoryitemInUseErrorDetail()
                            + inventoryRepository.getUserIndex() + " , InventoryItem : " + inventoryRepository.getInventoryItem());
                }
                else
                {
                    writeErrorLog(inventoryTransferTaskData.getInventoryitemNotTransfer(),
                            inventoryTransferTaskData.getInventoryitemNotTransferErrorDetail()
                                    + inventoryTransferTaskData.getStatusMap().get(String.valueOf(inventoryRepository.getStatus()))
                                    + " , InventoryItem : " + inventoryRepository.getInventoryItem());
                }
                incrementFailedCount();
            }
            else
            {
                addInventoryRepositoryinMap(inventoryRepository);
                inventoryRepository.setStatus(inventoryTransferTaskData.getStatus());
                inventoryRepository.setLocation(inventoryTransferTaskData.getTransferTo());
                InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventoryRepository);
                StockTransferItems inventoryTransferItemsImpl = StockTransferItemsLocalServiceUtil
                        .createStockTransferItems(CounterLocalServiceUtil.increment(StockTransferItems.class.getName()));
                inventoryTransferItemsImpl.setItemIndex(inventoryRepositoryIndex);
                inventoryTransferItemsImpl.setNoteIndex(inventoryTransferTaskData.getNoteIndex());
                StockTransferItemsLocalServiceUtil.addStockTransferItems(inventoryTransferItemsImpl);
                incrementSuccessCount(inventoryRepository);
            }
        }
        catch (AlepoCustomException ex)
        {
            inventoryTransferTaskData.setThrowCustomException(true);
            inventoryTransferTaskData.setErrorMessageKey(ex.getErrorKey());
        }
        catch (PortalException | SystemException e)
        {
            logger_.info(e.getMessage());
            incrementFailedCount();
            writeErrorLog("Inventory item transfer failed for inventoryRepositoryIndex :", inventoryRepositoryIndex + "");
        }
        finally
        {
            this.companyId = 0;
            CompanyThreadLocal.setCompanyId(0L);
        }
    }


    /**
     * Retrieves the status of the inventory based on the given inventory type index. This
     * method queries the system to obtain the status information, which is essential for
     * validating the state of the inventory before a transfer. It throws specific
     * exceptions if any issues arise during the retrieval process.
     *
     * @param inventoryTypeIndex The index representing the specific type of inventory.
     * @return The status of the inventory.
     * @throws PortalException If there is a portal-level issue during status retrieval.
     * @throws SystemException If there is a system-level issue during status retrieval.
     * @throws AlepoCustomException If there is a custom exception defined by Alepo during
     *             status retrieval.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings("unused")
    private void getInventoryStatus(long inventoryTypeIndex) throws PortalException, SystemException, AlepoCustomException
    {
        if (!(boolean) inventoryTransferTaskData.getContext().getValue("validateAutoAccept"))
        {
            return;
        }
        InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(inventoryTypeIndex);
        inventoryTransferTaskData.getSuccessCountLock().lock();
        try
        {
            inventoryTransferTaskData.getAutoAcceptMap().put(String.valueOf(inventoryType.getIsAutoAccept()), 1);
            if (inventoryTransferTaskData.getAutoAcceptMap().size() > 1)
            {
                throw new AlepoCustomException(inventoryTransferTaskData.getContext().getOperationCode(),
                        InventoryErrorKeys.CANNOT_TRANSFER_INVENTORY_ITEMS_WITH_DIFFERENT_AUTOACCEPT_VALUE);
            }
            if (inventoryType.getIsAutoAccept())
            {
                inventoryTransferTaskData.setStatus(0);
            }
        }
        finally
        {
            inventoryTransferTaskData.getSuccessCountLock().unlock();
        }
    }


    /**
     * Adds the given InventoryRepository instance to the inventory transfer data map.
     * This method is used to store repository instances in a centralized map, making them
     * accessible during the inventory transfer process.
     *
     * @param inventoryRepository The InventoryRepository instance to add to the map.
     *
     * @AIGeneratedComment.
     */
    private void addInventoryRepositoryinMap(InventoryRepository inventoryRepository)
    {
        inventoryTransferTaskData.getInventoryRepositoryListLock().lock();
        try
        {
            inventoryTransferTaskData.getOld_InventoryRepositoryList().add((InventoryRepository) inventoryRepository.clone());
        }
        finally
        {
            inventoryTransferTaskData.getInventoryRepositoryListLock().unlock();
        }
    }


    /**
     * Increments the count of successful inventory transfer operations. This method
     * updates the count within the provided InventoryRepository, indicating a successful
     * transfer. It is used to track successful operations for reporting purposes.
     *
     * @param iRepository The InventoryRepository instance in which to increment the
     *            success count.
     *
     * @AIGeneratedComment.
     */
    private void incrementSuccessCount(InventoryRepository iRepository)
    {
        inventoryTransferTaskData.getSuccessCountLock().lock();
        try
        {
            long scount = inventoryTransferTaskData.getSuccessCount();
            inventoryTransferTaskData.setSuccessCount(++scount);
            if (!inventoryTransferTaskData.getContext().getStringValue("modeType").equals("waivecharge"))
            {
                populateInventoryTransferDataMap(iRepository);
            }
        }
        finally
        {
            inventoryTransferTaskData.getSuccessCountLock().unlock();
        }
    }


    /**
     * Increments the count of failed inventory transfer attempts. This method is used to
     * keep track of the number of unsuccessful transfer operations, which can be used for
     * reporting or retry logic.
     *
     * @AIGeneratedComment.
     */
    private void incrementFailedCount()
    {
        inventoryTransferTaskData.getFailedCountLock().lock();
        try
        {
            long fcount = inventoryTransferTaskData.getFailedCount();
            inventoryTransferTaskData.setFailedCount(++fcount);
        }
        finally
        {
            inventoryTransferTaskData.getFailedCountLock().unlock();
        }
    }


    /**
     * Writes an error log entry with the provided error message and the list of columns
     * involved. This method is used to log errors that occur during the inventory
     * transfer process, providing details about the error and where it occurred.
     *
     * @param errorMessage The message describing the error.
     * @param Columnlist A comma-separated list of column names involved in the error.
     *
     * @AIGeneratedComment.
     */
    private void writeErrorLog(String errorMessage, String Columnlist)
    {
        LogWriterVO logWriterVO = new LogWriterVO();
        logWriterVO.setErrorCode("999");
        logWriterVO.setErrorMessage(errorMessage);
        logWriterVO.setColumnList(Columnlist);
        inventoryTransferTaskData.getLogWriterLock().lock();
        try
        {
            inventoryTransferTaskData.getListLogWriterVO().add(logWriterVO);
        }
        finally
        {
            inventoryTransferTaskData.getLogWriterLock().unlock();
        }
    }


    /**
     * Populates the inventory transfer data map with data retrieved from the given
     * InventoryRepository. This method is used internally to convert repository data into
     * a format suitable for the inventory transfer process.
     *
     * @param iRepository The InventoryRepository instance from which to retrieve data.
     *
     * @AIGeneratedComment.
     */
    private void populateInventoryTransferDataMap(InventoryRepository iRepository)
    {
        Map<Long, InventoryTransferData> InventoryTransferDataMap = inventoryTransferTaskData.getInventoryTransferDataMap();
        DelegateContext context = inventoryTransferTaskData.getContext();
        int j;
        if (InventoryTransferDataMap.containsKey((long) iRepository.getInventoryTypeIndex()))
        {
            InventoryTransferData data = InventoryTransferDataMap.get((long) iRepository.getInventoryTypeIndex());
            data.count = data.count + 1;
            InventoryTransferDataMap.put((long) iRepository.getInventoryTypeIndex(), data);
        }
        else
        {
            j = inventoryTransferTaskData.getInventoryTypeIndexArray().indexOf(String.valueOf(iRepository.getInventoryTypeIndex()));
            if (j > -1)
            {
                InventoryTransferData data = new InventoryTransferData();
                data.cost = GetterUtil.getDouble(context.getStringValue(iRepository.getInventoryTypeIndex() + "_cost"), 0);
                data.discount = GetterUtil.getDouble(inventoryTransferTaskData.getDiscounts()[j], 0);
                data.discountType = GetterUtil.getInteger(inventoryTransferTaskData.getDiscountType()[j], 0);
                data.taxTypeIndex = GetterUtil.getInteger(inventoryTransferTaskData.getTaxTypeIndex()[j], 0);
                data.inventoryTypeIndex = GetterUtil.getInteger(inventoryTransferTaskData.getInventoryTypeIndexArray().get(j), 0);
                data.count = 1;
                InventoryTransferDataMap.put((long) iRepository.getInventoryTypeIndex(), data);
            }
        }
        inventoryTransferTaskData.setInventoryTransferDataMap(InventoryTransferDataMap);
    }


    /**
     * Sets the inventory transfer data map with the relevant data needed for the
     * inventory transfer process. This method is responsible for populating the map that
     * will be used throughout the inventory transfer steps. It is assumed to be called
     * after the necessary data has been initialized and is ready to be mapped.
     *
     * @AIGeneratedComment.
     */
    public static void setInventoryTransferDataMap()
    {
        DelegateContext ctx = inventoryTransferTaskData.getContext();
        inventoryTransferTaskData.setInventoryTransferDataMap((Map<Long, InventoryTransferData>) ctx.getValue("transferCharge"));
        inventoryTransferTaskData.setInventoryTypeIndexArray(Arrays.asList(ctx.getStringValue("inventoryTypeIndex").split(",", -1)));
        inventoryTransferTaskData.setDiscounts(ctx.getStringValue("discount").split(",", -1));
        inventoryTransferTaskData.setDiscountType(ctx.getStringValue("discountType").split(",", -1));
        inventoryTransferTaskData.setTaxTypeIndex(ctx.getStringValue("taxTypeIndex").split(",", -1));
    }


    /**
     * Initializes the data required for an inventory transfer operation. It sets up the
     * transfer destination, note index, status map, and the delegate context. This method
     * is typically called before performing inventory transfer tasks to ensure that all
     * necessary data is properly set up.
     *
     * @param transferTo The identifier of the transfer destination.
     * @param noteIndex The index of the note associated with the transfer.
     * @param statusMap A map containing status information.
     * @param context The delegate context for the operation.
     *
     * @AIGeneratedComment.
     */
    public static void initializeData(String transferTo, long noteIndex, Map<String, String> statusMap, DelegateContext context)
    {
        inventoryTransferTaskData = new InventoryTransferTaskData();
        inventoryTransferTaskData.setTransferTo(transferTo);
        inventoryTransferTaskData.setNoteIndex(noteIndex);
        inventoryTransferTaskData.setStatusMap(statusMap);
        inventoryTransferTaskData.setContext(context);
    }


    /**
     * Retrieves the current InventoryTransferTaskData instance, which contains the data
     * necessary for inventory transfer tasks. This static method provides a way to access
     * task data that is being used or manipulated across multiple parts of the
     * application.
     *
     * @return The current instance of InventoryTransferTaskData.
     *
     * @AIGeneratedComment.
     */
    public static InventoryTransferTaskData getinventoryTransferTaskData()
    {
        return inventoryTransferTaskData;
    }
}
