package com.alepo.se.crm.tt.service.impl;

import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.tt.exception.NoSuchEscalationJobException;
import com.alepo.se.crm.tt.model.EscalationJob;
import com.alepo.se.crm.tt.model.TroubleTicketEscalationRule;
import com.alepo.se.crm.tt.model.TroubleTicketSubcategory;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.model.TroubleTicketsHistory;
import com.alepo.se.crm.tt.model.impl.TroubleTicketsHistoryImpl;
import com.alepo.se.crm.tt.service.EntityLocksLocalServiceUtil;
import com.alepo.se.crm.tt.service.EscalationJobLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketEscalationRuleLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsHistoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.alepo.se.crm.tt.service.base.TroubleTicketsLocalServiceBaseImpl;
import com.alepo.se.crm.tt.utils.TroubleTicketUtil;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateUtils;
import org.osgi.service.component.annotations.Component;


/**
 * Provides the local service implementation for managing trouble tickets.
 *
 * This class implements the business logic for adding, updating, and retrieving trouble
 * tickets within the system. It serves as a bridge between the data layer and the
 * presentation layer, ensuring business rules are enforced.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@Component(property = "model.class.name=com.alepo.se.crm.tt.model.TroubleTickets", service = AopService.class)
public class TroubleTicketsLocalServiceImpl extends TroubleTicketsLocalServiceBaseImpl
{

    private static final Log logger = LogFactoryUtil.getLog(TroubleTicketsLocalServiceImpl.class);


    /**
     * Adds a new trouble ticket to the system. This method persists a new trouble ticket
     * in the database and may trigger additional processes such as notifications or
     * assignment to an affiliate.
     *
     * @param troubleTicket The trouble ticket to be added to the system.
     * @return The trouble ticket that was added, with updated information (e.g., ID,
     *         status).
     * @throws SystemException if there is an issue with the underlying system during the
     *             add operation.
     *
     * @AIGeneratedComment.
     */
    public TroubleTickets addTroubleTickets(TroubleTickets troubleTicket) throws SystemException
    {
        TroubleTickets ticket = null;
        try
        {
            String userId = UserObjectThreadLocal.getObject().getUser().getScreenName();
            if (userId.equalsIgnoreCase(DelegateContext.WSRC_SUBSYSTEM))
            {
                try
                {
                    Subscriber u = SubscriberLocalServiceUtil.getSubscriber(troubleTicket.getSubscriberIndex());
                    userId = u.getSubscriberId();
                }
                catch (Exception e)
                {
                    LogFactoryUtil.getLog(this.getClass()).error(e);
                }
            }
            DynamicQuery subcategoryQuery = TroubleTicketSubcategoryLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("ttCategoryIndex").eq(troubleTicket.getTtCategoryIndex()))
                    .add(PropertyFactoryUtil.forName("ttSubcategoryIndex").eq(troubleTicket.getTtSubCategoryIndex()));
            List<Object> subcategoryList = TroubleTicketSubcategoryLocalServiceUtil.dynamicQuery(subcategoryQuery);
            if (subcategoryList.size() > 0)
            {
                setAssignedAffiliate(troubleTicket, (TroubleTicketSubcategory) subcategoryList.get(0));
                // Updating sub category index if 0
                if (troubleTicket.getTtSubCategoryIndex() == 0)
                {
                    troubleTicket.setTtSubCategoryIndex(((TroubleTicketSubcategory) subcategoryList.get(0)).getTtSubcategoryIndex());
                }
                // Updating priority if 0
                if (troubleTicket.getPriority() == 0)
                {
                    troubleTicket.setPriority(GetterUtil.getInteger(((TroubleTicketSubcategory) subcategoryList.get(0)).getTtSubcategoryPriority()));
                }
                // Updating TicketDueDate if null
                if (troubleTicket.getTicketDueDate() == null)
                {
                    Calendar cal = Calendar.getInstance();
                    cal.add(Calendar.HOUR, ((TroubleTicketSubcategory) subcategoryList.get(0)).getEstimatedHoursToClose());
                    troubleTicket.setTicketDueDate(cal.getTime());
                }
                // Updating TicketDueDate if null
                if (StringUtils.isEmpty(troubleTicket.getSeverity()))
                {
                    troubleTicket.setSeverity(((TroubleTicketSubcategory) subcategoryList.get(0)).getTtSubcategorySeverity());
                }
            }
            else
            {
                LogFactoryUtil.getLog(this.getClass()).warn("It seems that there is no category with specified index.");
            }
            troubleTicket.setCreatedBy(userId);
            troubleTicket.setCreateDate(new Date());
            troubleTicket.setLastModify(new Date());
            TroubleTicketsHistory history = getHistory(troubleTicket);
            ticket = super.addTroubleTickets(troubleTicket);
            TroubleTicketsHistoryLocalServiceUtil.addTroubleTicketsHistory(history);
            createEscalationJob(ticket);
        }
        catch (RuntimeException e)
        {
            LogFactoryUtil.getLog(this.getClass()).error(e);
        }
        catch (Exception e)
        {
            LogFactoryUtil.getLog(this.getClass()).error(e);
        }
        return ticket;
    }


    /**
     * Assigns an affiliate to the provided trouble ticket based on the trouble ticket
     * subcategory. This method is used internally to set the appropriate affiliate
     * responsible for handling the ticket after it has been categorized.
     *
     * @param troubleTicket The trouble ticket to which an affiliate will be assigned.
     * @param troubleTicketSubcategory The subcategory of the trouble ticket used to
     *            determine the affiliate.
     *
     * @AIGeneratedComment.
     */
    private void setAssignedAffiliate(TroubleTickets troubleTicket, TroubleTicketSubcategory troubleTicketSubcategory)
            throws PortalException, SystemException
    {
        String userId = UserObjectThreadLocal.getObject().getUser().getScreenName();
        if (troubleTicket.getTtSubCategoryIndex() != 0)
        {
            troubleTicketSubcategory = TroubleTicketSubcategoryLocalServiceUtil.getTroubleTicketSubcategory(troubleTicket.getTtSubCategoryIndex());
        }
        if (!userId.equalsIgnoreCase(DelegateContext.WSRC_SUBSYSTEM) || !troubleTicketSubcategory.getAssignToAffiliate())
        {
            return;
        }
        long affIndex = SubscriberDetailLocalServiceUtil.getSubscriberDetail(troubleTicket.getSubscriberIndex()).getAffiliateIndex();
        if (affIndex != 0l)
        {
            troubleTicket.setAssignedAffiliateIndex(affIndex);
            troubleTicket.setUserGroupIndex(0);
        }
    }


    /**
     * Creates an escalation job for a new or updated trouble ticket that requires
     * escalation.
     *
     * @param ticket The trouble ticket for which an escalation job should be created.
     * @throws SystemException if there is an error during the creation of the escalation
     *             job.
     *
     * @AIGeneratedComment.
     */
    private void createEscalationJob(TroubleTickets ticket) throws SystemException
    {
        long categoryIndex = ticket.getTtCategoryIndex();
        long subCategoryIndex = ticket.getTtSubCategoryIndex();
        List<TroubleTicketEscalationRule> listOfEscalationRule = TroubleTicketEscalationRuleLocalServiceUtil
                .getAppropriateEscalationRuleByCategoryAndSubCategory(ticket, categoryIndex, subCategoryIndex);
        if (listOfEscalationRule != null && !CollectionUtils.isEmpty(listOfEscalationRule))
        {
            TroubleTicketEscalationRule ruleObj = listOfEscalationRule.get(0);
            EscalationJob escalationJob = EscalationJobLocalServiceUtil
                    .createEscalationJob(CounterLocalServiceUtil.increment(EscalationJob.class.getName()));
            escalationJob.setTroubleTicketIndex(ticket.getTroubleTicketIndex());
            escalationJob.setCreateDate(ticket.getCreateDate());
            escalationJob.setCreatedBy(ticket.getCreatedBy());
            escalationJob.setUpdateDate(ticket.getCreateDate());
            escalationJob.setEscalationDate(DateUtils.addHours(ticket.getCreateDate(), ruleObj.getEscalationTime()));
            escalationJob.setTroubleTicketEscalationRuleIndex(ruleObj.getTroubleTicketEscalationRuleIndex());
            EscalationJob escalationJobDB = EscalationJobLocalServiceUtil.addEscalationJob(escalationJob);
            logger.info("Escalation Job : " + escalationJobDB);
        }
    }


    /**
     * Updates the escalation job for a trouble ticket if there have been changes to the
     * ticket that affect escalation.
     *
     * @param ticket The updated trouble ticket.
     * @param oldticketObj The original trouble ticket before the update.
     * @throws SystemException if there is an error during the update of the escalation
     *             job.
     *
     * @AIGeneratedComment.
     */
    private void updateEscalationJob(TroubleTickets ticket, TroubleTickets oldticketObj) throws SystemException
    {
        try
        {
            if (2 != ticket.getStatus() || 99 != ticket.getStatus())
            {
                updateJobByCategoryOrSubCategoryChange(ticket, oldticketObj);
            }
            if (2 == ticket.getStatus() || 99 == ticket.getStatus())
            {
                logger.info("Ticket status change to Resolved or Closed.");
                EscalationJob escalationJob = EscalationJobLocalServiceUtil.findByTrroubleTicket(ticket.getTroubleTicketIndex());
                if (escalationJob != null)
                {
                    logger.info("Remove Escalation Job on Ticket Resolved or Closed : " + escalationJob);
                    EscalationJobLocalServiceUtil.deleteEscalationJob(escalationJob);
                }
            }
        }
        catch (NoSuchEscalationJobException nSExp)
        {
            LogFactoryUtil.getLog(this.getClass()).error(nSExp);
        }
        catch (NullPointerException e)
        {
            LogFactoryUtil.getLog(this.getClass()).error(e);
        }
    }


    /**
     * Updates jobs associated with a trouble ticket when its category or subcategory has
     * changed.
     *
     * @param ticket The trouble ticket with the updated category or subcategory.
     * @param oldticketObj The original trouble ticket before the update.
     *
     * @AIGeneratedComment.
     */
    private void updateJobByCategoryOrSubCategoryChange(TroubleTickets ticket, TroubleTickets oldticketObj)
            throws SystemException, NoSuchEscalationJobException
    {
        DelegateContext context = DelegateHandlerThreadLocal.getThreadObect().getContext();
        context.setValue("modifiedValues", ticket);
        context.setOperationCode("updateTroubleTicket");
        String modifiedValues = context.getKeyparamMap().get("modifiedValues").toString();
        boolean updateTTFlag = (modifiedValues.contains("ttSubCategoryIndex") || (modifiedValues.contains("ttCategoryIndex")))
                && context.getOperationCode().equalsIgnoreCase("updateTroubleTicket");
        logger.info("updateTTFlag  : " + updateTTFlag);
        if ((oldticketObj.getTtCategoryIndex() != ticket.getTtCategoryIndex()
                || oldticketObj.getTtSubCategoryIndex() != ticket.getTtSubCategoryIndex()) || updateTTFlag)
        {
            List<TroubleTicketEscalationRule> listOfEscalationRule = TroubleTicketEscalationRuleLocalServiceUtil
                    .getAppropriateEscalationRuleByCategoryAndSubCategory(ticket, ticket.getTtCategoryIndex(), ticket.getTtSubCategoryIndex());
            if (listOfEscalationRule != null && !listOfEscalationRule.isEmpty())
            {
                logger.info("Update Escalation Job With Next Escalation Rule");
                EscalationJob escalationJob = EscalationJobLocalServiceUtil.findByTrroubleTicket(ticket.getTroubleTicketIndex());
                for (TroubleTicketEscalationRule rule : listOfEscalationRule)
                {
                    Date addHours = DateUtils.addHours(ticket.getCreateDate(), rule.getEscalationTime());
                    logger.info("Add Hours : " + addHours);
                    logger.info("New Date : " + new Date());
                    if (addHours.after(new Date()))
                    {
                        logger.info("New Rule Found : " + rule.getTroubleTicketEscalationRuleIndex());
                        escalationJob.setUpdateDate(new Date());
                        escalationJob.setEscalationDate(addHours);
                        escalationJob.setTroubleTicketEscalationRuleIndex(rule.getTroubleTicketEscalationRuleIndex());
                        EscalationJob escalationJobDB = EscalationJobLocalServiceUtil.updateEscalationJob(escalationJob);
                        logger.info("Updated Escalation Job : " + escalationJobDB);
                        break;
                    }
                }
            }
        }
    }


    /**
     * Retrieves a trouble ticket from the system using its unique index.
     *
     * @param troubleTicketIndex The index of the trouble ticket to retrieve.
     * @return The trouble ticket object if found, otherwise null.
     * @throws PortalException if the trouble ticket cannot be found.
     * @throws SystemException if there is a system error during the retrieval process.
     *
     * @AIGeneratedComment.
     */
    public TroubleTickets getTroubleTickets(long troubleTicketIndex) throws PortalException, SystemException
    {
        return super.getTroubleTickets(troubleTicketIndex);
    }


    /**
     * Updates the details of an existing trouble ticket in the system.
     *
     * @param troubleTicket The trouble ticket object containing the updated information.
     * @return The trouble ticket object after the update operation.
     * @throws SystemException if there is an error during the update process.
     *
     * @AIGeneratedComment.
     */
    @Override
    public TroubleTickets updateTroubleTickets(TroubleTickets troubleTicket) throws SystemException
    {
        TroubleTicketUtil.getInstance().getkeyDifference(troubleTicket);
        if (troubleTicket.getOldStatus() != troubleTicket.getStatus())
        {
            LogFactoryUtil.getLog(this.getClass())
                    .debug("Status is changes [ OldStatus: " + troubleTicket.getOldStatus() + ", newStatus: " + troubleTicket.getStatus());
            troubleTicket.setLastStatusUpdateTime(new Date());
        }
        troubleTicket.setLastModify(new Date());
        DynamicQuery ticketDynamicQuery = TroubleTicketsLocalServiceUtil.dynamicQuery()
                .add(PropertyFactoryUtil.forName("troubleTicketIndex").eq(troubleTicket.getTroubleTicketIndex()));
        List<TroubleTickets> oldTicketList = (List) TroubleTicketsLocalServiceUtil.dynamicQuery(ticketDynamicQuery);
        TroubleTickets oldticketObj = (TroubleTickets) oldTicketList.get(0).clone();
        TroubleTickets ticket = super.updateTroubleTickets(troubleTicket);
        logger.info("oldticketObj " + oldticketObj);
        logger.info("ticket " + ticket);
        updateEscalationJob(ticket, oldticketObj);
        TroubleTicketsHistory history = getHistory(ticket);
        TroubleTicketsHistoryLocalServiceUtil.addTroubleTicketsHistory(history);
        try
        {
            EntityLocksLocalServiceUtil.deleteEntityLocks(TroubleTickets.class.getName(), troubleTicket.getTroubleTicketIndex());
        }
        catch (Exception e)
        {
            logger.warn("No lock present on the TroubleTickets entity for TroubleTicketIndex" + troubleTicket.getTroubleTicketIndex());
        }
        return ticket;
    }


    /**
     * Updates the hierarchy type of a given trouble ticket.
     *
     * @param troubleTicket The trouble ticket object with updated hierarchy type
     *            information.
     * @return The updated trouble ticket object reflecting the new hierarchy type.
     *
     * @AIGeneratedComment.
     */
    public TroubleTickets updateTicketHierarchyType(TroubleTickets troubleTicket)
    {
        return super.updateTroubleTickets(troubleTicket);
    }


    /**
     * Retrieves the history of a given trouble ticket.
     *
     * @param troubleTicket The trouble ticket object for which history is to be
     *            retrieved.
     * @return The history of the specified trouble ticket.
     *
     * @AIGeneratedComment.
     */
    public TroubleTicketsHistory getHistory(TroubleTickets troubleTicket)
    {
        TroubleTicketsHistory history = new TroubleTicketsHistoryImpl();
        String userId = null;
        try
        {
            Map<String, Method> ticketMethod = UIHelper.getGetterMethodsFromObject(troubleTicket);
            Map<String, Method> ticketHistoryMethod = AjaxHelper.getSetterMethods(TroubleTicketsHistory.class);
            for (Entry<String, Method> e : ticketMethod.entrySet())
            {
                try
                {
                    if (!e.getKey().equalsIgnoreCase("primaryKey") && ticketHistoryMethod.get(e.getKey()) != null)
                    {
                        history.getClass().getMethod(ticketHistoryMethod.get(e.getKey()).getName(), e.getValue().getReturnType()).invoke(history,
                                e.getValue().invoke(troubleTicket));
                    }
                }
                catch (Exception ex)
                {
                    LogFactoryUtil.getLog(this.getClass()).debug("Failed to Invoke Method: " + e.getKey() + "[" + ex.getMessage() + "]");
                }
            }
            if (UserObjectThreadLocal.getObject() != null)
            {
                userId = UserObjectThreadLocal.getObject().getUser().getScreenName();
            }
            else
            {
                userId = troubleTicket.getTicketOwner();
            }
            if (userId.equalsIgnoreCase(DelegateContext.WSRC_SUBSYSTEM))
            {
                try
                {
                    Subscriber u = SubscriberLocalServiceUtil.getSubscriber(troubleTicket.getSubscriberIndex());
                    userId = u.getSubscriberId();
                }
                catch (Exception e)
                {
                }
            }
            history.setHistoryDate(new Date());
            history.setUpdatedBy(userId);
        }
        catch (Exception e)
        {
            LogFactoryUtil.getLog(this.getClass()).error(e);
        }
        return history;
    }


    /**
     * Retrieves the total count of trouble tickets for a specific subscriber regardless
     * of status.
     *
     * @param subscriberIndex The index of the subscriber whose total ticket count is
     *            being queried.
     * @return The total count of trouble tickets for the subscriber.
     *
     * @AIGeneratedComment.
     */
    public Integer getTroubleTicketCount(long subscriberIndex)
    {
        return getTroubleTicketCount(subscriberIndex, -1);
    }


    /**
     * Retrieves the count of trouble tickets for a specific subscriber filtered by
     * status.
     *
     * @param subscriberIndex The index of the subscriber whose tickets are being queried.
     * @param status The status filter for counting trouble tickets.
     * @return The count of trouble tickets matching the subscriber index and status.
     *
     * @AIGeneratedComment.
     */
    public Integer getTroubleTicketCount(long subscriberIndex, int status)
    {
        try
        {
            DynamicQuery query = TroubleTicketsLocalServiceUtil.dynamicQuery();
            query.add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex));
            if (status != -1)
            {
                query.add(PropertyFactoryUtil.forName("status").eq(status));
            }
            query.setProjection(ProjectionFactoryUtil.count("troubleTicketIndex"));
            List<Object> list = TroubleTicketsLocalServiceUtil.dynamicQuery(query);
            if (list != null)
            {
                return (Integer) list.get(0);
            }
        }
        catch (Exception ex)
        {
            logger.error(ex);
        }
        return 0;
    }


    /**
     * Retrieves the count of open trouble tickets for a specific subscriber.
     *
     * @param subscriberIndex The index of the subscriber to query for open trouble
     *            tickets.
     * @return The number of open trouble tickets associated with the subscriber.
     *
     * @AIGeneratedComment.
     */
    public Integer getOpenTroubleTicketCountOfSubscriber(long subscriberIndex)
    {
        try
        {
            DynamicQuery query = TroubleTicketsLocalServiceUtil.dynamicQuery();
            query.add(PropertyFactoryUtil.forName("subscriberIndex").eq(subscriberIndex));
            query.add(PropertyFactoryUtil.forName("status").ne(99));
            query.setProjection(ProjectionFactoryUtil.count("troubleTicketIndex"));
            List<Object> list = TroubleTicketsLocalServiceUtil.dynamicQuery(query);
            if (list != null && !list.isEmpty())
            {
                return (Integer) list.get(0);
            }
        }
        catch (SystemException sysExcp)
        {
            logger.debug(sysExcp.getCause());
            logger.error("Unable to fetch trouble ticket open count : " + sysExcp);
        }
        return 0;
    }
}
