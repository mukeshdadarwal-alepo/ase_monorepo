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
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.Arrays;
import java.util.Map;


/**
 * @author hussain.rana
 * @class InventoryTransferTask performs inventory transfer task parallelly corresponding
 *        to inventory repository submitted
 */
public class InventoryTransferTask implements Runnable
{

    String inventoryRepositoryIndex;
    private static InventoryTransferTaskData inventoryTransferTaskData;
    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());


    public InventoryTransferTask(String inventoryIndex)
    {
        this.inventoryRepositoryIndex = inventoryIndex;
    }


    @Override
    public void run()
    {
        try
        {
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
                /**
                 * Insert StockTransferItems entry
                 */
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
    }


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


    public static void setInventoryTransferDataMap()
    {
        DelegateContext ctx = inventoryTransferTaskData.getContext();
        inventoryTransferTaskData.setInventoryTransferDataMap((Map<Long, InventoryTransferData>) ctx.getValue("transferCharge"));
        inventoryTransferTaskData.setInventoryTypeIndexArray(Arrays.asList(ctx.getStringValue("inventoryTypeIndex").split(",", -1)));
        inventoryTransferTaskData.setDiscounts(ctx.getStringValue("discount").split(",", -1));
        inventoryTransferTaskData.setDiscountType(ctx.getStringValue("discountType").split(",", -1));
        inventoryTransferTaskData.setTaxTypeIndex(ctx.getStringValue("taxTypeIndex").split(",", -1));
    }


    public static void initializeData(String transferTo, long noteIndex, Map<String, String> statusMap, DelegateContext context)
    {
        inventoryTransferTaskData = new InventoryTransferTaskData();
        inventoryTransferTaskData.setTransferTo(transferTo);
        inventoryTransferTaskData.setNoteIndex(noteIndex);
        inventoryTransferTaskData.setStatusMap(statusMap);
        inventoryTransferTaskData.setContext(context);
    }


    public static InventoryTransferTaskData getinventoryTransferTaskData()
    {
        return inventoryTransferTaskData;
    }
}
