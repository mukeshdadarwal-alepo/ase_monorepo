package com.alepo.se.crm.inventory.model.impl;

import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * Represents the implementation class for dispatch order detail. This class extends
 * DispatchOrderDetailBaseImpl to provide concrete implementation specific to dispatch
 * order processing, handling operations such as assignment, status updates, and detail
 * management.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class DispatchOrderDetailImpl extends DispatchOrderDetailBaseImpl
{

    /**
     * Constructor for DispatchOrderDetailImpl that initializes a new instance of dispatch
     * order detail. This constructor is typically used to create a new detail record
     * associated with a dispatch order.
     *
     * @AIGeneratedComment.
     */
    public DispatchOrderDetailImpl()
    {
    }


    /**
     * Retrieves the name of the inventory type associated with this dispatch order. The
     * inventory type name is typically used for display purposes and categorization.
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
