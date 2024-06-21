/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.processor.password.PasswordHistoryManagementUtil;
import com.alepo.se.crm.subscriber.activity.processor.pin.PinHistoryManagementUtil;
import com.alepo.se.crm.subscriber.custom.impl.DeleteSubscriberSQLUtilImpl;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import org.osgi.service.component.annotations.Component;


/**
 * The Class DeleteSubscriberProcessor.
 */
@Component(service = RequestProcessorAbstract.class)
public class DeleteSubscriberProcessor extends RequestProcessorAbstract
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
            updateLicenseCount(subscriber);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            delegateResponse.setStatusKey(operation, e.getErrorKey());
        }
        catch (PortalException | SystemException e)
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


    private void updateLicenseCount(Subscriber subscriber)
    {
        DeleteSubscriberSQLUtilImpl deleteSubscriberObject = new DeleteSubscriberSQLUtilImpl();
        if (subscriber.getUserActive())
        {
            deleteSubscriberObject.execute(
                    "UPDATE LICENSEVALIDATIONUSERCOUNT SET userCount = userCount - 1, activeUserCount = activeUserCount - 1 WHERE LICENSEVALIDATIONINDEX = 1 AND userCount > 0 AND activeUserCount > 0");
        }
        else
        {
            deleteSubscriberObject
                    .execute("UPDATE LICENSEVALIDATIONUSERCOUNT SET userCount = userCount - 1 WHERE LICENSEVALIDATIONINDEX = 1 AND userCount > 0");
        }
    }
}