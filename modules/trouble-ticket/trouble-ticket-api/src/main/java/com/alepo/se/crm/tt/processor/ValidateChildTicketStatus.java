package com.alepo.se.crm.tt.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.crm.tt.constants.TroubleTicketErrorKeys;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.alepo.se.utils.constants.BasicErrorCodes;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.List;

import org.osgi.service.component.annotations.Component;


/**
 * Extends RequestProcessorAbstract to provide validation logic for child ticket statuses.
 *
 * This class is responsible for ensuring that child ticket statuses meet certain criteria
 * before proceeding with a request. It may involve checking state, dependencies, and
 * compliance with business rules.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ValidateChildTicketStatus extends RequestProcessorAbstract
{

    /**
     * Constructor for ValidateChildTicketStatus. Initializes a new instance of the
     * ValidateChildTicketStatus class, potentially throwing an AlepoCustomException if an
     * initialization error occurs.
     *
     * @throws AlepoCustomException if there is an error during initialization.
     *
     * @AIGeneratedComment.
     */
    public ValidateChildTicketStatus() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes the incoming request and returns a response. This method acts as a
     * delegate that handles the specifics of the request based on the provided context.
     * It is intended to be overridden by subclasses to implement custom request
     * processing logic.
     *
     * @param ctx The context of the request containing necessary information.
     * @return The response resulting from processing the request.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        response.setStatusKey(operation, BasicErrorCodes.KEY_SUCCESS);
        int ttIndex = GetterUtil.getInteger(ctx.getValue("troubleTicketIndex").toString(), 0);
        int ttStatus = GetterUtil.getInteger(ctx.getStringValue("status"));
        // ttStatus 99 == close
        if (ttIndex != 0 && ttStatus == 99)
        {
            try
            {
                // checking child ticket status if any.
                DynamicQuery childTicketQuery = TroubleTicketsLocalServiceUtil.dynamicQuery()
                        .add(PropertyFactoryUtil.forName("masterTicketId").eq(ttIndex));
                List<Object> childTicketList = TroubleTicketsLocalServiceUtil.dynamicQuery(childTicketQuery);
                if (childTicketList.size() > 0)
                {
                    for (Object object : childTicketList)
                    {
                        TroubleTickets ttObject = (TroubleTickets) object;
                        if (ttObject.getStatus() != 99)
                        {
                            logger_.debug("Child Ticket Ticket number " + ttObject.getTroubleTicketIndex() + " status not closed.");
                            response.setStatusKey(operation, TroubleTicketErrorKeys.KEY_FAILED_TO_UPDATE_TICKET_CHILD_STATUS);
                            break;
                        }
                    }
                }
            }
            catch (SystemException e)
            {
                logger_.error("Error is checking child ticket status " + e);
                response.setStatusKey(operation, TroubleTicketErrorKeys.KEY_FAILED_TO_UPDATE_TICKET);
            }
        }
        return response;
    }
}