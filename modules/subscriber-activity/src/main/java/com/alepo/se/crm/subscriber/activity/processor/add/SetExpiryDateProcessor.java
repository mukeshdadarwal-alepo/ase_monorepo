/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.add;


import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.pc.model.BillingPolicy;
import com.alepo.se.crm.pc.service.BillingPolicyLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.utils.billing.BillingHelper;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.Date;


// TODO: Auto-generated Javadoc
/**
 * Processor perform add subscriber and subscriber details.
 * 
 * @author alepo
 */
@Component(service = RequestProcessorAbstract.class)
public class SetExpiryDateProcessor extends RequestProcessorAbstract
{

    /**
     * Instantiates a new adds the subscriber processor.
     * 
     * @throws Exception the exception
     */
    public SetExpiryDateProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * 
     * The processRequest method create the subscriber record and persist it to database.
     * 
     * @param ctx the ctx
     * @return the delegate response
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Date currentDate = new Date();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        logger_.debug("subscriber startDate is:: " + subscriber.getStartDate());
        logger_.debug("subscriber billing index is:: " + subscriber.getBillingPolicyIndex());
        try
        {
            BillingPolicy objAccountTypes = BillingPolicyLocalServiceUtil.getBillingPolicy(subscriber.getBillingPolicyIndex());
            if (subscriber.getStartDate() != null && objAccountTypes.getCycleDuration() > 0)
            {
                Date expireDate1 = BillingHelper.calculateExpirationDate(subscriber.getStartDate(), objAccountTypes.getCycleDuration(),
                        objAccountTypes.getCyclesBeforeInvoicing(), objAccountTypes.getBillOnAnniversary(), objAccountTypes.getCycleDate(),
                        currentDate);
                subscriber.setExpiryDate(expireDate1);
                SubscriberLocalServiceUtil.updateSubscriber(subscriber);
            }
            else
            {
                logger_.debug("Expiry date not calculated as start date not set. ");
            }
        }
        catch (NumberFormatException e)
        {
            logger_.error(e.getMessage());
            logger_.trace(e);
        }
        catch (PortalException e)
        {
            logger_.error(e.getMessage());
            logger_.trace(e);
        }
        catch (SystemException e)
        {
            logger_.error(e.getMessage());
            logger_.trace(e);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e.getMessage());
            logger_.trace(e);
        }
        response.setStatusKey(ctx.getOperationCode(), BasicErrorCodes.KEY_SUCCESS);
        return response;
    }
}