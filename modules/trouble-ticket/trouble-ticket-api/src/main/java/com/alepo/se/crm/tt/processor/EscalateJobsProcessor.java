package com.alepo.se.crm.tt.processor;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.reseller.model.AffiliateHierarchy;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliateHierarchyLocalServiceUtil;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.tt.model.AppliedEscalationRule;
import com.alepo.se.crm.tt.model.EscalationJob;
import com.alepo.se.crm.tt.model.TroubleTicketEscalationRule;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.service.AppliedEscalationRuleLocalServiceUtil;
import com.alepo.se.crm.tt.service.EscalationJobLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketEscalationRuleLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.alepo.se.workflow.handler.DelegateHandlerThreadLocal;
import com.alepo.se.workflow.handler.DelegateThreadObject;
import com.alepo.se.workflow.handler.DelegateContext;

import com.alepo.se.extension.service.SystemUserExtendedLocalServiceUtil;
import com.alepo.se.extension.service.UserGroupExtendedLocalServiceUtil;
import com.alepo.se.notification.service.NotificationServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateUtils;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.Subscriber;


/**
 * The EscalateJobsProcessor class is responsible for handling the escalation of jobs
 * within a system. It provides mechanisms to process jobs that need attention beyond
 * their normal workflow, such as overdue tasks or tasks that have failed certain
 * conditions. This class follows the singleton pattern to ensure that escalation logic is
 * centralized and consistent across the application.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public final class EscalateJobsProcessor
{

    private static Log logger = LogFactoryUtil.getLog(EscalateJobsProcessor.class);


    /**
     * Private constructor for EscalateJobsProcessor. This constructor is private to
     * prevent instantiation from outside the class, enforcing the singleton pattern. It
     * initializes any necessary resources or state needed by the processor.
     *
     * @AIGeneratedComment.
     */
    private EscalateJobsProcessor()
    {
    }


    /**
     * Retrieves the singleton instance of EscalateJobsProcessor. If the instance does not
     * exist, it is created and returned. This method ensures that only one instance of
     * EscalateJobsProcessor is active at any given time, following the singleton design
     * pattern.
     *
     * @return The singleton instance of EscalateJobsProcessor.
     *
     * @AIGeneratedComment.
     */
    public static EscalateJobsProcessor getInstance()
    {
        return new EscalateJobsProcessor();
    }


    /**
     * Processes jobs that require escalation. This method identifies jobs that have met
     * the criteria for escalation and performs the necessary actions to escalate them.
     * This may include notifying supervisors, reassigning tasks, or other escalation
     * procedures defined in the business logic.
     *
     * @AIGeneratedComment.
     */
    public void processEscalationJobs()
    {
        List<Object> listOfEscalationJob = null;
        listOfEscalationJob = getPendingEscalationJobsList();
        DelegateThreadObject threadObj = DelegateHandlerThreadLocal.getThreadObect();
        DelegateContext ctx = new DelegateContext();
        if (listOfEscalationJob == null || listOfEscalationJob.isEmpty())
        {
            logger.info("Current date pending escalation job request list is empty, skipping escalation batch operation.");
        }
        else
        {
            logger.info("List found : " + listOfEscalationJob);
            for (Object obj : listOfEscalationJob)
            {
                Long escalationJobIndex = Long.parseLong(obj.toString());
                logger.info("Escalation Job Index : " + escalationJobIndex);
                try
                {
                    EscalationJob escalationJob = EscalationJobLocalServiceUtil.getEscalationJob(escalationJobIndex);
                    TroubleTicketEscalationRule rule = TroubleTicketEscalationRuleLocalServiceUtil
                            .getTroubleTicketEscalationRule(escalationJob.getTroubleTicketEscalationRuleIndex());
                    TroubleTickets troubleTicketsDB = TroubleTicketsLocalServiceUtil.getTroubleTickets(escalationJob.getTroubleTicketIndex());
                    final TroubleTickets oldticketObj = (TroubleTickets) troubleTicketsDB.clone();
                    if (threadObj.getContext() == null)
                    {
                        ctx.setValue("oldTTObject", oldticketObj);
                        threadObj.setContext(ctx);
                    }
                    if (troubleTicketsDB.getAssignedAffiliateIndex() > 0)
                    {
                        AffiliateHierarchy affiliateHierarchy = AffiliateHierarchyLocalServiceUtil
                                .getAffiliateHierarchy(troubleTicketsDB.getAssignedAffiliateIndex());
                        if (affiliateHierarchy != null && affiliateHierarchy.getLevel() == 0)
                        {
                            logger.info(" since the ticket is assigned to the root affiliate so it can not be escalated further");
                            continue;
                        }
                    }
                    setTicketOwner(troubleTicketsDB, rule);
                    troubleTicketsDB.setLastModify(new Date());
                    logger.info("ticket to update after escalation : " + troubleTicketsDB);
                    ctx.setOperationCode("updateTroubleTicket");
                    TroubleTickets ticket = TroubleTicketsLocalServiceUtil.updateTroubleTickets(troubleTicketsDB);
                    ctx.setValue("modifiedValues", ticket);
                    threadObj.setContext(ctx);
                    logger.info("Ticket auto-assign to user successfull." + ticket);
                    addAppliedEscalationRules(ticket.getTroubleTicketIndex(), escalationJob.getTroubleTicketEscalationRuleIndex());
                    logger.info("Add escalation rule in Applied TT Escalation schema.");
                    sendNotification(ticket, oldticketObj);
                    logger.debug("Escalation email process for ticket has been done.");
                    updateEscalationJobWithNextEscalationRule(escalationJob, ticket);
                    logger.debug("Escalation job updated with next level of escalation.");
                }
                catch (PortalException | SystemException e)
                {
                    logger.error(e.getMessage());
                    logger.debug(e);
                }
            }
        }
    }


    /**
     * Sets the owner of a trouble ticket according to the specified escalation rule.
     *
     * @param troubleTicketsDB The trouble ticket whose owner is to be set.
     * @param rule The escalation rule that provides the criteria for setting the owner.
     *
     * @AIGeneratedComment.
     */
    private void setTicketOwner(TroubleTickets troubleTicketsDB, TroubleTicketEscalationRule rule)
    {
        boolean isAssignedToAffiliate = troubleTicketsDB.getAssignedAffiliateIndex() > 0;
        logger.info("ticket Assigned To Affiliate : " + isAssignedToAffiliate);
        if (isAssignedToAffiliate)
        {
            try
            {
                boolean isAllowSameLevelEscalationsForAffiliate = GetterUtil
                        .getBoolean(ConfUtil.getInstance().getKeyValue("Misc", "AllowSameLevelEscalationsForAffiliate", ""), false);
                Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(troubleTicketsDB.getAssignedAffiliateIndex());
                logger.info("is Allow Same Level Escalations For Affiliate : " + isAllowSameLevelEscalationsForAffiliate);
                String ttOwner = (StringUtils.isEmpty(troubleTicketsDB.getTicketOwner()) || "0".equals(troubleTicketsDB.getTicketOwner()))
                        ? ""
                        : troubleTicketsDB.getTicketOwner();
                String ticketOwnerOnEscalation = affiliate.getAssignTicketOnEscalationTo() > 0
                        ? String.valueOf(affiliate.getAssignTicketOnEscalationTo())
                        : "";
                if (!isAllowSameLevelEscalationsForAffiliate)
                {
                    logger.info(" Escalating the ticket in upward hierarchy ");
                    setTicketOwnerInUpwardHierarchy(troubleTicketsDB, rule);
                }
                else
                {
                    if (StringUtils.isEmpty(ttOwner))
                    {
                        logger.info(" Ticket owner is Empty ");
                        if (!StringUtils.isEmpty(ticketOwnerOnEscalation))
                        {
                            logger.info(" Ticket owner on Escalation is not Empty ");
                            troubleTicketsDB.setTicketOwner(ticketOwnerOnEscalation);
                        }
                        else
                        {
                            logger.info(" Ticket owner on Escalation is Empty ");
                            setTicketOwnerInUpwardHierarchy(troubleTicketsDB, rule);
                        }
                    }
                    else if (!StringUtils.isEmpty(ttOwner) && !StringUtils.isEmpty(ticketOwnerOnEscalation))
                    {
                        logger.info(" Ticket owner on Escalation and ttOwner is not Empty ");
                        if (ttOwner.equals(ticketOwnerOnEscalation))
                        {
                            logger.info(" Ticket owner on Escalation and ttOwner are Same ");
                            setTicketOwnerInUpwardHierarchy(troubleTicketsDB, rule);
                        }
                        else
                        {
                            logger.info(" Ticket owner on Escalation and ttOwner are Different ");
                            troubleTicketsDB.setTicketOwner(ticketOwnerOnEscalation);
                        }
                    }
                    else if (!StringUtils.isEmpty(ttOwner) && StringUtils.isEmpty(ticketOwnerOnEscalation))
                    {
                        logger.info(" Ticket owner on Escalation is Empty and ttOwner is not Empty ");
                        setTicketOwnerInUpwardHierarchy(troubleTicketsDB, rule);
                    }
                    else
                    {
                        logger.info(" Default Case ");
                    }
                }
            }
            catch (PortalException | SystemException e)
            {
                LogFactoryUtil.getLog(this.getClass()).error(e);
            }
        }
        else
        {
            logger.info(" the ticket is assigned to department so setting the owner as per rule. ");
            troubleTicketsDB.setTicketOwner(rule.getAutoAssignTo());
        }
    }


    /**
     * Sets the owner of a trouble ticket to an entity in the upward hierarchy based on
     * the escalation rule.
     *
     * @param troubleTicketsDB The trouble ticket to update.
     * @param rule The escalation rule that dictates the new owner.
     *
     * @AIGeneratedComment.
     */
    private void setTicketOwnerInUpwardHierarchy(TroubleTickets troubleTicketsDB, TroubleTicketEscalationRule rule)
    {
        Affiliates affiliateToUpdateWith = getAffiliateToUpdateTroubleTicket(troubleTicketsDB.getAssignedAffiliateIndex());
        if (null != affiliateToUpdateWith)
        {
            logger.info(" setting the ticket ownerIndex,assignedAffiliateIndex in the upward hierarchy ");
            troubleTicketsDB.setTicketOwner(String.valueOf(affiliateToUpdateWith.getAssignTicketOnEscalationTo()));
            troubleTicketsDB.setAssignedAffiliateIndex(affiliateToUpdateWith.getAffiliateIndex());
        }
    }


    /**
     * Retrieves the affiliate information necessary to update a trouble ticket.
     *
     * @param affiliateIndex The index of the affiliate to retrieve information for.
     * @return The affiliate object with the relevant details.
     *
     * @AIGeneratedComment.
     */
    private Affiliates getAffiliateToUpdateTroubleTicket(long affiliateIndex)
    {
        Affiliates parentAffiliate = null;
        try
        {
            parentAffiliate = AffiliatesLocalServiceUtil
                    .getAffiliates(AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(affiliateIndex).getParentAffiliateIndex());
            logger.info(" parent Affiliate : " + parentAffiliate);
            if (null != parentAffiliate && parentAffiliate.getAssignTicketOnEscalationTo() == 0)
            {
                logger.info(" Recursive call for parentAffiliate index " + parentAffiliate.getAffiliateIndex());
                long rootAffiliateIndex = parentAffiliate.getAffiliateIndex();
                if (AffiliateHierarchyLocalServiceUtil.getAffiliateHierarchy(rootAffiliateIndex).getParentAffiliateIndex() != 0)
                {
                    return getAffiliateToUpdateTroubleTicket(parentAffiliate.getAffiliateIndex());
                }
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.error(e);
        }
        return parentAffiliate;
    }


    /**
     * Records the application of an escalation rule to a trouble ticket by updating the
     * relevant data structures.
     *
     * @param troubleTicketIndex The index of the trouble ticket to which the rule was
     *            applied.
     * @param troubleTicketEscalationRuleIndex The index of the escalation rule that was
     *            applied.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    private void addAppliedEscalationRules(long troubleTicketIndex, long troubleTicketEscalationRuleIndex) throws SystemException
    {
        long entityIndex = CounterLocalServiceUtil.increment(AppliedEscalationRule.class.getName());
        AppliedEscalationRule objAdd = AppliedEscalationRuleLocalServiceUtil.createAppliedEscalationRule(entityIndex);
        objAdd.setTroubleTicketIndex(troubleTicketIndex);
        objAdd.setEscalationRuleIndex(troubleTicketEscalationRuleIndex);
        AppliedEscalationRuleLocalServiceUtil.addAppliedEscalationRule(objAdd);
        logger.debug("Applied escalation added successfully : " + objAdd);
    }


    /**
     * Updates an escalation job with the next applicable escalation rule based on the
     * current state of the trouble ticket.
     *
     * @param escalationJob The escalation job to update.
     * @param troubleTicketsDB The trouble ticket associated with the escalation job.
     *
     * @AIGeneratedComment.
     */
    private void updateEscalationJobWithNextEscalationRule(EscalationJob escalationJob, TroubleTickets troubleTicketsDB)
            throws SystemException, PortalException
    {
        List<TroubleTicketEscalationRule> listOfEscalationRule = TroubleTicketEscalationRuleLocalServiceUtil
                .getAppropriateEscalationRuleByCategoryAndSubCategory(troubleTicketsDB, troubleTicketsDB.getTtCategoryIndex(),
                        troubleTicketsDB.getTtSubCategoryIndex());
        if (listOfEscalationRule != null)
        {
            logger.info("Start update Escalation Job With Next Escalation Rule");
            logger.debug("Current Job " + escalationJob);
            for (TroubleTicketEscalationRule rule : listOfEscalationRule)
            {
                logger.debug("Rule : " + rule.getTroubleTicketEscalationRuleIndex());
                if (troubleTicketsDB.getAssignedAffiliateIndex() > 0)
                {
                    logger.debug("New Rule Found for affiliate : " + rule.getTroubleTicketEscalationRuleIndex());
                    escalationJob.setUpdateDate(new Date());
                    escalationJob.setEscalationDate(DateUtils.addHours(escalationJob.getEscalationDate(), rule.getEscalationTime()));
                    escalationJob.setTroubleTicketEscalationRuleIndex(rule.getTroubleTicketEscalationRuleIndex());
                    EscalationJob escalationJobDB = EscalationJobLocalServiceUtil.updateEscalationJob(escalationJob);
                    logger.info("Updated Escalation Job for Affiliate : " + escalationJobDB);
                    break;
                }
                else
                {
                    if (isGreaterEscalationTime(escalationJob, rule))
                    {
                        logger.debug("New Rule Found : " + rule.getTroubleTicketEscalationRuleIndex());
                        escalationJob.setUpdateDate(new Date());
                        escalationJob.setEscalationDate(DateUtils.addHours(troubleTicketsDB.getCreateDate(), rule.getEscalationTime()));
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
     * Checks if the escalation time for a given escalation job is greater than the time
     * defined in the escalation rule.
     *
     * @param escalationJob The escalation job to check.
     * @param rule The escalation rule to compare against.
     * @return True if the escalation time is greater, false otherwise.
     * @throws PortalException If a portal-specific error occurs.
     * @throws SystemException If a system-level error occurs.
     *
     * @AIGeneratedComment.
     */
    private boolean isGreaterEscalationTime(EscalationJob escalationJob, TroubleTicketEscalationRule rule) throws PortalException, SystemException
    {
        if (rule != null)
        {
            Date addHours = DateUtils.addHours(escalationJob.getCreateDate(), rule.getEscalationTime());
            if (addHours.after(new Date()))
            {
                return true;
            }
        }
        return false;
    }


    /**
     * Sends a notification based on the changes detected between the current trouble
     * ticket and the previous state of the trouble ticket.
     *
     * @param troubleTicketsDB The current state of the trouble ticket after updates.
     * @param oldticketObj The previous state of the trouble ticket before updates.
     *
     * @AIGeneratedComment.
     */
    private void sendNotification(TroubleTickets troubleTicketsDB, TroubleTickets oldticketObj)
    {
        // Initializes an ArrayList to store event identifiers.
        // This list is used to collect and manage events that occur during the execution
        // of
        // the program.
        // @AIGeneratedComment.
        List<String> eventList = new ArrayList<String>();
        try
        {
            if (troubleTicketsDB.getAssignedAffiliateIndex() > 0)
            {
                eventList.add("TICKET_ESCALATION_EMAIL_NOTIFICATION");
                eventList.add("TICKET_ESCALATION_SMS_NOTIFICATION");
                eventList.add("TICKET_ESCALATION_INAPP_NOTIFICATION");
            }
            else
            {
                eventList.add("TROUBLE_TICKET_ESCALATION_MAIL_USER");
            }
            // Initializes a TreeMap with case-insensitive order for storing
            // key-parameter pairs.
            // This map is used to maintain an ordered collection of parameters where
            // the key comparison is not case-sensitive.
            // @AIGeneratedComment.
            Map<String, String> keyparamMap = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
            Subscriber subscriber = null;
            if (troubleTicketsDB.getSubscriberIndex() != 0)
            {
                subscriber = SubscriberLocalServiceUtil.getSubscriber(troubleTicketsDB.getSubscriberIndex());
            }
            if (null != subscriber)
            {
                keyparamMap.put("userIndex", String.valueOf(subscriber.getSubscriberIndex()));
            }
            keyparamMap.put("troubleTicketIndex", String.valueOf(troubleTicketsDB.getTroubleTicketIndex()));
            if (troubleTicketsDB.getTicketOwner() != null)
            {
                keyparamMap.put("agentIndex", troubleTicketsDB.getTicketOwner());
            }
            if (oldticketObj.getTicketOwner() != null)
            {
                Long oldttOwner = Long.parseLong(oldticketObj.getTicketOwner());
                keyparamMap.put("OLDUSERFIRSTNAME", UserLocalServiceUtil.getUser(oldttOwner).getFirstName());
                keyparamMap.put("OLDUSERLASTNAME", UserLocalServiceUtil.getUser(oldttOwner).getLastName());
                keyparamMap.put("OLDAFFILIATENAME",
                        AffiliatesLocalServiceUtil.getAffiliates(oldticketObj.getAssignedAffiliateIndex()).getAffiliateName());
            }
            if (troubleTicketsDB.getUserGroupIndex() > 0)
            {
                keyparamMap.put("departmentEmail",
                        UserGroupExtendedLocalServiceUtil.getUserGroupExtended(troubleTicketsDB.getUserGroupIndex()).getEmail());
            }
            Long owner = Long.parseLong(troubleTicketsDB.getTicketOwner());
            keyparamMap.put("USERMOBILENUMBER", String.valueOf(SystemUserExtendedLocalServiceUtil.getSystemUserExtended(owner).getMobile()));
            logger.info("Escalation Key Map : " + keyparamMap);
            List<DataItem> dataItemsList = new ArrayList<DataItem>();
            for (Map.Entry<String, String> entry : keyparamMap.entrySet())
            {
                DataItem item = new DataItem();
                item.setKey(entry.getKey());
                item.setValue(String.valueOf(entry.getValue()));
                dataItemsList.add(item);
            }
            for (String eventName : eventList)
            {
                logger.info("Triggering event : " + eventName);
                TriggerRequest request = new TriggerRequest();
                request.setEventName(eventName);
                request.setSync(true);
                request.setPriority(4);;
                request.setDataItems(dataItemsList.toArray(new DataItem[dataItemsList.size()]));;
                TriggerRequest[] requestArr = new TriggerRequest[1];
                requestArr[0] = request;
                TriggerResponse[] responseArray = NotificationServiceUtil.trigger(requestArr);
                if (responseArray != null)
                {
                    logger.debug("Response array is: " + Arrays.toString(responseArray));
                    if (responseArray.length > 0)
                    {
                        if (responseArray[0].getStatusCode() == 102)
                        {
                            logger.debug("Event [" + eventName + "] successfully queued with following parametes [" + keyparamMap + "]");
                        }
                        else
                        {
                            logger.error("Event [" + eventName + "] failed. Parametes passed [" + keyparamMap + "]");
                        }
                    }
                }
            }
        }
        catch (SystemException e)
        {
            logger.debug("Error occured while sending mail" + e.getMessage());
            logger.debug(e);
        }
        catch (PortalException e)
        {
            logger.debug("Error occured while sending mail" + e.getMessage());
            logger.debug(e);
        }
    }


    /**
     * Retrieves a list of pending escalation jobs that need to be processed. This method
     * is intended to be used internally to manage and process jobs that have not yet been
     * escalated.
     *
     * @return A list of pending escalation job objects.
     *
     * @AIGeneratedComment.
     */
    private List<Object> getPendingEscalationJobsList()
    {
        List<Object> pendingEscalationJobsList = new ArrayList<Object>();
        try
        {
            String queryId = "PENDINGESCALATIONJOBS.LIST";
            String query = SqlQueriesUtil.getInstance().getQuery(queryId);
            logger.debug("Executing Query : " + queryId + " : " + query);
            pendingEscalationJobsList = CustomQueryLocalServiceUtil.queryResultSet(query, 1000);
        }
        catch (Exception ex)
        {
            logger.error(ex.getMessage());
            logger.debug(ex);
        }
        return pendingEscalationJobsList;
    }
}