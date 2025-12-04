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
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;


/**
 * Handles the updating of child TroubleTicket statuses in a hierarchical ticketing
 * system. This class extends the RequestProcessorAbstract to provide specific logic for
 * updating the status of child tickets based on various business rules and conditions.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class ChildTicketStatusUpdateProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(ChildTicketStatusUpdateProcessor.class);


    /**
     * Constructs a new ChildTicketStatusUpdateProcessor. This constructor initializes the
     * processor which is responsible for updating the status of child tickets in the
     * system. It may throw a custom exception if initialization fails.
     *
     * @throws AlepoCustomException If an error occurs during the initialization of the
     *             processor.
     *
     * @AIGeneratedComment.
     */
    public ChildTicketStatusUpdateProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes an incoming request based on the provided DelegateContext. This method
     * serves as an entry point for processing requests and must be implemented by
     * subclasses to define the specific behavior for different request types.
     *
     * @param ctx The DelegateContext containing all necessary data to process the
     *            request.
     * @return A DelegateResponse object representing the outcome of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_SUCCESS);
        try
        {
            String operationCode = ctx.getOperationCode();
            ctx.setValue("newObject", ctx.getValue(TroubleTickets.class.getName()));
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


    /**
     * Processes the given context for bulk operations and updates the delegateResponse.
     * This method handles the logic for bulk updating or creating TroubleTickets based on
     * the information provided in the DelegateContext. It ensures that all tickets in the
     * context are processed as a single batch operation.
     *
     * @param ctx The DelegateContext containing bulk operation data.
     * @param delegateResponse The DelegateResponse to be updated with the result of the
     *            bulk processing.
     * @throws SystemException If a system-level error occurs during processing.
     * @throws NumberFormatException If parsing of numerical values fails.
     * @throws PortalException If a portal-specific error occurs during processing.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Processes the given context for an update operation and updates the
     * delegateResponse. This method is responsible for handling the business logic
     * associated with updating TroubleTickets based on the data provided in the
     * DelegateContext.
     *
     * @param ctx The DelegateContext containing information for processing the update.
     * @param delegateResponse The DelegateResponse to be updated with the result of the
     *            processing.
     *
     * @AIGeneratedComment.
     */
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
            /**
             * A map to hold the status of each TroubleTicket. The map's key is the ticket
             * identifier, and the value is the status of that ticket. This is used to
             * track and manage the status of tickets within the system.
             *
             * @AIGeneratedComment.
             */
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


    /**
     * Retrieves all child TroubleTickets in the hierarchy for the given ticket
     * identifier. This method fetches a flat list of all TroubleTickets that are
     * descendants of the specified ticket, regardless of their depth in the hierarchy.
     *
     * @param ticket The identifier of the ticket whose child hierarchy is to be fetched.
     * @return A list of TroubleTickets representing all children in the hierarchy.
     *
     * @AIGeneratedComment.
     */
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


    /**
     * Adds the list of TroubleTicket children to the specified parent TroubleTicket. This
     * method is used to build a hierarchy of trouble tickets by associating child tickets
     * with their respective parent ticket.
     *
     * @param parent The parent TroubleTicket to which children are to be added.
     * @param children The list of child TroubleTickets to be associated with the parent.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    private void addChildren(TroubleTickets parent, List<TroubleTickets> children) throws PortalException, SystemException
    {
        try
        {
            TicketHierarchy hierarchy = TicketHierarchyLocalServiceUtil.getTicketHierarchy(parent.getTroubleTicketIndex());
            if (hierarchy.getIsParent() == 1)
            {
                List<TicketHierarchy> childTicketHierarchyList = TicketHierarchyUtil.findByParentTicketIndex(parent.getTroubleTicketIndex(),
                        CompanyThreadLocal.getCompanyId());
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