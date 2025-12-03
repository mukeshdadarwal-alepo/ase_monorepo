package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;
import org.osgi.service.component.annotations.Component;


/**
 * The SetSubscriberTokens class is responsible for handling subscriber token setting
 * requests. It extends RequestProcessorAbstract to inherit the processing capabilities
 * and provides additional logic specific to subscriber token operations.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SetSubscriberTokens extends RequestProcessorAbstract
{

    /**
     * Constructor for SetSubscriberTokens which initializes the necessary components. It
     * may throw an AlepoCustomException if an error occurs during the initialization
     * process.
     *
     * @throws AlepoCustomException If initialization fails due to a custom error
     *             condition.
     *
     * @AIGeneratedComment.
     */
    public SetSubscriberTokens() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response. This method is responsible
     * for the core business logic associated with the request processing. It uses the
     * provided DelegateContext to access request data and to prepare the appropriate
     * response.
     *
     * @param ctx The context of the delegate request containing necessary data.
     * @return The response to the delegate request, encapsulating the result of the
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        // added for billing transaction commit issue..
        if (ctx.containsKey("skipSettingSubscriberTokens"))
        {
            logger_.info("Skip condition recieved, not updating tokens in operation.");
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
            return response;
        }
        try
        {
            Long subscriberIndex = GetterUtil.getLong(String.valueOf(ctx.getValue("subscriberIndex")), 0);
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(subscriberIndex);
            SubscriberLocalServiceUtil.setTokens(subscriber);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_SET_SUBSCRIBER_TOKENS);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAIL_SET_SUBSCRIBER_TOKENS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        return response;
    }
}
