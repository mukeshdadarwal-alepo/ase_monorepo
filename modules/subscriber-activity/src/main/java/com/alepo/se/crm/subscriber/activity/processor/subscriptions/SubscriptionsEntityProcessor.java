package com.alepo.se.crm.subscriber.activity.processor.subscriptions;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.model.Subscriptions;
import com.alepo.se.crm.rc.service.SubscriptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import org.osgi.service.component.annotations.Component;


/**
 * This class is responsible for processing subscription-related requests. It extends
 * RequestProcessorAbstract to inherit the base processing capabilities.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SubscriptionsEntityProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for SubscriptionsEntityProcessor which initializes the processor. It
     * may throw an AlepoCustomException if an error occurs during initialization.
     *
     * @throws AlepoCustomException if initialization fails.
     *
     * @AIGeneratedComment.
     */
    public SubscriptionsEntityProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a delegate request by invoking the appropriate method based on the
     * context.
     *
     * @param ctx The delegate context containing the request details.
     * @return A response object encapsulating the outcome of the request processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return addOrUpdate(ctx);
    }


    /**
     * Handles the addition or updating of a delegate context within the system.
     *
     * @param ctx The delegate context to add or update.
     * @return A response object indicating the result of the operation.
     *
     * @AIGeneratedComment.
     */
    private DelegateResponse addOrUpdate(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        try
        {
            // Subscription Object set after ManageSubscriptionProcessor
            Subscriptions subscriptionFromRequest = (Subscriptions) UIHelper.getObjectByType(ctx.getKeyparamMap(),
                    UIHelper.returnEntityIMPL(Subscriptions.class));
            if (GetterUtil.getBoolean(ctx.getValue("subscriptionActive")))
            {
                subscriptionFromRequest.setSubscriptionActive(1);
            }
            // Subscription set in ManageSubscriptionProcessor
            Subscriptions existingDBObj = (Subscriptions) ctx.getValue(Subscriptions.class.getName());
            UIHelper.copyBean(existingDBObj, subscriptionFromRequest, ctx.getKeyparamMap().keySet().toArray(new String[]{}));
            if (GetterUtil.getBoolean(ctx.getStringValue("newSubscription")))
            {
                Subscriptions subscriptions = SubscriptionsLocalServiceUtil.addSubscriptions(existingDBObj);
                ctx.setValue("subscriptionIndex", subscriptions.getSubscriptionIndex());
            }
            else
            {
                Subscriptions subscriptions = SubscriptionsLocalServiceUtil.updateSubscriptions(existingDBObj);
                ctx.setValue("subscriptionIndex", subscriptions.getSubscriptionIndex());
            }
        }
        catch (IllegalArgumentException | ClassNotFoundException | AlepoCustomException e)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (SystemException e)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_PRINTMESSAGE, e.getMessage());
        }
        return response;
    }
}
