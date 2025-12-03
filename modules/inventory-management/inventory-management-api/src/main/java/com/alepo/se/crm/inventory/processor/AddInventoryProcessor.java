package com.alepo.se.crm.inventory.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import org.osgi.service.component.annotations.Component;


/**
 * Represents a processor dedicated to handling the addition of new inventory items. The
 * AddInventoryProcessor extends the GenericEntityProcessor, indicating that it provides
 * specialized behavior for processing inventory-related entities within the system. It is
 * responsible for validating, persisting, and managing inventory data.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AddInventoryProcessor extends GenericEntityProcessor
{

    /**
     * Constructs a new AddInventoryProcessor with the specified configuration parameter.
     * This constructor initializes the processor with necessary configuration to handle
     * inventory addition tasks. It may throw an exception if the configuration is invalid
     * or if any issues arise during the initialization process.
     *
     * @param configurationParam A string containing configuration data needed for the
     *            processor.
     * @throws AlepoCustomException If an error occurs during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public AddInventoryProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Processes the creation of a new entity within the system. This method is called
     * when a new record needs to be added to the database. It uses the provided
     * DelegateContext to access necessary resources and services, ensuring the entity is
     * created according to system rules and workflows.
     *
     * @param ctx The context carrying the necessary information for processing the entity
     *            creation.
     * @param entity The class of the entity that is to be created.
     * @return A DelegateResponse object containing the result of the entity creation
     *         process.
     * @throws AlepoCustomException If an error occurs during the entity creation process.
     *
     * @AIGeneratedComment.
     */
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