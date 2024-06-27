package com.alepo.se.crm.subscriber.activity.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.rc.model.Subscriptions;
import com.alepo.se.crm.rc.service.SubscriptionsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.portal.kernel.exception.SystemException;

import java.lang.reflect.InvocationTargetException;

import org.osgi.service.component.annotations.Component;


/**
 * The FetchSubscriptionWithRequestParamProcessor class extends the
 * RequestProcessorAbstract to provide specific functionality for fetching subscriptions
 * using request parameters.
 *
 * This class is designed to handle requests that require fetching subscription details by
 * providing additional parameters in the request context. It overrides necessary methods
 * to tailor the request processing to the needs of fetching subscriptions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class FetchSubscriptionWithRequestParamProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for FetchSubscriptionWithRequestParamProcessor. Initializes a new
     * instance of the processor which is capable of fetching subscription information
     * with specific request parameters.
     *
     * @throws AlepoCustomException if initialization fails.
     *
     * @AIGeneratedComment.
     */
    public FetchSubscriptionWithRequestParamProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request by executing the necessary business logic. This
     * method is the core of handling the request, where the DelegateContext is analyzed
     * and processed to produce a DelegateResponse.
     *
     * @param ctx The DelegateContext containing all necessary data to process the
     *            request.
     * @return The DelegateResponse resulting from processing the context.
     *
     * @AIGeneratedComment.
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
     * Sets the subscription index within the provided DelegateContext based on
     * parameters. This static method is used to assign subscription-related parameters to
     * the context for later processing within the application flow.
     *
     * @param ctx The DelegateContext containing the subscription and parameters.
     * @throws AlepoCustomException if setting the subscription index fails.
     *
     * @AIGeneratedComment.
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
        catch (SystemException | ClassNotFoundException e)
        {
            throw new AlepoCustomException(ctx.getOperationCode(), BasicErrorCodes.KEY_PRINTMESSAGE, e.getMessage());
        }
    }
}
