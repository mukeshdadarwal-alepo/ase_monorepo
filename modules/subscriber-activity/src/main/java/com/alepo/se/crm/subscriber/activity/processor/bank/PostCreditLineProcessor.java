package com.alepo.se.crm.subscriber.activity.processor.bank;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.alepo.se.crm.subscriber.helper.PostCreditLineUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.pojo.CreditLine;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;


/**
 * Handles the processing of credit line posting requests.
 *
 * This class is responsible for validating and posting credit lines to customer accounts.
 * It extends RequestProcessorAbstract to inherit common request processing behaviors.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class PostCreditLineProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for PostCreditLineProcessor. Initializes the processor with necessary
     * settings or configurations.
     *
     * @throws AlepoCustomException if an error occurs during initialization.
     *
     * @AIGeneratedComment.
     */
    public PostCreditLineProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request for posting a credit line. It delegates the request
     * handling to specific methods based on the context data.
     *
     * @param ctx The delegate context containing request data.
     * @return The response after processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            validateAndPostCreditLine(ctx);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_POST_CREDITLINE, e.getMessage());
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_POST_CREDITLINE, e.getMessage());
        }
        return response;
    }


    /**
     * Validates the credit line details from the provided context and posts it to the
     * account. This method ensures that the credit line meets the business rules before
     * posting it.
     *
     * @param ctx The delegate context containing credit line information.
     * @throws AlepoRollBackException if validation fails and the transaction needs to be
     *             rolled back.
     * @throws SystemException if a system-level error occurs.
     * @throws PortalException if a portal-specific error occurs.
     *
     * @AIGeneratedComment.
     */
    protected void validateAndPostCreditLine(DelegateContext ctx) throws AlepoRollBackException, SystemException, PortalException
    {
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        List<CreditLine> creditlines = PostCreditLineUtil.processContextAndValidate(ctx);
        for (CreditLine creditLine : creditlines)
        {
            logger_.debug("creditline object " + creditLine);
            ServiceBankFacade.getInstance().postCreditLine(subscriber.getSubscriberIndex(), creditLine);
        }
        ctx.setValue("charge", ctx.getValue("fee"));
    }
}
