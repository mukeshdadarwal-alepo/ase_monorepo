package com.alepo.se.crm.subscriber.activity.processor.credittransfer;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import org.apache.commons.lang.StringUtils;


/**
 * The GiftCreditProcessor class extends the functionality of RequestProcessorAbstract to
 * handle credit gift processing requests specifically.
 *
 * This class is responsible for the entire lifecycle of credit gift requests, including
 * validation, processing, and response generation. It utilizes inherited methods and may
 * override some for specific business rules related to credit gifts.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class GiftCreditProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new GiftCreditProcessor capable of processing credit gift requests. It
     * initializes necessary resources and prepares the processor for handling requests.
     * This constructor may throw an exception if initialization fails.
     *
     * @throws AlepoCustomException if there is an issue during the processor
     *             initialization.
     *
     * @AIGeneratedComment.
     */
    public GiftCreditProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming delegate request using the provided context. This method is
     * responsible for handling the business logic associated with the request. It may
     * involve validating the request, performing operations, and returning an appropriate
     * response.
     *
     * @param ctx The context of the delegate request, containing all necessary
     *            information.
     * @return The response resulting from processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = new DelegateResponse();
        try
        {
            GiftCreditFacade facade = new GiftCreditFacade(ctx.getOperationCode());
            try
            {
                response = facade.giftCredit(ctx);
                if (StringUtils.isNotEmpty(ctx.getStringValue("enableRecurring")) && ctx.getStringValue("enableRecurring").equals("1"))
                {
                    ctx.setValue("response", response);
                    response = new RecurringGiftTransferProcessor().processRequest(ctx);
                }
            }
            catch (NumberFormatException | PortalException | SystemException e)
            {
                logger_.error("Error occurred: " + e.getMessage());
            }
        }
        catch (AlepoCustomException e)
        {
            logger_.error("Error while refilling with offers " + e);
            response.setStatus(e);
        }
        return response;
    }
}
