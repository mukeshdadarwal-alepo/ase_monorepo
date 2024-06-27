package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * Handles the processing of requests to release reserved inventory items.
 *
 * This class extends RequestProcessorAbstract to provide specific logic for releasing
 * items that have been previously reserved in the inventory system. It is responsible for
 * ensuring that the release process is carried out correctly and any necessary updates to
 * the inventory are made.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ReleaseReservedInventoryItemsProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(ReleaseReservedInventoryItemsProcessor.class);


    /**
     * Constructs a new ReleaseReservedInventoryItemsProcessor.
     *
     * Initializes the processor for handling the release of reserved inventory items.
     * This constructor may throw an exception if initialization fails.
     *
     * @throws Exception if there is an error during the processor initialization.
     *
     * @AIGeneratedComment.
     */
    public ReleaseReservedInventoryItemsProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes the request to manage the release of reserved inventory items.
     *
     * This method orchestrates the steps required to release inventory items that were
     * previously reserved. It is typically called by the framework when a release request
     * is received.
     *
     * @param ctx The context of the request, including any necessary parameters or
     *            attributes.
     * @return A DelegateResponse object with the result of the process.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return releaseReservedInventoryItem(ctx);
    }


    /**
     * Releases the reserved inventory item based on the provided context.
     *
     * @param ctx The context containing necessary information to release the reserved
     *            inventory item.
     * @return A DelegateResponse object representing the outcome of the release
     *         operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse releaseReservedInventoryItem(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            String parameters = GetterUtil.getString((String) ctx.getValue("parameters"), "");
            String[] inventoryItems = parameters.split(";");
            for (String inventoryItem : inventoryItems)
            {
                inventoryItem = inventoryItem.split("=")[1];
                InventoryRepositoryLocalServiceUtil.releaseReservedInventory(subscriber.getSubscriberIndex(), inventoryItem);
            }
            delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESS);
        }
        catch (ArrayIndexOutOfBoundsException e)
        {
            logger.error(e.getMessage());
            delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_INVALID_DATA_RECEIVED);
        }
        catch (SystemException | AlepoRollBackException e)
        {
            logger.error(e.getMessage());
            delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_INVENTORY_NOT_AVAILABLE);
        }
        return delegateResponse;
    }
}