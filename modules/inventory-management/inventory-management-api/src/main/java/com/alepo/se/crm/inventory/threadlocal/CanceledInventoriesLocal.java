package com.alepo.se.crm.inventory.threadlocal;

import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.List;


public class CanceledInventoriesLocal
{

    private static final Log logger = LogFactoryUtil.getLog(CanceledInventoriesLocal.class);
    private List<InventoryRepository> _inventoryItems = new ArrayList<InventoryRepository>();
    private String _operationName = "";


    public List<InventoryRepository> getInventoryItems()
    {
        return _inventoryItems;
    }


    public void setInventoryItems(List<InventoryRepository> inventoryItems)
    {
        _inventoryItems = inventoryItems;
    }


    public List<InventoryRepository> addInventoryItem(InventoryRepository inventoryItem)
    {
        _inventoryItems.add(inventoryItem);
        return _inventoryItems;
    }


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


    public String getOperationName()
    {
        return _operationName;
    }


    public void setOperationName(String operationName)
    {
        _operationName = operationName;
    }
}
