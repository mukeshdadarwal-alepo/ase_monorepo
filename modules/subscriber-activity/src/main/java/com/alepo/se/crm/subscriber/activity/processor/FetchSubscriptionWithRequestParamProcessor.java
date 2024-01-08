/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor;

import java.lang.reflect.InvocationTargetException;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriptions;
import com.alepo.product.ase.service.SubscriptionsLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessorAbstract;
import com.alepo.utils.UIHelper;
import com.liferay.portal.SystemException;


// TODO: Auto-generated Javadoc
/**
 * The class FetchSubscriptionWithRequestParamProcessor fetches the subscription service of a subscriber by sending the request parameters.
 */
public class FetchSubscriptionWithRequestParamProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates and fetches a new subscription by sending request parameters.
     *
     * @throws AlepoCustomException the alepo custom exception
     */
    public FetchSubscriptionWithRequestParamProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.delegate.processor.base.RequestProcessorAbstract#processRequest(com.alepo.delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            FetchSubscriptionWithRequestParamProcessor.setSubscriptionIndexWithParams(ctx);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        }
        catch (AlepoCustomException alepoException)
        {
            response.setStatus(alepoException);
        }
        return response;
    }


    /**
     * Sets the subscription index with parameters.
     *
     * @param ctx the new subscription index with params
     * @throws AlepoCustomException the alepo custom exception
     */
    public static void setSubscriptionIndexWithParams(DelegateContext ctx) throws AlepoCustomException
    {
        try
        {
            Subscriptions entityImplObj = (Subscriptions) UIHelper.getObjectByType(ctx.getKeyparamMap(),
                    UIHelper.returnEntityIMPL(Subscriptions.class));
            Subscriptions fetchFromDatabase = SubscriptionsLocalServiceUtil.fetchFromDatabase(entityImplObj);
            ctx.setValue("subscriptionIndex", fetchFromDatabase.getSubscriptionIndex() + "");
            ctx.setValue(Subscriptions.class.getName(), fetchFromDatabase);
        }
        catch (SystemException | IllegalArgumentException | IllegalAccessException | InvocationTargetException | ClassNotFoundException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, e.getMessage());
        }
    }
}
