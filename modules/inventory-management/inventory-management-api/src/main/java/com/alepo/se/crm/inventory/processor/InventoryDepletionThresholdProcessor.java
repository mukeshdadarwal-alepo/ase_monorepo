/*
 * Alepo Copyright
 */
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

// TODO: Auto-generated Javadoc
/**
 * * The class InventoryDepletionThresholdProcessor instantiate a new
 * InventoryDepletionThreshold Processor and adds/updates the
 * InventoryDepletionThresholdProcessor.
 *
 */

@Component(service = RequestProcessorAbstract.class)
public class InventoryDepletionThresholdProcessor extends GenericEntityProcessor
{

    /**
     * Instantiates a new InventoryDepletionThreshold Processor.
     *
     * @param configurationParam the configuration param
     * @throws AlepoCustomException the alepo custom exception
     */
    public InventoryDepletionThresholdProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam);
    }


    /**
     * Add or update InventoryDepletion ThresholdProcessor.
     *
     * @param ctx the ctx
     * @param entity the entity
     * @return delegateResponse
     * @throws AlepoCustomException the alepo custom exception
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