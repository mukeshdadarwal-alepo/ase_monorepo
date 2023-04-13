/**
 * 
 */
package com.alepo.se.crm.tt.processor;

import com.alepo.notification.processors.vo.DataItem;
import com.alepo.notification.processors.vo.TriggerRequest;
import com.alepo.notification.processors.vo.TriggerResponse;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.tt.model.AppliedEscalationRule;
import com.alepo.se.crm.tt.model.EscalationJob;
import com.alepo.se.crm.tt.model.TroubleTicketEscalationRule;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.service.AppliedEscalationRuleLocalServiceUtil;
import com.alepo.se.crm.tt.service.EscalationJobLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketEscalationRuleLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.alepo.se.notification.service.NotificationServiceUtil;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.lang.time.DateUtils;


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
                    // final TroubleTickets oldticketObj = (TroubleTickets)
                    // troubleTicketsDB.clone();
                    troubleTicketsDB.setTicketOwner(rule.getAutoAssignTo());
                    troubleTicketsDB.setLastModify(new Date());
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
                    sendNotification(ticket);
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
                .getEscalationRuleByCategoryAndSubCategory(troubleTicketsDB.getTtCategoryIndex(), troubleTicketsDB.getTtSubCategoryIndex());
        if (listOfEscalationRule != null)
        {
            logger.info("Start update Escalation Job With Next Escalation Rule");
            logger.debug("Current Job " + escalationJob);
            for (TroubleTicketEscalationRule rule : listOfEscalationRule)
            {
                logger.debug("Rule : " + rule.getTroubleTicketEscalationRuleIndex());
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
    private void sendNotification(TroubleTickets troubleTicketsDB)
    {
        String eventName = "TROUBLE_TICKET_ESCALATION_MAIL_USER";
        try
        {
            Map<String, String> keyparamMap = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
            Subscriber subscriber = SubscriberLocalServiceUtil.getSubscriber(troubleTicketsDB.getSubscriberIndex());
            keyparamMap.put("userIndex", String.valueOf(subscriber.getSubscriberIndex()));
            keyparamMap.put("troubleTicketIndex", String.valueOf(troubleTicketsDB.getTroubleTicketIndex()));
            if (troubleTicketsDB.getTicketOwner() != null)
            {
                keyparamMap.put("agentIndex", troubleTicketsDB.getTicketOwner());
            }
            // TODO:CRM - fix this mail issue
            // keyparamMap.put("departmentEmail",
            // UserGroupExtendedLocalServiceUtil.getUserGroupExtended(troubleTicketsDB.getUserGroupIndex()).getEmail());
            logger.info("Escalation Key Map : " + keyparamMap);
            try
            {
                TriggerRequest[] requestArray = new TriggerRequest[1];
                TriggerRequest triggerReq = new TriggerRequest();
                triggerReq.setEventName(String.valueOf(eventName));
                triggerReq.setPriority(4);
                triggerReq.setTimeToLive(0L);
                triggerReq.setSync(false);
                List<DataItem> dataItemsList = new ArrayList<DataItem>();
                for (Map.Entry<String, String> entry : keyparamMap.entrySet())
                {
                    DataItem item = new DataItem();
                    item.setKey(entry.getKey());
                    item.setValue(String.valueOf(entry.getValue()));
                    dataItemsList.add(item);
                }
                triggerReq.setDataItems(dataItemsList.toArray(new DataItem[dataItemsList.size()]));
                requestArray[0] = triggerReq;
                TriggerResponse[] responseArray = NotificationServiceUtil.trigger(requestArray);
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
            catch (RuntimeException e)
            {
                logger.error("Initiating Event [" + eventName + "] Failed", e);
            }
            catch (Exception e)
            {
                logger.error("Initiating Event [" + eventName + "] Failed", e);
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