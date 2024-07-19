package com.alepo.se.crm.subscriber.activity.processor.refill;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.RefillFacade;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.alepo.se.crm.subscriber.pojo.RefillBank;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * Handles processing of subscriber bank refill requests.
 *
 * This class extends RequestProcessorAbstract to implement the specific logic required
 * for processing refill operations on a subscriber's bank. It is responsible for
 * validating the request, updating the subscriber's balance, and ensuring that all
 * business rules and constraints are respected during the refill process.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RefillSubscriberBankProcessor extends RequestProcessorAbstract
{

    /**
     * Constructs a new RefillSubscriberBankProcessor instance.
     *
     * This constructor initializes the processor for handling refill operations for
     * subscriber's bank. It may throw a custom exception if an error occurs during the
     * initialization process.
     *
     * @throws AlepoCustomException If there is an error during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public RefillSubscriberBankProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response.
     *
     * This method is intended to handle the business logic associated with a delegate
     * request. It takes a context object that holds request-specific information and
     * utilizes it to perform operations and generate a response.
     *
     * @param ctx The context of the delegate request containing necessary data.
     * @return The response generated after processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        try
        {
            RefillFacade refillFacade = new RefillFacade();
            RefillBank refillBank = new RefillBank();
            refillBank = refillFacade.validateBankRefill(ctx, refillBank);
            long bankInstanceIndex = ServiceBankFacade.getInstance().refillSubsciberBank(refillBank, ctx);
            response.setValue("BankInstanceIndex", bankInstanceIndex);
        }
        catch (NoSuchBankTypesException nex)
        {
            logger_.error(nex);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_REFILL_SUBSCRIBER_BANK_NO_BANK_TYPE_EXIST,
                    GetterUtil.getString(String.valueOf(ctx.getValue("bankName")), ""));
        }
        catch (SystemException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_REFILL_SUBSCRIBER_BANK);
        }
        catch (PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_REFILL_SUBSCRIBER_BANK);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e);
            response.setStatus(e);
        }
        return response;
    }
}
