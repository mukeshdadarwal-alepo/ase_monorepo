package com.alepo.se.crm.inventory.threadlocal;

import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.List;


/**
 * Provides a thread-local storage mechanism for tracking canceled inventories. This class
 * is designed to hold information about inventories that have been canceled during an
 * operation, along with the name of the operation, to facilitate rollback and auditing
 * processes.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class CanceledInventoriesThreadLocal
{

    private static Log logger = LogFactoryUtil.getLog(CanceledInventoriesThreadLocal.class);
    /**
     * ThreadLocal storage for holding the CanceledInventoriesLocal object. This allows
     * for storing canceled inventories and operation names on a per-thread basis,
     * ensuring thread safety and isolation of data during concurrent operations.
     *
     * @AIGeneratedComment.
     */
    private static ThreadLocal<CanceledInventoriesLocal> threadLocal = new ThreadLocal<CanceledInventoriesLocal>();


    /**
     * Gets the list of canceled inventories from the thread-local storage. This method is
     * used to retrieve the inventories that have been marked as canceled during the
     * current operation.
     *
     * @return The list of canceled inventories.
     *
     * @AIGeneratedComment.
     */
    public static List<InventoryRepository> getCanceledInventories()
    {
        return threadLocal.get().getInventoryItems();
    }


    /**
     * Retrieves the name of the current operation from the thread-local storage. This
     * name is used for tracking and logging purposes and corresponds to the operation
     * during which the inventories were canceled.
     *
     * @return The name of the current operation.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Sets the name of the current operation in the thread-local storage. This is used
     * for tracking and logging purposes to identify the operation during which the
     * inventories were canceled.
     *
     * @param operationName The name of the current operation.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Adds a new inventory item to the thread-local list of canceled inventories. This
     * method is used to track inventory items that have been canceled during the current
     * operation.
     *
     * @param canceledInventory The inventory item to add to the canceled list.
     * @return The updated list of canceled inventories with the newly added item.
     *
     * @AIGeneratedComment.
     */
    public static List<InventoryRepository> addInventoryItem(InventoryRepository canceledInventory)
    {
        if (threadLocal.get() == null)
        {
            threadLocal.set(new CanceledInventoriesLocal());
        }
        return threadLocal.get().addInventoryItem(canceledInventory);
    }


    /**
     * Removes an inventory item from the thread-local list of canceled inventories. This
     * method is typically called when an inventory item is successfully processed and
     * should no longer be considered canceled.
     *
     * @param inventoryRepository The inventory item to remove from the canceled list.
     * @return The updated list of canceled inventories after removal of the specified
     *         item.
     *
     * @AIGeneratedComment.
     */
    public static List<InventoryRepository> removeInventory(InventoryRepository inventoryRepository)
    {
        if (threadLocal.get() == null)
        {
            threadLocal.set(new CanceledInventoriesLocal());
        }
        return threadLocal.get().removeInventoryItem(inventoryRepository);
    }


    /**
     * Resets the thread-local storage of canceled inventories. This method should be
     * called after the completion of an operation to clear any stored data and prevent
     * memory leaks.
     *
     * @AIGeneratedComment.
     */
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
