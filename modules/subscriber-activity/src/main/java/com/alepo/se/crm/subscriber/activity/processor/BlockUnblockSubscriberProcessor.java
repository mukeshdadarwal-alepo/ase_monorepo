/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;


// TODO: Auto-generated Javadoc
/**
 * The class BlockUnblockSubscriberProcessor is used to block and/or unblock the
 * subscriber's account.
 */
@Component(service = RequestProcessorAbstract.class)
public class BlockUnblockSubscriberProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new block unblock subscriber processor.
     *
     * @throws Exception the exception
     */
    public BlockUnblockSubscriberProcessor() throws Exception
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        boolean isBlockSubscriber = ctx.getOperationCode().equalsIgnoreCase("BlockSubscriber");
        boolean isUnblockSubscriber = ctx.getOperationCode().equalsIgnoreCase("UnBlockSubscriber");
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        if (subscriber == null)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_MANDATORY_PARAMETER_MISSING, "subscriberIndex/subscriberId missing");
            return response;
        }
        try
        {
            if (isBlockSubscriber)
            {
                SubscriberLocalServiceUtil.blockSubscriber(subscriber, ctx.getDateStamp());
                processChildSubscribers(ctx.getOperationCode(), subscriber);
            }
            else if (isUnblockSubscriber)
            {
                SubscriberLocalServiceUtil.unblockSubscriber(subscriber);
                processChildSubscribers(ctx.getOperationCode(), subscriber);
            }
            ctx.setValue("newObject", subscriber);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        return response;
    }


    /**
     * Processes the child subscribers.
     *
     * @param operationCode the operation code
     * @param subscriber the subscriber
     * @return the delegate response
     * @throws SystemException the system exception
     */
    private DelegateResponse processChildSubscribers(String operationCode, Subscriber subscriber) throws SystemException
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operationCode, SubscriberActivityErrorKeys.KEY_SUCCESS);
        int successCount = 0, failedCount = 0;
        List<SubscriberDetail> childSubscribers = subscriber.fetchChildSubscribersDetails();
        for (SubscriberDetail childSubscriber : childSubscribers)
        {
            DelegateContext mbrUserCtx = new DelegateContext();
            mbrUserCtx.setOperationCode(operationCode);
            mbrUserCtx.setValue("subscriberIndex", childSubscriber.getUserIndex() + "");
            DelegateResponse mbrResponse = DelegateHandler.getInstance().process(mbrUserCtx);
            logger_.debug(" Child subscriber operation response " + mbrResponse.getStatusMessage());
            if (mbrResponse.getStatusCode() == 0)
            {
                successCount++;
            }
            else
            {
                failedCount++;
            }
        }
        if (childSubscribers.size() > 0)
        {
            String message = "Total number of child subscribers : " + childSubscribers.size() + ". Success count : " + successCount
                    + ". failed Count : " + failedCount;
            logger_.info(message);
            response.setStatusKey(operationCode, SubscriberActivityErrorKeys.KEY_SUCCESS, message);
        }
        return response;
    }
}