/*
 * Alepo Copyright
 */
package com.alepo.se.crm.subscriber.activity.processor.add;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

import static com.alepo.se.crm.subscriber.activity.constants.BasicErrorCodes.KEY_SUCCESS;

import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.product.ase.model.BillingPolicy;
import com.alepo.product.ase.model.Subscriber;
import com.alepo.product.ase.service.BillingPolicyLocalServiceUtil;
import com.alepo.product.ase.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.billing.utils.BillingHelper;
import com.alepo.se.crm.subscriber.activity.constants.RequestProcessor;
import com.liferay.portal.AlepoRollBackException;
import com.liferay.portal.PortalException;
import com.liferay.portal.SystemException;


// TODO: Auto-generated Javadoc
/**
 * Processor perform add subscriber and subscriber details.
 * 
 * @author alepo
 */
public class SetExpiryDateProcessor extends RequestProcessor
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
        response.setStatusKey(ctx.getOperationCode(), KEY_SUCCESS);
        return response;
    }
}