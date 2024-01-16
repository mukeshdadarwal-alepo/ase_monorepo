/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


// TODO: Auto-generated Javadoc
/**
 * The class InventoryAllocationProcessor is used to allocate new Inventory to subscriber.
 */
@Component(service = RequestProcessorAbstract.class)
public class InventoryAllocationProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new processor.
     *
     * @throws AlepoCustomException the alepo custom exception
     */
    public InventoryAllocationProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        InventoryRepository inventory = (InventoryRepository) ctx.getValue("newInventory");
        try
        {
            if (subscriber != null && inventory != null)
            {
                inventory.setDateOfUse(ctx.getDateStamp());
                inventory.setUserIndex(subscriber.getSubscriberIndex());
                inventory.setStatus(1);
                InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventory);
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
            }
            else
            {
                response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_APPROVE_SUBSCRIBER);
            }
        }
        catch (Exception e)
        {
            logger_.error(e);
            response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAILED_APPROVE_SUBSCRIBER, e.getMessage());
        }
        return response;
    }
}
