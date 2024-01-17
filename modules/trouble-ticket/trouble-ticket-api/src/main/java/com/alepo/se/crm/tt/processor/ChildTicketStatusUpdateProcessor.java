package com.alepo.se.crm.tt.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.tt.constants.TroubleTicketErrorKeys;
import com.alepo.se.crm.tt.exception.NoSuchTicketHierarchyException;
import com.alepo.se.crm.tt.model.TicketHierarchy;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.service.TicketHierarchyLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.alepo.se.crm.tt.service.persistence.TicketHierarchyUtil;
import com.alepo.se.utils.PipelineOperationsConstants;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;


@Component(service = RequestProcessorAbstract.class)
public class ChildTicketStatusUpdateProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(ChildTicketStatusUpdateProcessor.class);


    public ChildTicketStatusUpdateProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_SUCCESS);
        try
        {
            String operationCode = ctx.getOperationCode();
            boolean updateChildTicketStatus = ctx.containsKey("updateChildrenStatus") && "1".equals(ctx.getStringValue("updateChildrenStatus"))
                    && ctx.containsKey("status") && !StringUtils.isEmpty(ctx.getStringValue("status"));
            if (updateChildTicketStatus)
            {
                if (PipelineOperationsConstants.UPDATETROUBLETICKET.equals(operationCode))
                {
                    processForUpdate(ctx, delegateResponse);
                }
                else if (PipelineOperationsConstants.BULKMODIFYTICKETS.equals(operationCode))
                {
                    processForBulk(ctx, delegateResponse);
                }
            }
        }
        catch (SystemException | NumberFormatException | PortalException e)
        {
            logger.error("Error while updating child ticket status", e);
        }
        return delegateResponse;
    }


    private void processForBulk(DelegateContext ctx, DelegateResponse delegateResponse) throws SystemException, NumberFormatException, PortalException
    {
        if (ctx.containsKey("mbrTickets"))
        {
            String[] mbrTickets = ctx.getStringValue("mbrTickets").split(",");
            Integer status = Integer.valueOf(ctx.getStringValue("status"));
            for (String mbrTicket : mbrTickets)
            {
                String ticketQuery = SqlQueriesUtil.getInstance().getQuery("troubleticket.list");
                ticketQuery = ticketQuery.replace("SELECT_CLAUSE", "TROUBLETICKETINDEX");
                String whereClause = "MASTERTICKETID = " + mbrTicket;
                ticketQuery = ticketQuery.replace("WHERE_CLAUSE", whereClause);
                List<Object> tickets = (List) CustomQueryLocalServiceUtil.queryResultSet(ticketQuery, 0, 10);
                for (Object ticketId : tickets)
                {
                    TroubleTickets childTicket = TroubleTicketsLocalServiceUtil.getTroubleTickets(Long.valueOf(String.valueOf(ticketId)));
                    childTicket.setStatus(status);
                    TroubleTicketsLocalServiceUtil.updateTroubleTickets(childTicket);
                }
            }
        }
    }


    private void processForUpdate(DelegateContext ctx, DelegateResponse delegateResponse)
            throws SystemException, NumberFormatException, PortalException
    {
        String mbrTicket = ctx.getStringValue("troubleTicketIndex");
        logger_.info("mbrTicket:" + mbrTicket);
        Integer status = Integer.valueOf(ctx.getStringValue("status"));
        List<TroubleTickets> hierarchyList = getAllChildrenInHierarchy(mbrTicket);
        logger_.info("hierarchyList:" + hierarchyList);
        if (hierarchyList.size() == 0)
        {
            logger.info("Ticket entry not found in hierarchy");
            return;
        }
        for (TroubleTickets ticket : hierarchyList)
        {
            TroubleTickets childTicket = TroubleTicketsLocalServiceUtil.getTroubleTickets(ticket.getTroubleTicketIndex());
            childTicket.setStatus(status);
            DelegateContext Notificationctx = new DelegateContext();
            Notificationctx.setValue("ticketID", childTicket.getTroubleTicketIndex());
            Map<String, String> ticketStatusMap = new HashMap<String, String>();
            ticketStatusMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "TTStatus");
            Notificationctx.setValue("currentTicketStatus", ticketStatusMap.get(String.valueOf(childTicket.getStatus())));
            Notificationctx.setValue("troubleTickets.category", childTicket.getCategory());
            Notificationctx.setValue("troubleTickets.subCategory", childTicket.getSubCategory());
            Notificationctx.setValue("troubleTickets.synopsis", childTicket.getSynopsis());
            Notificationctx.setValue("troubleTickets.problemDescription", childTicket.getProblemDescription());
            Notificationctx.setValue("troubleTickets.externalComments", childTicket.getExternalComments());
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(childTicket.getSubscriberIndex());
            Notificationctx.setValue("customerID", subscriber.getSubscriberId());
            SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(childTicket.getSubscriberIndex());
            Notificationctx.setValue("firstName", subscriberDetail.getFirstName());
            Notificationctx.setValue("lastName", subscriberDetail.getLastName());
            Notificationctx.setValue("customerMail", subscriberDetail.getEmail());
            Notificationctx.setValue("customerMobile", subscriberDetail.getMobile());
            Notificationctx.setOperationCode("sendNotificationForChildTicketStatusUpdate");
            logger.info("----------sendNotificationForChildTicketStatusUpdate----------");
            DelegateResponse response = DelegateHandler.getInstance().process(Notificationctx);
            logger.debug("Response: " + response.getStatusCode() + " >> " + response.getStatusMessage());
            TroubleTicketsLocalServiceUtil.updateTroubleTickets(childTicket);
        }
    }


    public List<TroubleTickets> getAllChildrenInHierarchy(String ticket)
    {
        List<TroubleTickets> ticketList = new ArrayList<TroubleTickets>();
        try
        {
            TroubleTickets abc = TroubleTicketsLocalServiceUtil.getTroubleTickets(Long.parseLong(ticket));
            addChildren(abc, ticketList);
        }
        catch (PortalException | SystemException e)
        {
            logger.error("Error while fetching childern in hierarchy", e);
        }
        return ticketList;
    }


    private void addChildren(TroubleTickets parent, List<TroubleTickets> children) throws PortalException, SystemException
    {
        try
        {
            TicketHierarchy hierarchy = TicketHierarchyLocalServiceUtil.getTicketHierarchy(parent.getTroubleTicketIndex());
            if (hierarchy.getIsParent() == 1)
            {
                List<TicketHierarchy> childTicketHierarchyList = TicketHierarchyUtil.findByParentTicketIndex(parent.getTroubleTicketIndex());
                for (TicketHierarchy childTicketHierarchy : childTicketHierarchyList)
                {
                    TroubleTickets child = TroubleTicketsLocalServiceUtil.getTroubleTickets(childTicketHierarchy.getTicketIndex());
                    children.add(child);
                    addChildren(child, children);
                }
            }
            logger.info("LIST:" + children);
        }
        catch (NoSuchTicketHierarchyException e)
        {
            logger.error("No ticketHierarchy exists with the primary key");
        }
    }
}