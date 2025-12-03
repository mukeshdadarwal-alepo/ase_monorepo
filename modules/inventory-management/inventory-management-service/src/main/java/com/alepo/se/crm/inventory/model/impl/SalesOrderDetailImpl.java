package com.alepo.se.crm.inventory.model.impl;

import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * The SalesOrderDetailImpl class is an implementation of the SalesOrderDetail interface,
 * providing detailed information about sales orders.
 *
 * This class extends SalesOrderDetailBaseImpl and is designed to hold detailed data and
 * business logic for individual sales order records. It may include additional fields and
 * methods specific to the sales order's context.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class SalesOrderDetailImpl extends SalesOrderDetailBaseImpl
{

    /**
     * Constructor for SalesOrderDetailImpl, initializes a new instance of the sales order
     * detail implementation. This constructor is responsible for setting up the sales
     * order detail object with default values.
     *
     * @AIGeneratedComment.
     */
    public SalesOrderDetailImpl()
    {
    }


    /**
     * Retrieves the name of the inventory type for the current inventory item. This
     * method fetches the descriptive name of the inventory type, which can be used for
     * display purposes.
     *
     * @return The name of the inventory type as a String.
     *
     * @AIGeneratedComment.
     */
    public String getInventoryTypeName()
    {
        try
        {
            InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(this.getInventoryTypeIndex());
            return inventoryType.getInventoryTypeName();
        }
        catch (PortalException | SystemException e)
        {
            return StringPool.BLANK;
        }
    }
}
