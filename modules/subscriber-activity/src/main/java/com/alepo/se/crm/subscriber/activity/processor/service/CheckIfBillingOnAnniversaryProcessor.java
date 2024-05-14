/**
 * 
 */
package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.constants.SubscriberManagementErrorKeys;
import com.alepo.se.crm.subscriber.enums.SubscriberState;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;


/**
 * This processor is used to check allowable state to perform operation.
 * 
 * @author alepo
 * 
 */
@Component(service = RequestProcessorAbstract.class)
public class CheckIfBillingOnAnniversaryProcessor extends RequestProcessorAbstract
{

    public CheckIfBillingOnAnniversaryProcessor() throws Exception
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
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        Subscriber subscriber = null;
        try
        {
            if (null != ctx.getValue(Subscriber.class.getName()))
            {
                subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
                if ((!subscriber.isPrepaid())
                        && (subscriber.getState().equals(SubscriberState.EXPIRED) || subscriber.getState().equals(SubscriberState.INACTIVE)))
                {
                    logger_.info("Subscriber is postpaid or expired or inactive, so allowed to perform Manual Renew");
                }
                else
                {
                    logger_.info("Subscriber prepaid or active, so not allowed to perform Manual Renew");
                    throw new AlepoRollBackException(SubscriberManagementErrorKeys.OPERATION_NOT_ALLOWED_IN_CURRENT_STATE,
                            "Active - Fixed Date Billing");
                }
            }
        }
        catch (AlepoRollBackException arException)
        {
            logger_.error(arException);
            response.setStatus(new AlepoCustomException(ctx.getOperationCode(), arException));
        }
        catch (PortalException e)
        {
            logger_.error("Error occurred: " + e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error("Error occurred: " + e.getMessage());
        }
        return response;
    }
}
