package com.alepo.se.crm.subscriber.activity.processor.refill;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.exception.NoSuchBankTypesException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.RefillFacade;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.alepo.se.crm.subscriber.helper.RefillSubscriberMultipleBankUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.pojo.RefillBank;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;


/**
 * The RefillSubscriberMultipleBankProcessor class handles multiple bank refill requests
 * for subscribers.
 *
 * This class extends RequestProcessorAbstract to process refill transactions across
 * various banks. It is designed to handle the complexities associated with multiple
 * banking interfaces.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class RefillSubscriberMultipleBankProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for RefillSubscriberMultipleBankProcessor. Initializes the processor
     * and throws an AlepoCustomException if initialization fails.
     *
     * @throws AlepoCustomException if there is an error during the initialization.
     *
     * @AIGeneratedComment.
     */
    public RefillSubscriberMultipleBankProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the delegate request using the provided context.
     *
     * @param ctx The context of the delegate request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            List<RefillBank> refillBanks = RefillSubscriberMultipleBankUtil.processContext(ctx);
            RefillFacade refillFacade = new RefillFacade();
            for (RefillBank refillBank : refillBanks)
            {
                refillFacade.setMaxValidity(ctx, refillBank);
                refillFacade.setAndValidateServiceIdentifier(ctx.getKeyparamMap(), refillBank);
                refillFacade.validatedRefillBank(refillBank, (Subscriber) ctx.getValue(Subscriber.class.getName()));
                ServiceBankFacade.getInstance().refillSubsciberBank(refillBank, ctx);
            }
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (NoSuchBankTypesException nex)
        {
            logger_.error(nex);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_REFILL_SUBSCRIBER_BANK_NO_BANK_TYPE_EXIST, nex.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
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
        catch (AlepoCustomException e)
        {
            logger_.error(e);
            response.setStatus(e);
        }
        return response;
    }
}
