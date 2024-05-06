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


@Component(service = RequestProcessorAbstract.class)
public class ValidateTicketStatusProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(ValidateTicketStatusProcessor.class);


    public ValidateTicketStatusProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    public ValidateTicketStatusProcessor(String configurationParam) throws AlepoCustomException
    {
        super(configurationParam, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        Long ttindex = Long.parseLong(ctx.getStringValue("troubleTicketIndex"));
        try
        {
            TroubleTickets oldTObject = TroubleTicketsLocalServiceUtil.getTroubleTickets(ttindex);
            TroubleTickets cloneObject = (TroubleTickets) oldTObject.clone();
            ctx.setValue("oldTTObject", cloneObject);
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


    private void validateTicketStatusNotAllowed(DelegateContext ctx, DelegateResponse delegateResponse, String statusNotAllowed)
    {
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
