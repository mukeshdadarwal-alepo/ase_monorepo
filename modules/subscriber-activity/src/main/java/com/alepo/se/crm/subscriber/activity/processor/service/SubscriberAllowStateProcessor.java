package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import org.apache.commons.lang.StringUtils;


/**
 * The SubscriberAllowStateProcessor class is responsible for processing requests related
 * to subscriber state allowances. It extends the RequestProcessorAbstract class to
 * inherit common request processing functionalities, and it is specifically tailored to
 * handle state validations and transitions for subscribers.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SubscriberAllowStateProcessor extends RequestProcessorAbstract
{

    /**
     * Initializes a new instance of the SubscriberAllowStateProcessor with the given
     * configuration parameter. The constructor may throw an exception if the
     * configuration parameter is invalid or if there is an issue setting up the processor
     * with the provided parameter.
     *
     * @param configurationParam The configuration parameter used to set up the processor.
     * @throws AlepoCustomException If there is an issue with the provided configuration
     *             parameter.
     *
     * @AIGeneratedComment.
     */
    public SubscriberAllowStateProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        if (StringUtils.isEmpty(configurationParam))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_PRINTMESSAGE, "Invalid configuration parameter:" + configurationParam);
        }
    }


    /**
     * Processes the incoming request based on the provided delegate context. This method
     * is responsible for orchestrating the handling of the request and producing a
     * response that encapsulates the result of the request processing.
     *
     * @param ctx The delegate context which contains information and resources needed for
     *            processing the request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Subscriber subscriber = null;
        try
        {
            if (ctx.containsKey("subscriberIndex"))
            {
                subscriber = SubscriberLocalServiceUtil.getSubscriber(GetterUtil.getLong(ctx.getValue("subscriberIndex") + ""));
            }
            else if (ctx.containsKey("subscriberId"))
            {
                subscriber = SubscriberLocalServiceUtil.getSubscriber(ctx.getValue("subscriberId").toString());
            }
            if (subscriber != null)
            {
                checkSubscriberState(subscriber);
                response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
            }
        }
        catch (PortalException portalException)
        {
            logger_.error(portalException);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        catch (SystemException systemException)
        {
            logger_.error(systemException);
            response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_RECORD_NOT_FOUND);
        }
        catch (AlepoRollBackException arException)
        {
            logger_.error(arException);
            response.setStatus(new AlepoCustomException(ctx.getOperationCode(), arException));
        }
        return response;
    }


    /**
     * Checks the current state of the subscriber and performs necessary validation. This
     * method ensures that the subscriber is in a state that allows for further
     * processing. If the validation fails, it throws an exception indicating the issue.
     *
     * @param subscriber The subscriber whose state is to be checked.
     * @throws AlepoRollBackException If the subscriber's state is not valid for the
     *             operation.
     * @throws PortalException If there is a portal-level issue while checking the state.
     * @throws SystemException If there is a system-level issue while checking the state.
     *
     * @AIGeneratedComment.
     */
    private void checkSubscriberState(Subscriber subscriber) throws AlepoRollBackException, PortalException, SystemException
    {
        boolean flag = false;
        String allowStates = getConfigurationParamName();
        SubscriberState currentState = subscriber.getState();
        logger_.info("Subscriber current state : " + currentState.name());
        for (String state : allowStates.split(","))
        {
            if (currentState.name().equals(state))
            {
                logger_.debug("Currrent state match with : " + state);
                flag = true;
                break;
            }
        }
        if (flag == false)
        {
            logger_.info("Subscriber in [ " + currentState + " ] state, So this state is not allowed to perform this operaton.");
            throw new AlepoRollBackException(SubscriberManagementErrorKeys.OPERATION_NOT_ALLOWED_IN_CURRENT_STATE, currentState.toString());
        }
    }
}
