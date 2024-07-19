package com.alepo.se.crm.subscriber.activity.processor.service;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.rc.service.BankTypesLocalServiceUtil;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.alepo.se.crm.subscriber.model.BankInstances;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.BankInstancesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.CreditLineStatementLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import java.util.List;


/**
 * Handles the processing of checking for active credit lines in the system.
 *
 * This class extends RequestProcessorAbstract to implement the logic for verifying active
 * credit lines associated with accounts or services. It overrides necessary methods to
 * provide a custom implementation suited for credit line checks.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class CheckForActiveCreditLineProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for CheckForActiveCreditLineProcessor. Initializes a new instance of
     * the processor which checks for active credit lines. It may throw an
     * AlepoCustomException if the initialization fails due to system-specific issues.
     *
     * @throws AlepoCustomException if there is an issue during processor initialization.
     *
     * @AIGeneratedComment.
     */
    public CheckForActiveCreditLineProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response. This method is responsible
     * for executing the logic defined in the delegate context and producing a
     * DelegateResponse based on that execution.
     *
     * @param ctx The delegate context containing necessary information for request
     *            processing.
     * @return The response resulting from the processing of the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        Subscriber subscriber = (Subscriber) ctx.getValue(Subscriber.class.getName());
        try
        {
            CreditLineStatementLocalServiceUtil.isActiveCreditLineExist(subscriber.getSubscriberIndex());
            List<BankInstances> activeBanksSubscriber = BankInstancesLocalServiceUtil.getActiveBanksOfSubscriber(subscriber.getSubscriberIndex());
            for (BankInstances bankInstance : activeBanksSubscriber)
            {
                ServiceBankFacade.getInstance().isOldCreditLineIsSetteled(bankInstance,
                        BankTypesLocalServiceUtil.getBankTypes(bankInstance.getBankTypeIndex()).getBankName());
            }
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (SystemException | PortalException e)
        {
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_CHECK_SUBSCRIBER_ACTIVE_CREDIT_LINE);
        }
        catch (AlepoRollBackException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        catch (AlepoCustomException e)
        {
            logger_.error(e);
            response.setStatus(operation, e);
        }
        return response;
    }
}
