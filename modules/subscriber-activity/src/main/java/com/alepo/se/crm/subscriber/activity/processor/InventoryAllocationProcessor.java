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


/**
 * The InventoryAllocationProcessor class is responsible for processing inventory
 * allocation requests. It extends RequestProcessorAbstract to inherit the request
 * processing framework and provides implementation for inventory-specific allocation
 * logic.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class InventoryAllocationProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for InventoryAllocationProcessor which initializes the processor. It
     * may throw an AlepoCustomException if an initialization error occurs.
     *
     * @throws AlepoCustomException If there is an error during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public InventoryAllocationProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and generates a response based on the current
     * delegate context. This method is protected and intended to be overridden by
     * subclasses to provide specific processing logic.
     *
     * @param ctx The delegate context containing request information.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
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
