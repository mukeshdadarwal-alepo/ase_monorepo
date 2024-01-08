/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.InventoryErrorKeys;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.StringPool;


/**
 * 
 * This pipeline Processor will fetch Inventory details on the request of any parameter of
 * the requesting inventory.
 *
 *
 */
public class ReserveInventoryItemsProcessor extends RequestProcessor
{

    private static Log logger = LogFactoryUtil.getLog(ReserveInventoryItemsProcessor.class);


    /**
     * Instantiates a new InventoryRepositoryProcessor processor.
     * 
     * @throws Exception the exception
     */
    public ReserveInventoryItemsProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com
     * .alepo .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return reserveInventoryItem(ctx);
    }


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