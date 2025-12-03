package com.alepo.se.crm.tt.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.tt.constants.TroubleTicketErrorKeys;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.Map;

import org.osgi.service.component.annotations.Component;


/**
 * The ValidateTicketStatusProcessor class is responsible for processing requests related
 * to ticket status validation.
 *
 * This class extends RequestProcessorAbstract to inherit the basic request processing
 * capabilities and implements additional logic to validate ticket statuses as per
 * business rules.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateTicketStatusProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(ValidateTicketStatusProcessor.class);


    /**
     * Constructs a new ValidateTicketStatusProcessor with default settings. This default
     * constructor initializes the processor without any specific configuration, ready to
     * validate ticket statuses.
     *
     * @throws AlepoCustomException if there is an issue initializing the processor.
     *
     * @AIGeneratedComment.
     */
    public ValidateTicketStatusProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Constructs a new ValidateTicketStatusProcessor with the specified configuration
     * parameter. This constructor allows the setting of a configuration parameter that
     * can be used during the validation process.
     *
     * @param configurationParam A string parameter used for configuring the processor.
     * @throws AlepoCustomException if there is an issue with the provided configuration
     *             parameter.
     *
     * @AIGeneratedComment.
     */
    public ValidateTicketStatusProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    /**
     * Processes the request to validate ticket status within the given context. This
     * method orchestrates the validation process by invoking specific validation methods
     * and returns a DelegateResponse object representing the outcome of the validation.
     *
     * @param ctx The delegate context carrying the request details and necessary data for
     *            processing.
     * @return A DelegateResponse object encapsulating the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        Long ttindex = Long.parseLong(ctx.getStringValue("troubleTicketIndex"));
        try
        {
            TroubleTickets oldTObject = TroubleTicketsLocalServiceUtil.getTroubleTickets(ttindex);
            TroubleTickets cloneObject = (TroubleTickets) oldTObject.clone();
            ctx.setValue("oldTTObject", cloneObject);
            ctx.overRideOldObjectValue("oldObject",oldTObject );            
        }
        catch (Exception e)
        {
            logger.info("error : " + e);
        }
        DelegateResponse delegateResponse = getNewResponseObject();
        delegateResponse.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_SUCCESS);
        if (null != getConfigurationParamName())
        {
            validateTicketStatusNotAllowed(ctx, delegateResponse, getConfigurationParamName().toLowerCase());
        }
        return delegateResponse;
    }


    /**
     * Validates if the provided ticket status is not allowed. This method checks the
     * status of a ticket against a predefined set of disallowed statuses and updates the
     * delegateResponse accordingly if the status is not permitted.
     *
     * @param ctx The context of the delegate containing environmental data and settings.
     * @param delegateResponse The response object to record any validation issues.
     * @param statusNotAllowed The status to validate against the set of not allowed
     *            statuses.
     *
     * @AIGeneratedComment.
     */
    private void validateTicketStatusNotAllowed(DelegateContext ctx, DelegateResponse delegateResponse, String statusNotAllowed)
    {
        /**
         * A map to hold ticket statuses with their corresponding string values. It is
         * initialized as an empty HashMap and can be populated with status codes as keys
         * and their descriptions as values.
         *
         * @AIGeneratedComment.
         */
        Map<String, String> ticketStatusMap = new HashMap<String, String>();
        try
        {
            ticketStatusMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "TTStatus");
            String currentTicketStatus = ticketStatusMap
                    .get(String.valueOf(
                            TroubleTicketsLocalServiceUtil.getTroubleTickets(Long.parseLong(ctx.getStringValue("troubleTicketIndex"))).getStatus()))
                    .toLowerCase();
            logger.debug("The current status of the trouble ticket is " + currentTicketStatus);
            if (statusNotAllowed.equals(currentTicketStatus))
            {
                logger.info("Trouble Ticket is in " + statusNotAllowed + " state, so can't be updated.");
                delegateResponse.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_TROUBLE_TICKET_NOT_ALLOWED_STATE, statusNotAllowed);
            }
        }
        catch (SystemException | NumberFormatException | PortalException exception)
        {
            logger.error("Error while updating the ticket", exception);
            delegateResponse.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_FAILED_TO_UPDATE_TICKET);
        }
    }
}
