package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.exception.NoSuchOperationsEventException;
import com.alepo.se.administrator.model.OperationsEvent;
import com.alepo.se.administrator.service.OperationsEventLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.history.SubscriberOperationsHistoryUtil;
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


/**
 * The BlockUnblockSubscriberProcessor class is responsible for processing block and
 * unblock requests for subscribers. It extends the RequestProcessorAbstract class to
 * leverage common request processing functionalities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class BlockUnblockSubscriberProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for BlockUnblockSubscriberProcessor. Initializes the processor for
     * handling block and unblock operations on subscribers.
     *
     * @throws Exception if there is an error during the initialization of the processor.
     *
     * @AIGeneratedComment.
     */
    public BlockUnblockSubscriberProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes a delegate request using the provided context. This method orchestrates
     * the block or unblock operation for a subscriber based on the context information.
     *
     * @param ctx The DelegateContext containing all necessary information for processing
     *            the request.
     * @return A DelegateResponse object with the outcome of the request processing.
     *
     * @AIGeneratedComment.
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
     * Processes child subscribers for a given operation. This method applies the
     * specified operation code to each child subscriber associated with the provided
     * subscriber object.
     *
     * @param operationCode The operation code to apply to child subscribers.
     * @param subscriber The parent subscriber whose child subscribers are to be
     *            processed.
     * @return A DelegateResponse object containing the results of the processing.
     * @throws SystemException if there is an error during the processing of child
     *             subscribers.
     *
     * @AIGeneratedComment.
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
            try
            {
                OperationsEvent operationsEvent = OperationsEventLocalServiceUtil.getOperationsEvent(operationCode);
                SubscriberOperationsHistoryUtil.writeOperationsHistory(operationCode, operationsEvent, mbrUserCtx);
            }
            catch (NoSuchOperationsEventException e)
            {
                response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
            }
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