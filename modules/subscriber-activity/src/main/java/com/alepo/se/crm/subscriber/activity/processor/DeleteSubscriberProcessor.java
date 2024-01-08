/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.ase.utils.PipelineOperationsConstants;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.porcessor.pin.PinHistoryManagementUtil;
import com.alepo.se.crm.subscriber.activity.processor.password.PasswordHistoryManagementUtil;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.security.auth.UserThreadObject;
import com.alepo.product.ase.service.ActionLogLocalServiceUtil;
import com.liferay.portal.security.auth.UserObjectThreadLocal;


// TODO: Auto-generated Javadoc
/**
 * The Class DeleteSubscriberProcessor.
 */
public class DeleteSubscriberProcessor extends RequestProcessor
{

    /**
     * Instantiates a new delete subscriber processor.
     * 
     * @throws Exception the exception
     */
    public DeleteSubscriberProcessor() throws Exception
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
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_SUCCESS);
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            if (ctx.getOperationCode().equalsIgnoreCase("addSubscriber"))
            {
                SubscriberLocalServiceUtil.deleteAlepoUsers(subscriber.getSubscriberIndex(), true);
            }
            else
            {
            	if (PipelineOperationsConstants.DELETESUBSCRIBER.equals(ctx.getOperationCode()))
            	{
            		subscriber.validateAndDecreaseReferralCount();
            	}
            	UserThreadObject userThreadObject = UserObjectThreadLocal.getObject();
                SubscriberLocalServiceUtil.deleteAlepoUsers(subscriber.getSubscriberIndex(), false);
                ActionLogLocalServiceUtil.addActionLog(userThreadObject.getUser().getScreenName(), 3, (Object) subscriber);
            }
			PasswordHistoryManagementUtil.deleteSubscriberPasswordHistory(subscriber.getSubscriberIndex());
			PinHistoryManagementUtil.deleteSubscriberPINHistory(subscriber.getSubscriberIndex());
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            delegateResponse.setStatusKey(operation, e.getErrorKey());
        }
        catch (PortalException e)
        {
            logger_.error(e);
            delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAIELD_TO_DELETE_SUBSCRIBER);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            delegateResponse.setStatusKey(ctx.getOperationCode(), SubscriberActivityErrorKeys.KEY_FAIELD_TO_DELETE_SUBSCRIBER);
        }
        catch (Exception e)
        {
            logger_.error(e);
            delegateResponse.setStatusKey(operation, ((AlepoRollBackException) e).getErrorKey());
        }
        return delegateResponse;
    }
}