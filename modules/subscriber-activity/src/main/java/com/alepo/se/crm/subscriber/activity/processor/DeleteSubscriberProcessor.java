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
 * Handles the deletion of subscribers from the system.
 *
 * DeleteSubscriberProcessor extends the RequestProcessorAbstract class to specifically
 * handle the logic associated with deleting subscriber records. This includes verifying
 * permissions, checking for dependencies, and orchestrating the cleanup of related data.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class DeleteSubscriberProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for DeleteSubscriberProcessor which handles initialization.
     *
     * This constructor is responsible for setting up the DeleteSubscriberProcessor. It
     * may throw an Exception if any issues occur during the initialization process, such
     * as missing configuration or inability to access necessary resources.
     *
     * @throws Exception if initialization fails.
     *
     * @AIGeneratedComment.
     */
    public DeleteSubscriberProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes a delegate request and returns a response.
     *
     * This method takes in a context object containing request data and uses it to
     * perform the necessary processing. The result of the processing is encapsulated in a
     * DelegateResponse object which is returned to the caller.
     *
     * @param ctx The context of the delegate request containing necessary data.
     * @return A DelegateResponse object containing the outcome of the request processing.
     *
     * @AIGeneratedComment.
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


    /**
     * Updates the license count for a given subscriber.
     *
     * This method is used internally to adjust the number of licenses in use after a
     * subscriber's service has been modified. It ensures that license usage is kept in
     * sync with the current state of the subscriber's services.
     *
     * @param subscriber The subscriber whose license count needs updating.
     *
     * @AIGeneratedComment.
     */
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