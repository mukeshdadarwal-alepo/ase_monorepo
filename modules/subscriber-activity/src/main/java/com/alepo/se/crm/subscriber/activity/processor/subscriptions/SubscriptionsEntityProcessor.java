package com.alepo.se.crm.subscriber.activity.processor.subscriptions;

import java.lang.reflect.InvocationTargetException;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriptions;
import com.alepo.product.ase.service.SubscriptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessorAbstract;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.utils.UIHelper;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


public class SubscriptionsEntityProcessor extends RequestProcessorAbstract
{

    public SubscriptionsEntityProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * The class ManageSubscriptionProcessor allows to manage the subscriptions for a
     * user's account.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        return addOrUpdate(ctx);
    }


    private DelegateResponse addOrUpdate(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        try
        {
            // Subscription Object set after ManageSubscriptionProcessor
            Subscriptions subscriptionFromRequest = (Subscriptions) UIHelper.getObjectByType(ctx.getKeyparamMap(),
                    UIHelper.returnEntityIMPL(Subscriptions.class));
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
        catch (IllegalArgumentException | IllegalAccessException | InvocationTargetException | ClassNotFoundException | AlepoCustomException e)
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
