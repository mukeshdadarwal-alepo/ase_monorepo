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
import com.alepo.se.workflow.utils.AjaxHelper;

import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.Date;


/**
 * The SetExpiryDateProcessor class extends RequestProcessorAbstract to provide specific
 * implementations for setting the expiry date on requests.
 *
 * This class is responsible for handling the logic associated with calculating and
 * applying expiry dates to various types of requests within a system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class SetExpiryDateProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for SetExpiryDateProcessor which initializes the processor. It may
     * throw an exception if an error occurs during initialization.
     *
     * @throws Exception if there is an error during the initialization process.
     *
     * @AIGeneratedComment.
     */
    public SetExpiryDateProcessor() throws Exception
    {
        super(null, false);
    }


    /**
     * Processes a delegate request using the provided context. This method takes a
     * DelegateContext object, performs the necessary processing logic, and returns a
     * DelegateResponse containing the outcome.
     *
     * @param ctx The context of the delegate request to be processed.
     * @return The response resulting from the processing of the delegate request.
     *
     * @AIGeneratedComment.
     */
    @Override
    public DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Date currentDate = AjaxHelper.getCurrentDateTime();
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