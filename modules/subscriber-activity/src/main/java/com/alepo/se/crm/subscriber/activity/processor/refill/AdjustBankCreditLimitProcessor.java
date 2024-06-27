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
 * Provides an implementation for processing bank credit limit adjustment requests.
 *
 * This class extends RequestProcessorAbstract and is responsible for handling the
 * specifics of adjusting the credit limits associated with bank accounts. It may involve
 * validating the request, interacting with banking systems, and updating account records.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class AdjustBankCreditLimitProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for AdjustBankCreditLimitProcessor. Initializes a new instance of the
     * processor, setting up necessary state and resources. It may throw an
     * AlepoCustomException if initialization fails due to system configuration issues or
     * other reasons.
     *
     * @throws AlepoCustomException if there is an error during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public AdjustBankCreditLimitProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and generates a response. This method is responsible
     * for handling the business logic associated with a delegate request. It uses the
     * provided DelegateContext to access request data and to construct the appropriate
     * response.
     *
     * @param ctx The DelegateContext containing information about the current request.
     * @return The processed response encapsulated in a DelegateResponse object.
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
