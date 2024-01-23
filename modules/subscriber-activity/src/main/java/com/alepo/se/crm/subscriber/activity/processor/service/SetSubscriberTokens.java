/*
 * Alepo Copyright
 */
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


// TODO: Auto-generated Javadoc
/**
 * The class SetSubscriberTokens allows to create a new set of tokens for the subscriber.
 */
@Component(service = RequestProcessorAbstract.class)
public class SetSubscriberTokens extends RequestProcessorAbstract
{

    /**
     * Instantiates a new set of subscriber tokens.
     * 
     * @throws AlepoCustomException the alepo custom exception
     */
    public SetSubscriberTokens() throws AlepoCustomException
    {
        super(null, false);
        // TODO Auto-generated constructor stub
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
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
