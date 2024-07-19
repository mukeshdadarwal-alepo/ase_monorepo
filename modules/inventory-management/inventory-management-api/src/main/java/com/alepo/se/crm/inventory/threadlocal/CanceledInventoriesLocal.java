package com.alepo.se.crm.inventory.threadlocal;

import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.List;


/**
 * Represents a local storage for managing canceled inventories. This class provides
 * methods to manipulate inventory items, such as adding, removing, and retrieving items,
 * as well as setting and getting the name of the operation performed on the inventories.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class CanceledInventoriesLocal
{

    private static final Log logger = LogFactoryUtil.getLog(CanceledInventoriesLocal.class);
    /**
     * Holds the list of inventory items. It is initialized to an empty ArrayList of
     * InventoryRepository objects. This list is manipulated through add and remove
     * operations.
     *
     * @AIGeneratedComment.
     */
    private List<InventoryRepository> _inventoryItems = new ArrayList<InventoryRepository>();
    private String _operationName = "";


    /**
     * Retrieves the current list of inventory items.
     *
     * @return The current list of inventory items.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryRepository> getInventoryItems()
    {
        return _inventoryItems;
    }


    /**
     * Sets the entire list of inventory items to the provided list. This method can be
     * used to initialize or replace the current inventory with a new list.
     *
     * @param inventoryItems The new list of inventory items to set.
     *
     * @AIGeneratedComment.
     */
    public void setInventoryItems(List<InventoryRepository> inventoryItems)
    {
        _inventoryItems = inventoryItems;
    }


    /**
     * Adds the specified inventory item to the inventory list and returns the updated
     * list. This method is typically used to add new inventory items or restock existing
     * ones.
     *
     * @param inventoryItem The inventory item to be added to the list.
     * @return The updated list of inventory items after addition.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryRepository> addInventoryItem(InventoryRepository inventoryItem)
    {
        _inventoryItems.add(inventoryItem);
        return _inventoryItems;
    }


    /**
     * Removes the specified inventory item from the inventory list and returns the
     * updated list. This method is typically called when an inventory item is canceled or
     * no longer available.
     *
     * @param inventoryItem The inventory item to be removed.
     * @return The updated list of inventory items after removal.
     *
     * @AIGeneratedComment.
     */
    public List<InventoryRepository> removeInventoryItem(InventoryRepository inventoryItem)
    {
        int index = 0;
        logger.debug("before removal inventoryList: " + _inventoryItems);
        for (InventoryRepository invRepo : _inventoryItems)
        {
            if (invRepo.getInventoryItem().equals(inventoryItem.getInventoryItem()))
            {
                logger.info("removing inventoryItem: " + inventoryItem.getInventoryItem() + " from index: " + index);
                _inventoryItems.remove(index);
                logger.debug("after removal inventoryList: " + _inventoryItems);
                return _inventoryItems;
            }
            index++;
        }
        return _inventoryItems;
    }


    /**
     * Retrieves the name of the operation that is set for inventory manipulation.
     *
     * @return The name of the current operation.
     *
     * @AIGeneratedComment.
     */
    public String getOperationName()
    {
        return _operationName;
    }


    /**
     * Sets the name of the operation to be performed on the inventory.
     *
     * @param operationName The name of the operation to be set.
     *
     * @AIGeneratedComment.
     */
    public void setOperationName(String operationName)
    {
        _operationName = operationName;
    }
}
