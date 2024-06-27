package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * Handles the processing of inventory item reservation requests. This class extends
 * RequestProcessorAbstract to inherit common processing capabilities and provides
 * additional logic specific to inventory reservation.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ReserveInventoryItemsProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(ReserveInventoryItemsProcessor.class);


    /**
     * Constructor for ReserveInventoryItemsProcessor. Initializes the processor and sets
     * up any necessary configuration or state.
     *
     * @throws Exception If there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public ReserveInventoryItemsProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the incoming request for inventory reservation. This method serves as an
     * entry point for the reservation workflow, delegating to specific methods like
     * reserveInventoryItem.
     *
     * @param ctx The DelegateContext object encapsulating request data and other
     *            contextual information.
     * @return A DelegateResponse object representing the result of the processing,
     *         including success or failure details.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return reserveInventoryItem(ctx);
    }


    /**
     * Reserves an inventory item based on the context provided. This method is called
     * internally to handle the specifics of inventory reservation within the processing
     * workflow.
     *
     * @param ctx The context containing necessary information for reserving the inventory
     *            item.
     * @return A DelegateResponse object containing the outcome of the reservation
     *         attempt.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse reserveInventoryItem(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        String inventoryItemEx = StringPool.BLANK;
        try
        {
            String parameters = GetterUtil.getString((String) ctx.getValue("parameters"), "");
            String[] inventoryItems = parameters.split(";");
            for (String inventoryItem : inventoryItems)
            {
                inventoryItem = inventoryItem.split("=")[1];
                inventoryItemEx = inventoryItem;
                InventoryRepositoryLocalServiceUtil.reserveInventory(subscriber.getSubscriberIndex(), inventoryItem);
            }
            delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESS);
        }
        catch (ArrayIndexOutOfBoundsException e)
        {
            logger.error(e.getMessage());
            delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_INVALID_DATA_RECEIVED);
        }
        catch (PortalException | SystemException | AlepoRollBackException e)
        {
            logger.error(e.getMessage());
            delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_INVENTORY_NOT_AVAILABLE, inventoryItemEx);
        }
        return delegateResponse;
    }
}