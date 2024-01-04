package com.alepo.se.crm.inventory.processor;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.InventoryType;
import com.alepo.product.ase.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.processor.base.GenericEntityProcessor;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


public class AddInventoryProcessor extends GenericEntityProcessor
{

    public AddInventoryProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    @Override
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        long inventoryTypeIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("inventoryTypeIndex", "0")));
        DelegateResponse response = DelegateResponse.createResponse();
        try
        {
            InventoryType inventoryType = InventoryTypeLocalServiceUtil.getInventoryType(inventoryTypeIndex);
            if (!ctx.containsKey("cost"))
            {  
                ctx.setValue("cost", inventoryType.getCost());
            }
            if (!ctx.containsKey("totalCapacity"))
            {
                ctx.setValue("totalCapacity", inventoryType.getTotalCapacity());
            }
            if (!ctx.containsKey("availableCapacity"))
            {
                ctx.setValue("availableCapacity", inventoryType.getTotalCapacity());
            }
            response = super.processCreate(ctx, entity);
        }
        catch (PortalException | SystemException e)
        {
            throw new AlepoCustomException(operation, InventoryErrorKeys.KEY_NO_INVENTORY_TYPE_EXIST);
        }
        return response;
    }
}
