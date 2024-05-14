/**
 * Copyright (c) 2000-present Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation;
 * either version 2.1 of the License, or (at your option) any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 * PARTICULAR PURPOSE. See the GNU Lesser General Public License for more details.
 */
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
 * The implementation of the trouble tickets local service.
 *
 * <p>
 * All custom service methods should be put in this class. Whenever methods are added,
 * rerun ServiceBuilder to copy their definitions into the
 * <code>com.alepo.se.crm.tt.service.TroubleTicketsLocalService</code> interface.
 *
 * <p>
 * This is a local service. Methods of this service will not have security checks based on
 * the propagated JAAS credentials because this service can only be accessed from within
 * the same VM.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TroubleTicketsLocalServiceBaseImpl
 */
@Component(property = "model.class.name=com.alepo.se.crm.tt.model.TroubleTickets", service = AopService.class)
public class TroubleTicketsLocalServiceImpl extends TroubleTicketsLocalServiceBaseImpl
{

    private static final Log logger = LogFactoryUtil.getLog(TroubleTicketsLocalServiceImpl.class);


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
     * @param ticket
     * @param oldticketObj
     * @throws SystemException
     * @throws NoSuchEscalationJobException
     */
    private void updateJobByCategoryOrSubCategoryChange(TroubleTickets ticket, TroubleTickets oldticketObj)
            throws SystemException, NoSuchEscalationJobException
    {
        DelegateContext context = DelegateHandlerThreadLocal.getThreadObect().getContext();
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


    public TroubleTickets getTroubleTickets(long troubleTicketIndex) throws PortalException, SystemException
    {
        return super.getTroubleTickets(troubleTicketIndex);
    }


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
    * Updates the hierarchy type of an existing trouble ticket.
    *
    * @param troubleTicket The {@code TroubleTickets} object containing the updated hierarchy type information.
    * @return The updated {@code TroubleTickets} object after the hierarchy type has been modified.
    */
    public TroubleTickets updateTicketHierarchyType(TroubleTickets troubleTicket)
    {
        return super.updateTroubleTickets(troubleTicket);
    }
    
    public TroubleTicketsHistory getHistory(TroubleTickets troubleTicket)
    {
        TroubleTicketsHistory history = new TroubleTicketsHistoryImpl();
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


    public Integer getTroubleTicketCount(long subscriberIndex)
    {
        return getTroubleTicketCount(subscriberIndex, -1);
    }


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
     * This method return subscriber trouble ticket open count.
     * 
     * @param subscriberIndex
     * @return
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
