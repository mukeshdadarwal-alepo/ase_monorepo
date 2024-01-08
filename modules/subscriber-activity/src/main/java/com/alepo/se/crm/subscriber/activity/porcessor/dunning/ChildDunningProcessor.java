package com.alepo.se.crm.subscriber.activity.porcessor.dunning;

import org.apache.log4j.MDC;

import static com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * The class DunningProcessor is used to handle DMS actions.
 * 
 * Actions are : setDunningStatus, removeDunning, resumeDunning, revokeDunning,
 * revokeSuspendDunning, activateSubscriptions, deactivateSubscriptions.
 * 
 * @author aditya.malpani
 *
 */
public class ChildDunningProcessor extends RequestProcessor
{

    private static Log logger = LogFactoryUtil.getLog(ChildDunningProcessor.class);

    public ChildDunningProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        startProcessingChilds(ctx);
        response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
        return response;
    }


    private void startProcessingChilds(DelegateContext ctx)
    {
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        String transactionId = MDC.get("RequestId") == null ? "" : MDC.get("RequestId").toString();
        try
        {
            if (subscriber.isParentSubscriber())
            {
                Thread thread = new ChildDunningThread(subscriber, ctx, transactionId);
                thread.start();
                logger.info("Child dunning processing started!");
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.error("Failed to get parent status of subscriber!");
        }
    }
}
