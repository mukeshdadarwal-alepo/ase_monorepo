/**
 * 
 */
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
 * @author alepo
 *
 */
public final class EscalateJobsProcessor
{

    private static Log logger = LogFactoryUtil.getLog(EscalateJobsProcessor.class);


    private EscalateJobsProcessor()
    {
    }


    public static EscalateJobsProcessor getInstance()
    {
        return new EscalateJobsProcessor();
    }


    public void processEscalationJobs()
    {
        List<Object> listOfEscalationJob = null;
        listOfEscalationJob = getPendingEscalationJobsList();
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
                    TroubleTickets ticket = TroubleTicketsLocalServiceUtil.updateTroubleTickets(troubleTicketsDB);
                    logger.info("Ticket auto-assign to user successfull." + ticket);
                    addAppliedEscalationRules(ticket.getTroubleTicketIndex(), escalationJob.getTroubleTicketEscalationRuleIndex());
                    logger.info("Add escalation rule in Applied TT Escalation schema.");
                    /*
                     * TroubleTicketsHistory history =
                     * TroubleTicketsLocalServiceUtil.getHistory(oldticketObj);
                     * TroubleTicketsHistoryLocalServiceUtil.addTroubleTicketsHistory(
                     * history); logger.debug("Ticket history logged.");
                     */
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
     * @param troubleTicketsDB
     * @param rule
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
     * @param troubleTicketsDB
     * @param rule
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
     * @param affiliateIndex
     * @return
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
                return getAffiliateToUpdateTroubleTicket(parentAffiliate.getAffiliateIndex());
            }
        }
        catch (PortalException | SystemException e)
        {
            logger.error(e);
        }
        return parentAffiliate;
    }


    private void addAppliedEscalationRules(long troubleTicketIndex, long troubleTicketEscalationRuleIndex) throws SystemException
    {
        long entityIndex = CounterLocalServiceUtil.increment(AppliedEscalationRule.class.getName());
        AppliedEscalationRule objAdd = AppliedEscalationRuleLocalServiceUtil.createAppliedEscalationRule(entityIndex);
        objAdd.setTroubleTicketIndex(troubleTicketIndex);
        objAdd.setEscalationRuleIndex(troubleTicketEscalationRuleIndex);
        AppliedEscalationRuleLocalServiceUtil.addAppliedEscalationRule(objAdd);
        logger.debug("Applied escalation added successfully : " + objAdd);
    }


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


    /*
     * private List<String> getAppliedEscalationRuleArrayList(long troubleTicketIndex)
     * throws SystemException { List<String> result = new ArrayList<String>(); int
     * appliedEscalationRuleCount =
     * AppliedEscalationRuleLocalServiceUtil.getAppliedEscalationRuleCount(
     * troubleTicketIndex); if (appliedEscalationRuleCount > 0) {
     * List<AppliedEscalationRule> findByTroubleTicketList =
     * AppliedEscalationRuleLocalServiceUtil.findByTroubleTicket(troubleTicketIndex); for
     * (AppliedEscalationRule applied : findByTroubleTicketList) {
     * result.add(String.valueOf(applied.getEscalationRuleIndex())); } } return result; }
     */
    private void sendNotification(TroubleTickets troubleTicketsDB, TroubleTickets oldticketObj)
    {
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
            Map<String, String> keyparamMap = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(troubleTicketsDB.getSubscriberIndex());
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