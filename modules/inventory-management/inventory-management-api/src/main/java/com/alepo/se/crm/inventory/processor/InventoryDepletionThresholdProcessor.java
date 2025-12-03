package com.alepo.se.crm.inventory.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.model.InventoryDepletionThreshold;
import com.alepo.se.crm.inventory.service.InventoryDepletionThresholdLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.GenericEntityProcessor;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.util.GetterUtil;
import org.osgi.service.component.annotations.Component;


/**
 * The InventoryDepletionThresholdProcessor class extends the functionality of
 * GenericEntityProcessor to specifically handle the processing of inventory depletion
 * thresholds. It is responsible for monitoring inventory levels and triggering alerts or
 * actions when certain thresholds are reached. This class may interact with inventory
 * management systems and is designed to be extended or customized for different business
 * requirements.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class InventoryDepletionThresholdProcessor extends GenericEntityProcessor
{

    /**
     * Constructs a new InventoryDepletionThresholdProcessor with the specified
     * configuration parameter. This constructor initializes the processor with the
     * necessary configuration to handle inventory depletion thresholds.
     * 
     * @param configurationParam A string representing the configuration parameter
     *            required to initialize the processor.
     * @throws AlepoCustomException If the configuration parameter is invalid or there is
     *             an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public InventoryDepletionThresholdProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Processes the creation of a new entity within the system. This method is called
     * when a new entity needs to be created and handled by the delegate. It takes a
     * context object containing the necessary information for processing the creation,
     * and the class type of the entity to be created.
     * 
     * @param ctx The DelegateContext containing information required for processing the
     *            entity creation.
     * @param entity The class type of the entity to be created.
     * @return A DelegateResponse object containing the outcome of the entity creation
     *         process.
     * @throws AlepoCustomException If any error occurs during the processing of the
     *             entity creation.
     *
     * @AIGeneratedComment.
     */
    public DelegateResponse processCreate(DelegateContext ctx, Class<?> entity) throws AlepoCustomException
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        InventoryDepletionThreshold inventoryDepletionThreshold = null;
        try
        {
            long affiliateIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("affiliateIndex")));
            String[] inventoryTypeIndices = ((String) ctx.getValue("inventoryTypeIndex")).split(",");
            String[] depletionAlertThresholds = ((String) ctx.getValue("depletionAlertThreshold")).split(",");
            for (int index = 0; index < inventoryTypeIndices.length; index++)
            {
                inventoryDepletionThreshold = InventoryDepletionThresholdLocalServiceUtil.getInventoryDepletionThreshold(affiliateIndex,
                        GetterUtil.getLong(inventoryTypeIndices[index]));
                if (inventoryDepletionThreshold != null)
                {
                    logger_.debug("update");
                    inventoryDepletionThreshold.setDepletionAlertThreshold(GetterUtil.getLong(depletionAlertThresholds[index]));
                    InventoryDepletionThresholdLocalServiceUtil.updateInventoryDepletionThreshold(inventoryDepletionThreshold);
                }
                else
                {
                    logger_.debug("add");
                    DelegateContext context = new DelegateContext();
                    context.setValue("ENTITY", ctx.getValue("ENTITY"));
                    context.setValue("generatePrimaryKey", ctx.getValue("generatePrimaryKey"));
                    context.setValue("depletionAlertThreshold", GetterUtil.getLong(depletionAlertThresholds[index]));
                    context.setValue("affiliateIndex", ctx.getValue("affiliateIndex"));
                    context.setValue("inventoryTypeIndex", GetterUtil.getLong(inventoryTypeIndices[index]));
                    addEntityData(context, entity, true);
                }
            }
            delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESS);
            return delegateResponse;
        }
        catch (Exception genericException)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), InventoryErrorKeys.KEY_PRINTMESSAGE, genericException,
                    genericException.getMessage());
        }
    }
}