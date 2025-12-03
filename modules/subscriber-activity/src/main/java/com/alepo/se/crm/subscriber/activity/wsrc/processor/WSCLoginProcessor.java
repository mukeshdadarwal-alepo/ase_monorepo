package com.alepo.se.crm.subscriber.activity.wsrc.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;


/**
 * The WSCLoginProcessor class extends the RequestProcessorAbstract to handle the login
 * requests within the Web Service Context.
 *
 * It is responsible for authenticating users and establishing a session. This class may
 * contain methods specific to the login process such as validating credentials and
 * setting session attributes.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class WSCLoginProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new WSCLoginProcessor instance, initializing any necessary resources.
     * It may throw an AlepoCustomException if an error occurs during initialization.
     *
     * @throws AlepoCustomException If initialization fails due to system-specific issues.
     *
     * @AIGeneratedComment.
     */
    public WSCLoginProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request by executing the necessary business logic. It
     * utilizes the provided DelegateContext to access request data and to perform
     * operations based on the request specifics.
     *
     * @param ctx The context of the delegate containing request data and other
     *            attributes.
     * @return The response resulting from the processing of the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        SubscriberLoginFacade loginFacade = new SubscriberLoginFacade(ctx);
        return loginFacade.processLogin();
    }
}
