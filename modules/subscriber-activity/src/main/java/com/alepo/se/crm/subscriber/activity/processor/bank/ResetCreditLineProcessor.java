package com.alepo.se.crm.subscriber.activity.processor.bank;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.custom.exception.AlepoRollBackException;
import com.alepo.se.crm.subscriber.activity.constants.SubscriberActivityErrorKeys;
import com.alepo.se.crm.subscriber.activity.service.facade.ServiceBankFacade;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;


/**
 * The ResetCreditLineProcessor class is responsible for resetting credit lines. It
 * extends RequestProcessorAbstract to inherit common request processing capabilities.
 * This class may include methods specific to the reset operation of credit lines within
 * the system.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ResetCreditLineProcessor extends RequestProcessorAbstract
{

    /**
     * Constructor for ResetCreditLineProcessor which initializes the processor. It may
     * throw an AlepoCustomException if an error occurs during initialization.
     *
     * @throws AlepoCustomException if initialization fails.
     *
     * @AIGeneratedComment.
     */
    public ResetCreditLineProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request within the given delegate context. This method is
     * responsible for handling the business logic associated with the request and
     * generating an appropriate response.
     *
     * @param ctx The delegate context containing request data and resources.
     * @return The response resulting from the processing of the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        String statement = (String) ctx.getValue("primaryKey");
        String resetBy = GetterUtil.getString(ctx.getStringValue("resetBy"), "");
        logger_.info("request to statement to reset " + statement);
        try
        {
            if (ctx.containsKey("pcrfCreditLine"))
            {
                ServiceBankFacade.getInstance().resetSubscriberPCRFBankCreditLine(Long.parseLong(statement), resetBy);
            }
            else
            {
                boolean skipResetCreditLine = GetterUtil.getBoolean((String) ctx.getValue("skipResetCreditLine"), false);
                logger_.info("request  skipResetCreditLine " + skipResetCreditLine);
                ServiceBankFacade.getInstance().resetSubscriberBankCreditLine(Long.parseLong(statement), resetBy, skipResetCreditLine);
            }
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_SUCCESS);
        }
        catch (PortalException e)
        {
            logger_.error("Error occurred : " + e.getMessage());
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_RESET_CREDIT_LINE, e.getMessage());
        }
        catch (SystemException e)
        {
            logger_.error("Error occurred : " + e.getMessage());
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_RESET_CREDIT_LINE, e.getMessage());
        }
        catch (NumberFormatException e)
        {
            logger_.error("Error occurred : " + e.getMessage());
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_RESET_CREDIT_LINE, e.getMessage());
        }
        catch (AlepoRollBackException e)
        {
            logger_.error("Error occurred : " + e.getMessage());
            logger_.error(e);
            response.setStatusKey(operation, SubscriberActivityErrorKeys.KEY_FAILED_TO_RESET_CREDIT_LINE, e.getMessage());
        }
        return response;
    }
}
