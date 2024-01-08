/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.service;

import org.apache.commons.lang.StringUtils;

import static com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes.KEY_SUCCESS;
import static com.alepo.se.crm.subscriber.activity.constants.SubscriberManagementErrorKeys.OPERATION_NOT_ALLOWED_IN_CURRENT_STATE;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.constants.SubscriberState;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * This processor is used to check allowable state to perform operation.
 * 
 * @author alepo
 * 
 */
public class SubscriberAllowStateProcessor extends RequestProcessor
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
                response.setStatusKey(operation, KEY_SUCCESS);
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
            throw new AlepoRollBackException(OPERATION_NOT_ALLOWED_IN_CURRENT_STATE, currentState.toString());
        }
    }
}
