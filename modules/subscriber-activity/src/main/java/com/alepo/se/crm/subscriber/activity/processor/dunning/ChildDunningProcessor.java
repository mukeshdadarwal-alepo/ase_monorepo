package com.alepo.se.crm.subscriber.activity.processor.dunning;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.utils.user.UserObjectThreadLocal;

import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import org.apache.log4j.MDC;


/**
 * The class DunningProcessor is used to handle DMS actions.
 * 
 * Actions are : setDunningStatus, removeDunning, resumeDunning, revokeDunning,
 * revokeSuspendDunning, activateSubscriptions, deactivateSubscriptions.
 * 
 * @author aditya.malpani
 *
 */
@Component(service = RequestProcessorAbstract.class)
public class ChildDunningProcessor extends RequestProcessorAbstract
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
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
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
                Thread thread = new ChildDunningThread(subscriber, ctx, transactionId, UserObjectThreadLocal.getObject());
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
