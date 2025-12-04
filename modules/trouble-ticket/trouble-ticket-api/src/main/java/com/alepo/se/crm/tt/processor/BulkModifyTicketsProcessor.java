package com.alepo.se.crm.tt.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.tt.constants.TroubleTicketErrorKeys;
import com.alepo.se.crm.tt.model.TicketHierarchy;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.service.TicketHierarchyLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.alepo.se.crm.tt.service.persistence.TicketHierarchyUtil;
import com.alepo.se.extension.model.SystemUserExtended;
import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandler;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessorAbstract;
import org.osgi.service.component.annotations.Component;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;

import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.StringUtils;


/**
 * Handles the processing of bulk ticket modification requests. This class extends
 * RequestProcessorAbstract to inherit common processing capabilities and provides
 * specific logic for updating multiple tickets in a single operation.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(service = RequestProcessorAbstract.class)
public class BulkModifyTicketsProcessor extends RequestProcessorAbstract
{

    private static Log logger = LogFactoryUtil.getLog(BulkModifyTicketsProcessor.class);


    /**
     * Constructor for BulkModifyTicketsProcessor which initializes the processor for
     * handling bulk ticket modifications. It may throw an AlepoCustomException if an
     * error occurs during initialization.
     *
     * @throws AlepoCustomException if initialization fails.
     *
     * @AIGeneratedComment.
     */
    public BulkModifyTicketsProcessor() throws AlepoCustomException
    {
        super(null, false);
    }


    /**
     * Processes a request to modify multiple tickets within a delegate context. This
     * method is the entry point for handling bulk ticket modification requests and
     * orchestrates the various steps involved.
     *
     * @param ctx The delegate context containing the information for processing the
     *            request.
     * @return A delegate response object encapsulating the result of the request
     *         processing.
     *
     * @AIGeneratedComment.
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        DelegateResponse delegateResponse = new DelegateResponse();
        delegateResponse.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_SUCCESS);
        validateData(ctx, delegateResponse);
        updateTickets(ctx, delegateResponse);
        return delegateResponse;
    }


    /**
     * Validates the data within the delegate context before processing the ticket
     * updates. This method ensures that all necessary information is present and correct
     * prior to making any changes to tickets.
     *
     * @param ctx The delegate context containing the data to be validated.
     * @param delegateResponse The response object to record any validation errors or
     *            issues.
     *
     * @AIGeneratedComment.
     */
    private void validateData(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        if (!StringUtils.isEmpty(ctx.getStringValue("troubleTicketType")))
        {
            if (StringUtils.isEmpty(ctx.getStringValue("ttCategoryIndex")))
            {
                logger.error("Please select Category");
                delegateResponse.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_FAILED_BULK_MODIFY, "Please select Category");
            }
            if (StringUtils.isEmpty(ctx.getStringValue("ttSubCategoryIndex")))
            {
                logger.error("Please select SubCategory");
                delegateResponse.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_FAILED_BULK_MODIFY, "Please select Sub-Category");
            }
            if (!StringUtils.isEmpty(ctx.getStringValue("assignedTo")))
            {
                if ("Department".equals(ctx.getStringValue("assignedTo")) && (StringUtils.isEmpty(ctx.getStringValue("userGroupIndex"))))
                {
                    logger.error("Please select Department");
                    delegateResponse.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_FAILED_BULK_MODIFY, "Please select department");
                }
                else if ("Affiliate".equals(ctx.getStringValue("assignedTo")) && (StringUtils.isEmpty(ctx.getStringValue("assignedAffiliateIndex"))))
                {
                    logger.error("Please select affiliate");
                    delegateResponse.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_FAILED_BULK_MODIFY, "Please select affiliate");
                }
            }
        }
        if (!StringUtils.isEmpty(ctx.getStringValue("masterTicketId")) && !StringUtils.isEmpty(ctx.getStringValue("convertToInd")))
        {
            logger.error("Either select master ticket id or convert to individual");
            delegateResponse.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_FAILED_BULK_MODIFY,
                    "Either you can select a master ticket id or convert these tickets to individual tickets");
        }
    }


    /**
     * Updates the tickets based on the provided delegate context and captures the
     * response. This method is part of the ticket modification process, where changes are
     * applied to tickets and the outcomes are recorded.
     *
     * @param ctx The delegate context providing the necessary data for ticket updates.
     * @param delegateResponse The response object to capture the results of the ticket
     *            updates.
     *
     * @AIGeneratedComment.
     */
    private void updateTickets(DelegateContext ctx, DelegateResponse delegateResponse)
    {
        try
        {
            String[] tickets = ctx.getStringValue("ticketIds").replace("[", "").replace("]", "").split(",");
            Set<Long> ticketSet = new HashSet<>();
            for (String ticket1 : tickets)
            {
                if (!"undefined".equals(ticket1))
                {
                    UpdateHierarchyType(ticket1.trim(), ctx);
                    ticketSet.add(Long.valueOf(ticket1.trim()));
                    TicketHierarchy ticketHierarchy = TicketHierarchyLocalServiceUtil.getTicketHierarchy(Long.valueOf(ticket1.trim()));
                    if (ticketHierarchy.getIsRoot() == 1)
                    {
                        ticketSet.add(Long.valueOf(ticket1.trim()));
                        List<TicketHierarchy> childTicketHierarchyFromParentIndexList = TicketHierarchyUtil
                                .findByParentTicketIndex(Long.valueOf(ticket1.trim()), CompanyThreadLocal.getCompanyId());
                        for (TicketHierarchy hierarchy : childTicketHierarchyFromParentIndexList)
                        {
                            ticketSet.add(hierarchy.getTicketIndex());
                        }
                        List<TicketHierarchy> childTicketHierarchyFromRootIndexList = TicketHierarchyUtil
                                .findByRootTicketIndex(Long.valueOf(ticket1.trim()), CompanyThreadLocal.getCompanyId());
                        for (TicketHierarchy hierarchy : childTicketHierarchyFromRootIndexList)
                        {
                            ticketSet.add(hierarchy.getTicketIndex());
                        }
                    }
                    else
                    {
                        List<TicketHierarchy> ticketHierarchyObj = TicketHierarchyUtil.findByParentTicketIndex(Long.valueOf(ticket1.trim()),
                                CompanyThreadLocal.getCompanyId());
                        for (TicketHierarchy hierarchy : ticketHierarchyObj)
                        {
                            fetchTicketHierarchy(ticketSet, hierarchy);
                        }
                    }
                }
            }
            for (Long ticket : ticketSet)
            {
                TroubleTickets troubleTicket = TroubleTicketsLocalServiceUtil.getTroubleTickets(Long.valueOf(ticket));
                troubleTicket.setLastModify(new Date());
                if (!StringUtils.isEmpty(ctx.getStringValue("troubleTicketType")))
                    troubleTicket.setTroubleTicketType(ctx.getStringValue("troubleTicketType"));
                if (!StringUtils.isEmpty(ctx.getStringValue("masterTicketId")))
                    troubleTicket.setMasterTicketId(Integer.valueOf(ctx.getStringValue("masterTicketId")));
                if (!StringUtils.isEmpty(ctx.getStringValue("convertToInd")))
                    troubleTicket.setMasterTicketId(0);
                if (!StringUtils.isEmpty(ctx.getStringValue("ttCategoryIndex")))
                    troubleTicket.setTtCategoryIndex(Long.valueOf(ctx.getStringValue("ttCategoryIndex")));
                if (!StringUtils.isEmpty(ctx.getStringValue("ttSubCategoryIndex")))
                    troubleTicket.setTtSubCategoryIndex(Long.valueOf(ctx.getStringValue("ttSubCategoryIndex")));
                if (!StringUtils.isEmpty(ctx.getStringValue("priority")))
                    troubleTicket.setPriority(Integer.valueOf(ctx.getStringValue("priority")));
                if (!StringUtils.isEmpty(ctx.getStringValue("severity")))
                    troubleTicket.setSeverity(ctx.getStringValue("severity"));
                if (!StringUtils.isEmpty(ctx.getStringValue("userGroupIndex")))
                    troubleTicket.setUserGroupIndex(Long.valueOf(ctx.getStringValue("userGroupIndex")));
                if (!StringUtils.isEmpty(ctx.getStringValue("assignedAffiliateIndex")))
                    troubleTicket.setAssignedAffiliateIndex(Long.valueOf(ctx.getStringValue("assignedAffiliateIndex")));
                if (!StringUtils.isEmpty(ctx.getStringValue("ticketOwner")))
                    troubleTicket.setTicketOwner(ctx.getStringValue("ticketOwner"));
                if (!StringUtils.isEmpty(ctx.getStringValue("status")))
                {
                    troubleTicket.setStatus(Integer.valueOf(ctx.getStringValue("status")));
                    troubleTicket.setLastStatusUpdateTime(new Date());
                }
                if (!StringUtils.isEmpty(ctx.getStringValue("externalComments")))
                    troubleTicket.setExternalComments(ctx.getStringValue("externalComments"));
                if (!StringUtils.isEmpty(ctx.getStringValue("internalComments")))
                    troubleTicket.setInternalComments(ctx.getStringValue("internalComments"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField1")))
                    troubleTicket.setCustomField1(ctx.getStringValue("customField1"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField2")))
                    troubleTicket.setCustomField2(ctx.getStringValue("customField2"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField3")))
                    troubleTicket.setCustomField3(ctx.getStringValue("customField3"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField4")))
                    troubleTicket.setCustomField4(ctx.getStringValue("customField4"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField5")))
                    troubleTicket.setCustomField5(ctx.getStringValue("customField5"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField6")))
                    troubleTicket.setCustomField6(ctx.getStringValue("customField6"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField7")))
                    troubleTicket.setCustomField7(ctx.getStringValue("customField7"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField8")))
                    troubleTicket.setCustomField8(ctx.getStringValue("customField8"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField9")))
                    troubleTicket.setCustomField9(ctx.getStringValue("customField9"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField10")))
                    troubleTicket.setCustomField10(ctx.getStringValue("customField10"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField11")))
                    troubleTicket.setCustomField11(ctx.getStringValue("customField11"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField12")))
                    troubleTicket.setCustomField12(ctx.getStringValue("customField12"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField13")))
                    troubleTicket.setCustomField13(ctx.getStringValue("customField13"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField14")))
                    troubleTicket.setCustomField14(ctx.getStringValue("customField14"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField15")))
                    troubleTicket.setCustomField15(ctx.getStringValue("customField15"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField16")))
                    troubleTicket.setCustomField16(ctx.getStringValue("customField16"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField17")))
                    troubleTicket.setCustomField17(ctx.getStringValue("customField17"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField18")))
                    troubleTicket.setCustomField18(ctx.getStringValue("customField18"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField19")))
                    troubleTicket.setCustomField19(ctx.getStringValue("customField19"));
                if (!StringUtils.isEmpty(ctx.getStringValue("customField20")))
                    troubleTicket.setCustomField20(ctx.getStringValue("customField20"));
                sendBulkTicketUpdateNotification(troubleTicket);
                TroubleTicketsLocalServiceUtil.updateTroubleTickets(troubleTicket);
            }
        }
        catch (NumberFormatException | PortalException | SystemException e)
        {
            logger.error("Error while bulk modifiying the tickets", e);
            delegateResponse.setStatusKey(ctx.getOperationCode(), TroubleTicketErrorKeys.KEY_FAILED_TO_UPDATE_TICKET);
        }
    }


    /**
     * Sends out notifications in bulk for the updates made to trouble tickets. This
     * method is used when multiple tickets have been updated and a batch notification is
     * more efficient.
     *
     * @param troubleTicket The trouble ticket object containing the details of the ticket
     *            updates.
     *
     * @AIGeneratedComment.
     */
    private void sendBulkTicketUpdateNotification(TroubleTickets troubleTicket)
    {
        try
        {
            logger.info("ticket information for sendBulkTicketUpdateNotification ::" + troubleTicket);
            DelegateContext ctx = new DelegateContext();
            ctx.setValue("TROUBLETICKETS", troubleTicket);
            ctx.setValue("TROUBLETICKETINDEX", troubleTicket.getTroubleTicketIndex());
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(troubleTicket.getSubscriberIndex());
            SubscriberDetail subscriberDetail = SubscriberDetailLocalServiceUtil.getSubscriberDetail(troubleTicket.getSubscriberIndex());
            ctx.setValue("subscriberId", subscriber.getSubscriberId());
            ctx.setValue("CUSTOMERMAIL", subscriberDetail.getEmail());
            ctx.setValue("CUSTOMERMOBILE", subscriberDetail.getMobile());
            /**
             * A map to keep track of the ticket priorities. The key represents the ticket
             * identifier and the value represents the priority level. This map is used
             * for managing and sorting tickets based on their priority during processing.
             *
             * @AIGeneratedComment.
             */
            Map<String, String> ticketPriorityMap = new HashMap<String, String>();
            ticketPriorityMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "TTpriority");
            ctx.setValue("PRIORITY", ticketPriorityMap.get(String.valueOf(troubleTicket.getPriority())));
            ctx.setValue("SEVERITY", troubleTicket.getSeverity());
            ctx.setValue("CATEGORY", troubleTicket.getCategory());
            ctx.setValue("SUBCATEGORY", troubleTicket.getSubCategory());
            ctx.setValue("PROBLEMDESCRIPTION", troubleTicket.getProblemDescription());
            ctx.setValue("EXTERNALCOMMENTS", troubleTicket.getExternalComments());
            ctx.setValue("SYNOPSIS", troubleTicket.getSynopsis());
            /**
             * A map to keep track of the ticket statuses. The key represents the ticket
             * identifier and the value represents the status. This map is typically used
             * for quick lookups and updates of ticket statuses within the processing
             * logic.
             *
             * @AIGeneratedComment.
             */
            Map<String, String> ticketStatusMap = new HashMap<String, String>();
            ticketStatusMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "TTStatus");
            ctx.setValue("TROUBLETICKETSTATUS", ticketStatusMap.get(String.valueOf(troubleTicket.getStatus())));
            ctx.setValue("ASSIGNEDAFFILIATEMAIL", "");
            ctx.setValue("ASSIGNEDAFFILIATEMOBILE", "");
            if (Long.parseLong(troubleTicket.getTicketOwner()) > 0)
            {
                com.liferay.portal.kernel.model.User affUser = UserLocalServiceUtil.getUserById(Long.parseLong(troubleTicket.getTicketOwner()));
                ctx.setValue("OWNER", affUser.getScreenName());
                ctx.setValue("ASSIGNEDAFFILIATEMAIL", affUser.getEmailAddress());
                SystemUserExtended systemUserExtended = SystemUserExtendedLocalServiceUtil
                        .getSystemUserExtended(Long.parseLong(troubleTicket.getTicketOwner()));
                ctx.setValue("ASSIGNEDAFFILIATEMOBILE", systemUserExtended.getMobile());
            }
            ctx.setOperationCode("sendNotificationForBulkTicketUpdate");
            logger.info("-------sendNotificationForBulkTicketUpdate------------");
            DelegateResponse response = DelegateHandler.getInstance().process(ctx);
            logger.debug("Response:" + response.getStatusCode() + ">>" + response.getStatusMessage());
        }
        catch (PortalException | SystemException e)
        {
            logger.debug("Error sending the bulk notification ! " + e.getMessage());
        }
    }


    /**
     * Updates the hierarchy type of tickets based on the Trouble Ticket index. This
     * method is typically called to handle changes in ticket hierarchy when a ticket is
     * updated.
     *
     * @param TTIndex The index of the Trouble Ticket whose hierarchy type needs to be
     *            updated.
     * @param ctx The delegate context containing additional information required for
     *            processing.
     *
     * @AIGeneratedComment.
     */
    private void UpdateHierarchyType(String TTIndex, DelegateContext ctx)
    {
        logger.info("Updating the Hierarchy Type for Trouble Ticket index " + TTIndex);
        try
        {
            TroubleTickets troubleTicket = TroubleTicketsLocalServiceUtil.getTroubleTickets(Long.valueOf(TTIndex));
            if (ctx.containsKey("convertToInd") && ctx.getStringValue("convertToInd").equalsIgnoreCase("on"))
            {
                int cuurentType = troubleTicket.getHierarchyType();
                if (cuurentType != 0)
                {
                    troubleTicket.setHierarchyType(0);
                    DynamicQuery checkChildQuery = TroubleTicketsLocalServiceUtil.dynamicQuery()
                            .add(PropertyFactoryUtil.forName("masterTicketId").eq(Integer.valueOf(TTIndex)));
                    List<TroubleTickets> TTchilds = (List) TroubleTicketsLocalServiceUtil.dynamicQuery(checkChildQuery);
                    if (TTchilds.size() > 0)
                    {
                        for (TroubleTickets TTchild : TTchilds)
                        {
                            DynamicQuery childChildCountQuery = TroubleTicketsLocalServiceUtil.dynamicQuery()
                                    .add(PropertyFactoryUtil.forName("masterTicketId").eq(Integer.valueOf((int) (TTchild.getTroubleTicketIndex()))));
                            int childChildCount = TroubleTicketsLocalServiceUtil.dynamicQuery(childChildCountQuery).size();
                            TTchild.setHierarchyType(childChildCount == 0 ? 0 : 1);
                            TTchild.setMasterTicketId(0);
                        }
                    }
                }
                if (cuurentType == 2)
                {
                    TroubleTickets masterticket = TroubleTicketsLocalServiceUtil.getTroubleTickets(troubleTicket.getMasterTicketId());
                    DynamicQuery masterChildCountQuery = TroubleTicketsLocalServiceUtil.dynamicQuery()
                            .add(PropertyFactoryUtil.forName("masterTicketId").eq(troubleTicket.getMasterTicketId()));
                    int masterChildCount = TroubleTicketsLocalServiceUtil.dynamicQuery(masterChildCountQuery).size();
                    masterticket.setHierarchyType(masterChildCount == 1 ? 0 : 1);
                    troubleTicket.setMasterTicketId(0);
                }
            }
            else if (!StringUtils.isEmpty(ctx.getStringValue("masterTicketId")))
            {
                if (troubleTicket.getHierarchyType() == 2)
                {
                    TroubleTickets oldmasterticket = TroubleTicketsLocalServiceUtil
                            .getTroubleTickets(Long.valueOf(troubleTicket.getMasterTicketId()));
                    if (oldmasterticket.getHierarchyType() == 1)
                    {
                        DynamicQuery oldmasterChildCountQuery = TroubleTicketsLocalServiceUtil.dynamicQuery()
                                .add(PropertyFactoryUtil.forName("masterTicketId").eq(troubleTicket.getMasterTicketId()));
                        int oldmasterChildCount = TroubleTicketsLocalServiceUtil.dynamicQuery(oldmasterChildCountQuery).size();
                        oldmasterticket.setHierarchyType(oldmasterChildCount == 1 ? 0 : 1);
                        troubleTicket.setMasterTicketId(Integer.valueOf(ctx.getStringValue("masterTicketId")));
                    }
                }
                TroubleTickets newmasterticket = TroubleTicketsLocalServiceUtil.getTroubleTickets(Long.valueOf(ctx.getStringValue("masterTicketId")));
                troubleTicket.setHierarchyType(2);
                troubleTicket.setMasterTicketId(Integer.valueOf(ctx.getStringValue("masterTicketId")));
                if (newmasterticket.getHierarchyType() == 0)
                {
                    newmasterticket.setHierarchyType(1);
                }
            }
        }
        catch (NumberFormatException | PortalException | SystemException e)
        {
            logger.debug("Error while updating the Hierarchy Type ! " + e.getMessage());
        }
    }


    /**
     * Recursively fetches the entire hierarchy of tickets based on the provided ticket
     * set and hierarchy rules. This method is used to determine all related tickets that
     * might be affected by a change in one ticket.
     *
     * @param ticketSet The initial set of ticket IDs to start the hierarchy fetch from.
     * @param ticketH The ticket hierarchy rules to apply when fetching related tickets.
     * @return A set containing all ticket IDs in the hierarchy.
     *
     * @AIGeneratedComment.
     */
    private Set<Long> fetchTicketHierarchy(Set<Long> ticketSet, TicketHierarchy ticketH)
    {
        try
        {
            int i = 0;
            List<TicketHierarchy> IndexList = TicketHierarchyUtil.findByParentTicketIndex(ticketH.getTicketIndex(),
                    CompanyThreadLocal.getCompanyId());
            for (TicketHierarchy b : IndexList)
            {
                ticketSet.add(b.getTicketIndex());
                if (b.getIsParent() == 0)
                {
                    i++;
                    continue;
                }
                else if (IndexList.size() == i)
                {
                    break;
                }
                fetchTicketHierarchy(ticketSet, b);
            }
        }
        catch (SystemException e)
        {
            logger.error(e.getStackTrace());
        }
        return ticketSet;
    }
}