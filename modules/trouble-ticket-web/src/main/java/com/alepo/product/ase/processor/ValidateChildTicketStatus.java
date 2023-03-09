package com.alepo.product.ase.processor;

import java.util.List;

import com.alepo.ase.exception.AlepoCustomException;
import com.alepo.delegate.handler.DelegateContext;
import com.alepo.delegate.handler.DelegateResponse;
import com.alepo.delegate.processor.base.BasicErrorCodes;
import com.alepo.delegate.processor.base.RequestProcessorAbstract;
import com.alepo.delegate.processor.base.TroubleTicketErrorKeys;
import com.alepo.product.ase.model.TroubleTickets;
import com.alepo.product.ase.service.TroubleTicketsLocalServiceUtil;
import com.liferay.portal.SystemException;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;


public class ValidateChildTicketStatus extends RequestProcessorAbstract
{

    public ValidateChildTicketStatus() throws AlepoCustomException
    {
        super(null, false);
    }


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
                DynamicQuery childTicketQuery = DynamicQueryFactoryUtil.forClass(TroubleTickets.class)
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
