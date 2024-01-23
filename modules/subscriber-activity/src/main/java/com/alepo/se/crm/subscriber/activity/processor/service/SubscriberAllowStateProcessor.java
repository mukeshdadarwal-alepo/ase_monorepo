/**
 * 
 */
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
 * This processor is used to check allowable state to perform operation.
 * 
 * @author alepo
 * 
 */
@Component(service = RequestProcessorAbstract.class)
public class SubscriberAllowStateProcessor extends RequestProcessorAbstract
{

    /**
     * @param configurationParam
     * @param checkProperty
     * @throws AlepoCustomException
     */
    public SubscriberAllowStateProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
        if (StringUtils.isEmpty(configurationParam))
        {
            throw new AlepoCustomException(operation, BasicErrorCodes.KEY_PRINTMESSAGE, "Invalid configuration parameter:" + configurationParam);
        }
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
     * This method checks if subscriber's current state matches with any 1 of allowable
     * states.
     * 
     * @param subscriber
     * @throws AlepoRollBackException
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
