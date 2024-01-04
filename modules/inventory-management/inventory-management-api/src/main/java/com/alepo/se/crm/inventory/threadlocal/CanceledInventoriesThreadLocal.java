package com.alepo.se.crm.inventory.threadlocal;

import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;


public class CanceledInventoriesThreadLocal
{

    private static Log logger = LogFactoryUtil.getLog(CanceledInventoriesThreadLocal.class);
    private static ThreadLocal<CanceledInventoriesLocal> threadLocal = new ThreadLocal<CanceledInventoriesLocal>();


    public static List<InventoryRepository> getCanceledInventories()
    {
        return threadLocal.get().getInventoryItems();
    }


    public static String getOperationName()
    {
        if (threadLocal.get() == null)
        {
            threadLocal.set(new CanceledInventoriesLocal());
        }
        if (threadLocal.get().getOperationName() == null)
        {
            return "";
        }
        return threadLocal.get().getOperationName();
    }


    public static void setOperationName(String operationName)
    {
        logger.trace("setting operationName to: " + operationName);
        if (threadLocal.get() == null)
        {
            threadLocal.set(new CanceledInventoriesLocal());
        }
        logger.info("setting operationName to: " + operationName);
        threadLocal.get().setOperationName(operationName);
    }


    public static List<InventoryRepository> addInventoryItem(InventoryRepository canceledInventory)
    {
        if (threadLocal.get() == null)
        {
            threadLocal.set(new CanceledInventoriesLocal());
        }
        return threadLocal.get().addInventoryItem(canceledInventory);
    }


    public static List<InventoryRepository> removeInventory(InventoryRepository inventoryRepository)
    {
        if (threadLocal.get() == null)
        {
            threadLocal.set(new CanceledInventoriesLocal());
        }
        return threadLocal.get().removeInventoryItem(inventoryRepository);
    }
    
    public static void reset()
    {
        logger.trace("Resetting the Thread Local object");
        if (threadLocal.get() != null)
        {
            threadLocal.get().getInventoryItems().clear();
            threadLocal.get().setOperationName(null);
        }
    }
}
