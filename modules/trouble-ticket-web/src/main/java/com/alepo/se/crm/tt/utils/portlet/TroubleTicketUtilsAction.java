/*
 * Alepo Copyright
 */
package com.alepo.se.crm.tt.utils.portlet;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.InventoryType;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.InventoryTypeLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberDetailLocalServiceUtil;
import com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil;
import com.alepo.se.crm.tt.constants.TroubleTicketErrorKeys;
import com.alepo.se.crm.tt.exception.NoSuchEscalationJobException;
import com.alepo.se.crm.tt.model.AppliedEscalationRule;
import com.alepo.se.crm.tt.model.EntityLocks;
import com.alepo.se.crm.tt.model.EscalationJob;
import com.alepo.se.crm.tt.model.TTReplyDept;
import com.alepo.se.crm.tt.model.TTStandardReply;
import com.alepo.se.crm.tt.model.TTSubcategoryDept;
import com.alepo.se.crm.tt.model.TicketAttachments;
import com.alepo.se.crm.tt.model.TroubleTicketSubcategory;
import com.alepo.se.crm.tt.model.TroubleTickets;
import com.alepo.se.crm.tt.model.TroubleTicketsHistory;
import com.alepo.se.crm.tt.service.AppliedEscalationRuleLocalServiceUtil;
import com.alepo.se.crm.tt.service.EntityLocksLocalServiceUtil;
import com.alepo.se.crm.tt.service.EscalationJobLocalServiceUtil;
import com.alepo.se.crm.tt.service.TTReplyDeptLocalServiceUtil;
import com.alepo.se.crm.tt.service.TTStandardReplyLocalServiceUtil;
import com.alepo.se.crm.tt.service.TTSubcategoryDeptLocalServiceUtil;
import com.alepo.se.crm.tt.service.TicketAttachmentsLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketSubcategoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsHistoryLocalServiceUtil;
import com.alepo.se.crm.tt.service.TroubleTicketsLocalServiceUtil;
import com.alepo.se.extension.constants.RoleBasedAccessConstants;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.utils.user.UserObjectThreadLocal;
import com.alepo.se.utils.user.UserThreadObject;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;

import com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.UserGroup;
import com.liferay.portal.kernel.service.UserGroupLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;

import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;

import com.alepo.se.crm.subscriber.model.Subscriber;
import com.alepo.se.crm.subscriber.model.SubscriberDetail;


public class TroubleTicketUtilsAction extends GenericCRUDPortlet
{

    protected static final Log logger = LogFactoryUtil.getLog(TroubleTicketUtilsAction.class);


    // code to check Acquire lockout time if elapsed
    @Override
    public ActionResponseClass processUpdate(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        Map<String, String> templateMap = ConfUtil.getConfiguration("admin", "", "TroubleTickets");
        String timeout = "";
        boolean isLocked = false;
        try
        {
            Object entityImplObj = UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));
            TroubleTickets ttObj = (TroubleTickets) entityImplObj;
            long ttindex = ttObj.getTroubleTicketIndex();
            if (!templateMap.isEmpty())
            {
                timeout = templateMap.get("TROUBLETICKELOCKTIMEOUT");
            }
            EntityLocks objLock = EntityLocksLocalServiceUtil.getEntityLocks(TroubleTickets.class.getName(), ttindex);
            String userId = UserObjectThreadLocal.getObject().getUser().getScreenName();
            if (objLock != null && objLock.getLockID() != 0)
            {
                String lockedBy = objLock.getLockedBy();
                if (userId.equals(lockedBy))
                {
                    isLocked = calculateTimeout(timeout, objLock.getLockTime());
                }
            }
        }
        catch (Exception e)
        {
            logger.debug(e);
        }
        if (isLocked)
        {
            return super.processUpdate(req, entity);
        }
        else
        {
            return new ActionResponseClass(999, "Ticket Update failed : Acquire lock time expired.");
        }
    }


    /**
     * Handles all the AJAX calls like getUserTemplate,getSubcategory,getLockDetails and
     * getGroupMembers.
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        ActionResponseClass actionResponseClass = new ActionResponseClass();
        String cmd = req.getParameter("CMD");
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        try
        {
            if (cmd != null && cmd.equals("ajaxCount"))
            {
                obj = getTicketCount(req);
            }
            else if (cmd != null && cmd.equals("getUserTemplate"))
            {
                obj = getUserTemplate(req);
            }
            else if (cmd != null && cmd.equals("getSubcategory"))
            {
                obj = getSubcategory(req);
            }
            else if (cmd != null && cmd.equals("getLockDetails"))
            {
                obj = getLockDetails(req);
            }
            else if (cmd != null && cmd.equals("getGroupMembers"))
            {
                obj = getGroupMembers(req);
            }
            else if (cmd != null && cmd.equals("deleteAttachment"))
            {
                processDeleteAttachment(req);
            }
            else
            {
                return super.processSpecific(req, url, entity);
            }
            actionResponseClass.setStatusCode(0);
            actionResponseClass.setStatusText("Request Processed Successfully");
            actionResponseClass.setAdditionalAttributes(obj);
        }
        catch (Exception ex)
        {
            logger.error(ex.getMessage());
            logger.debug(ex);
            logger.warn("Exception In Generic:" + ex.getMessage());
            actionResponseClass.setStatusCode(99999);
            if (ex.getMessage() == null)
            {
                actionResponseClass.setStatusText("Unknown Error. Contact Administrator for Details.");
            }
            else
            {
                actionResponseClass.setStatusText(ex.getMessage());
            }
        }
        try
        {
            actionResponseClass.setEntity(TroubleTicketsLocalServiceUtil.getTroubleTickets(ParamUtil.getLong(req, "recId")));
        }
        catch (Exception e)
        {
        }
        return actionResponseClass;
    }


    public ActionResponseClass processDelete(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        HttpSession session = PortalUtil.getHttpServletRequest(req).getSession();
        String timeout = "";
        ActionResponseClass response = new ActionResponseClass();
        try
        {
            if (null != session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX))
            {
                return new ActionResponseClass(999, "Delete Operation Not allowed.");
            }
            else
            {
                int deletedCount = 0;
                int notDeletedCount = 0;
                String[] pKeys = UIHelper.getStringValues(req, StringPoolExt.DELETEITEM);
                Map<String, String[]> parameterMap = new HashMap<String, String[]>();
                Map<String, Method> methods = AjaxHelper.getGetterMethods(entity);
                parameterMap.put("pKeys", pKeys);
                int totalCount = 0;
                if ((pKeys != null) && (pKeys.length != 0))
                {
                    totalCount = pKeys.length;
                    for (int i = 0; i < pKeys.length; i++)
                    {
                        // check lockout time for ticket
                        long troubleTicketIndex = Long.parseLong(pKeys[i]);
                        boolean isLocked = false;
                        String userId = UserObjectThreadLocal.getObject().getUser().getScreenName();
                        Map<String, String> templateMap = ConfUtil.getInstance().getConfiguration("admin", "", "TroubleTickets");
                        if (!templateMap.isEmpty())
                        {
                            timeout = templateMap.get("TROUBLETICKELOCKTIMEOUT");
                        }
                        logger.debug("fetching lock details for TT ID " + troubleTicketIndex);
                        deleteEscalationJob(troubleTicketIndex);
                        deleteAppliedEscalation(troubleTicketIndex);
                        EntityLocks objLock = EntityLocksLocalServiceUtil.getEntityLocks(TroubleTickets.class.getName(), troubleTicketIndex);
                        if (objLock != null && objLock.getLockID() != 0)
                        {
                            isLocked = calculateTimeout(timeout, objLock.getLockTime());
                        }
                        if (isLocked)
                        {
                            notDeletedCount++;
                        }
                        else
                        {
                            deletedCount++;
                            Class<?> entityUtilClass = UIHelper.returnEntityUTIL(entity);
                            if (methods.containsKey("primaryKey"))
                            {
                                Method getMethod = entityUtilClass.getMethod("get" + entity.getSimpleName(),
                                        methods.get("primaryKey").getReturnType());
                                Object actualImplObj = getMethod.invoke(null,
                                        AjaxHelper.getValueByType(methods.get("primaryKey").getReturnType(), pKeys[i]));
                                Method delMethod = entityUtilClass.getMethod("delete" + entity.getSimpleName(),
                                        methods.get("primaryKey").getReturnType());
                                logger.debug("Deleting " + pKeys[i]);
                                delMethod.invoke(null, AjaxHelper.getValueByType(methods.get("primaryKey").getReturnType(), pKeys[i]));
                                try
                                {
                                    UserThreadObject userThreadObject = UserObjectThreadLocal.getObject();
                                    ActionLogLocalServiceUtil.addActionLog(userThreadObject.getUser().getScreenName(), 3, actualImplObj);
                                }
                                catch (Exception e)
                                {
                                    logger.debug("Error while logging audit trail for delete");
                                }
                            }
                        }
                    }
                }
                if (deletedCount == totalCount)
                {
                    return new ActionResponseClass(0, "Record(s) Deleted Successfully");
                }
                else if (notDeletedCount == totalCount)
                {
                    return new ActionResponseClass(999,
                            notDeletedCount + " Ticket(s) cannot be deleted because it is locked for update. Please wait max. " + timeout
                                    + "(HH:MM:SS) time and try again");
                }
                else
                {
                    return new ActionResponseClass(999,
                            deletedCount + " Record(s) Deleted Successfully, " + notDeletedCount
                                    + " Ticket(s) cannot be deleted because it is locked for update. Please wait max. " + timeout
                                    + "(HH:MM:SS) time and try again");
                }
            }
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
            response.setStatusKey("Delete ", TroubleTicketErrorKeys.KEY_FAILED_TO_DELETE);
        }
        return response;
    }


    private void deleteAppliedEscalation(long troubleTicketIndex)
    {
        List<AppliedEscalationRule> appliedEscalationRuleList;
        try
        {
            appliedEscalationRuleList = AppliedEscalationRuleLocalServiceUtil.findByTroubleTicket(troubleTicketIndex);
            if (appliedEscalationRuleList != null && !appliedEscalationRuleList.isEmpty())
            {
                logger.info("Delete Applied Escalation on Ticket delete : " + appliedEscalationRuleList);
                for (AppliedEscalationRule appliedEscalationRule : appliedEscalationRuleList)
                {
                    AppliedEscalationRuleLocalServiceUtil.deleteAppliedEscalationRule(appliedEscalationRule);
                }
            }
        }
        catch (SystemException e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
        }
    }


    private void deleteEscalationJob(long troubleTicketIndex)
    {
        EscalationJob escalationJob;
        try
        {
            escalationJob = EscalationJobLocalServiceUtil.findByTrroubleTicket(troubleTicketIndex);
            if (escalationJob != null)
            {
                logger.info("Delete Escalation Job on Ticket delete : " + escalationJob);
                EscalationJobLocalServiceUtil.deleteEscalationJob(escalationJob);
            }
        }
        catch (NoSuchEscalationJobException | SystemException e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
        }
    }


    /**
     * Returns the ticket count based on the ticket status grouped via department.
     * 
     * @param ActionRequest
     * @return JSONObject
     *         (statusCode,openCount,resolvedCount,inprogressCount,verifiedCount
     *         ,closedCount,overdueCount)
     * @throws Exception
     */
    private JSONObject getTicketCount(ActionRequest req) throws Exception
    {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        Date fromDate = GetterUtil.getDate(req.getParameter("fromDate"), sdf);
        Date toDate = GetterUtil.getDate(req.getParameter("toDate"), sdf);
        String method = GetterUtil.getString(req.getParameter("method"));
        String countQuery = "";
        if (method.equals("search"))
        {
            countQuery = "select sum(open) as open, sum(resolved) as resolved, " + "sum(inprogress) as inprogress, " + "sum(verified) as verified, "
                    + "sum(closed) as closed," + "sum(overdue) as overdue " + "from " + "(select u.name as department, "
                    + "case when (t.status = '1') then count(*) else 0 end as 'open', "
                    + "case when (t.status = '2') then count(*) else 0 end as 'resolved',"
                    + "case when (t.status = '3') then count(*) else 0 end as 'inprogress',"
                    + "case when (t.status = '4') then count(*) else 0 end as 'verified',"
                    + "case when (t.status = '99') then count(*) else 0 end as 'closed',"
                    + "case when (t.status != '99' and now() >t.ticketduedate) then count(*) else 0 end as 'overdue' " + "from "
                    + "troubletickets t left join usergroup u on t.usergroupindex = u.usergroupid   and createDate >='" + fromDate
                    + "' and createDate <='" + toDate + "' " + "group " + "by u.name, t.status) a  where createDate >='" + fromDate
                    + "' and createDate <='" + toDate + "' "+" and companyId=${CompanyId} ";
        }
        else
        {
            countQuery = "select sum(open) as open, sum(resolved) as resolved, " + "sum(inprogress) as inprogress, " + "sum(verified) as verified, "
                    + "sum(closed) as closed," + "sum(overdue) as overdue " + "from " + "(select u.name as department, "
                    + "case when (t.status = '1') then count(*) else 0 end as 'open', "
                    + "case when (t.status = '2') then count(*) else 0 end as 'resolved',"
                    + "case when (t.status = '3') then count(*) else 0 end as 'inprogress',"
                    + "case when (t.status = '4') then count(*) else 0 end as 'verified',"
                    + "case when (t.status = '99') then count(*) else 0 end as 'closed',"
                    + "case when (t.status != '99' and now() >t.ticketduedate) then count(*) else 0 end as 'overdue' " + "from "
                    + "troubletickets t left join usergroup u on t.usergroupindex = u.usergroupid and t.companyId = u.companyId where companyId=${CompanyId} " + "group " + "by u.name, t.status) a ";
        }
        List<Object> summaryList = CustomQueryLocalServiceUtil.queryResultSet(countQuery, null, null, null);
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        String openCount = "";
        String closedCount = "";
        String inprogressCount = "";
        String verifiedCount = "";
        String resolvedCount = "";
        String overdueCount = "";
        for (Object item : summaryList)
        {
            Object[] columns = (Object[]) item;
            openCount = String.valueOf(columns[0]);
            resolvedCount = String.valueOf(columns[1]);
            inprogressCount = String.valueOf(columns[2]);
            verifiedCount = String.valueOf(columns[3]);
            closedCount = String.valueOf(columns[4]);
            overdueCount = String.valueOf(columns[5]);
            logger.debug("openCount " + GetterUtil.getInteger(openCount));
            logger.debug("resolvedCount " + GetterUtil.getInteger(resolvedCount));
            logger.debug("inprogressCount" + GetterUtil.getInteger(inprogressCount));
            logger.debug("verifiedCount " + GetterUtil.getInteger(verifiedCount));
            logger.debug("closedCount " + GetterUtil.getInteger(closedCount));
            logger.debug("overdueCount " + GetterUtil.getInteger(overdueCount));
        }
        obj.put("statusCode", 0);
        obj.put("openCount", GetterUtil.getInteger(openCount));
        obj.put("resolvedCount", GetterUtil.getInteger(resolvedCount));
        obj.put("inprogressCount", GetterUtil.getInteger(inprogressCount));
        obj.put("verifiedCount", GetterUtil.getInteger(verifiedCount));
        obj.put("closedCount", GetterUtil.getInteger(closedCount));
        obj.put("overdueCount", GetterUtil.getInteger(overdueCount));
        return obj;
    }


    /**
     * Returns the subscriber details as shown in the trouble ticket form on selecting an
     * user id. The fields are configured in system configuration group name USERTEMPLATE.
     * 
     * @param ActionRequest
     * @return JSONObject (statusCode,userObject with all the details configured)
     * @throws Exception
     */
    private JSONObject getUserTemplate(ActionRequest req) throws Exception
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        String userIndex = GetterUtil.getString(req.getParameter("userIndex"));
        try
        {
            DynamicQuery dynamicQuery = InventoryRepositoryLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("userIndex").eq(Long.parseLong(userIndex)));
            List<Object> inventoryList = InventoryRepositoryLocalServiceUtil.dynamicQuery(dynamicQuery);
            StringBuffer inventories = new StringBuffer();
            for (Object inventory : inventoryList)
            {
                InventoryType inventoryType = InventoryTypeLocalServiceUtil
                        .getInventoryType(Long.valueOf(((InventoryRepository) inventory).getInventoryTypeIndex()));
                inventories.append(inventoryType.getInventoryTypeName() + " - " + ((InventoryRepository) inventory).getInventoryItem() + ",");
            }
            if (!StringUtils.isEmpty(inventories.toString()))
            {
                obj.put("inventoryrepository".toUpperCase(), inventories.toString().replace(",", ""));
            }
            Subscriber users = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(userIndex));
            JSONObject usersJson = UIHelper.getJSONObject(users);
            Iterator userItr = usersJson.keys();
            while (userItr.hasNext())
            {
                String key = (String) userItr.next();
                obj.put(("users." + key).toUpperCase(), usersJson.getString(key));
            }
            SubscriberDetail ud = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(userIndex));
            JSONObject userDetailsJson = UIHelper.getJSONObject(ud);
            Iterator userDetailsItr = userDetailsJson.keys();
            while (userDetailsItr.hasNext())
            {
                String key = (String) userDetailsItr.next();
                obj.put(("SubscriberDetail." + key).toUpperCase(), userDetailsJson.getString(key));
            }
        }
        catch (PortalException e)
        {
            logger.error("Exception while getting related sub categories- " + e.getMessage());
        }
        catch (SystemException e)
        {
            logger.error("Exception while getting related sub categories- " + e.getMessage());
        }
        return obj;
    }


    /**
     * Returns the sub category and corresponding details which populates on selection of
     * a sub category.
     * 
     * @param ActionRequest
     * @return JSONObject
     * @throws Exception
     */
    private JSONObject getSubcategory(ActionRequest req) throws Exception
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        long categoryIndex = GetterUtil.getLong(req.getParameter("category"));
        String raisedFor = GetterUtil.getString(req.getParameter("raisedFor"));
        try
        {
            DynamicQuery subcategoryQuery = TroubleTicketSubcategoryLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("ttCategoryIndex").eq(categoryIndex));
            List<Object> subcategoryList = TroubleTicketSubcategoryLocalServiceUtil.dynamicQuery(subcategoryQuery);
            logger.info("categoryIndex " + categoryIndex + " raisedFor " + raisedFor + " subcategoryList.size() " + subcategoryList.size());
            for (Object object : subcategoryList)
            {
                TroubleTicketSubcategory subCategory = (TroubleTicketSubcategory) object;
                JSONObject subCategoryJSON = JSONFactoryUtil.createJSONObject();
                subCategoryJSON.put("name", GetterUtil.getString(subCategory.getTtSubcategoryName()));
                subCategoryJSON.put("index", subCategory.getTtSubcategoryIndex());
                subCategoryJSON.put("priority", GetterUtil.getString(subCategory.getTtSubcategoryPriority()));
                subCategoryJSON.put("severity", GetterUtil.getString(subCategory.getTtSubcategorySeverity()));
                subCategoryJSON.put("sla", subCategory.getEstimatedHoursToClose());
                subCategoryJSON.put("additionalDetails", subCategory.getAdditionalDetails());
                subCategoryJSON.put("applicableFor", subCategory.getTtApplicableFor());
                DynamicQuery query = TTSubcategoryDeptLocalServiceUtil.dynamicQuery()
                        .add(PropertyFactoryUtil.forName("ttSubcategoryIndex").eq(subCategory.getTtSubcategoryIndex()));
                List<Object> departments = TTSubcategoryDeptLocalServiceUtil.dynamicQuery(query);
                JSONObject subCategoryDepartmentJSON = JSONFactoryUtil.createJSONObject();
                for (Object department : departments)
                {
                    try
                    {
                        TTSubcategoryDept dept = (TTSubcategoryDept) department;
                        UserGroup userGroup = UserGroupLocalServiceUtil.getUserGroup(dept.getTtUserGroupIndex());
                        subCategoryDepartmentJSON.put(String.valueOf(userGroup.getUserGroupId()), userGroup.getName());
                    }
                    catch (Exception e)
                    {
                        logger.error(e);
                    }
                }
                subCategoryJSON.put("suggestedDepartments", subCategoryDepartmentJSON);
                List<UserGroup> userGroups = UserGroupLocalServiceUtil.getUserGroups(0, UserGroupLocalServiceUtil.getUserGroupsCount());
                JSONObject availableDepartmentJSON = JSONFactoryUtil.createJSONObject();
                for (UserGroup userGroup : userGroups)
                {
                    if (!subCategoryJSON.getJSONObject("suggestedDepartments").has(String.valueOf(userGroup.getUserGroupId())))
                    {
                        availableDepartmentJSON.put(String.valueOf(userGroup.getUserGroupId()), userGroup.getName());
                    }
                }
                subCategoryJSON.put("availableDepartments", availableDepartmentJSON);
                logger.info("JSONOBJECT TO RETURN " + subCategoryJSON.toString());
                obj.put(String.valueOf(subCategory.getTtSubcategoryIndex()), subCategoryJSON);
            }
        }
        catch (SystemException e)
        {
            logger.error("Exception while getting related sub categories- " + e.getMessage());
        }
        return obj;
    }


    /**
     * Returns the group members for the given user group index.
     * 
     * @param ActionRequest
     * @return JSONObject (statusCode,statusText,members[])
     * @throws Exception
     */
    private JSONObject getGroupMembers(ActionRequest req) throws Exception
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        String assignedTo = req.getParameter("assignedTo");
        long assignedAffiliateIndex = GetterUtil.getLong(req.getParameter("assignedAffiliateIndex"));
        long userGroupIndex = GetterUtil.getLong(req.getParameter("userGroupIndex"));
        logger.info("assignedTo " + assignedTo + " assignedAffiliateIndex " + assignedAffiliateIndex + " userGroupIndex " + userGroupIndex);
        try
        {
            String customQuery = SqlQueriesUtil.getInstance().getQuery("TROUBLETICKET.GETMEMBERS");
            if (assignedTo != null && assignedTo.equals("Affiliate"))
            {
                customQuery = SqlQueriesUtil.getInstance().getQuery("TROUBLETICKET.GETAFFILIATEMEMBERS");
                customQuery = customQuery.replace("1=1", "AFFILIATEINDEX = '" + assignedAffiliateIndex + "'");
            }
            else
            {
                customQuery = customQuery.replace("1=1", "users_usergroups.userGroupId = '" + userGroupIndex + "'");
            }
            JSONObject membersJSON = JSONFactoryUtil.createJSONObject();
            logger.info("Query to execute " + customQuery);
            List<Object> membersResultSet = CustomQueryLocalServiceUtil.queryResultSet(customQuery, null, null, null);
            for (Object item : membersResultSet)
            {
                Object[] columns = (Object[]) item;
                String userId = String.valueOf(columns[0]);
                String screenName = String.valueOf(columns[1]);
                membersJSON.put(userId, screenName);
            }
            obj.put("member", membersJSON);
        }
        catch (Exception e)
        {
            logger.error("Exception while getting department members: " + e.getMessage());
            logger.trace(e);
        }
        try
        {
            DynamicQuery query = TTStandardReplyLocalServiceUtil.dynamicQuery()
                    .add(PropertyFactoryUtil.forName("ttStandardReplyIndex")
                            .in(TTReplyDeptLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("userGroupIndex").eq(userGroupIndex))
                                    .setProjection(PropertyFactoryUtil.forName("ttStandardReplyIndex"))));
            List<Object> automatedReply = TTStandardReplyLocalServiceUtil.dynamicQuery(query);
            JSONObject replyJSON = JSONFactoryUtil.createJSONObject();
            for (Object object : automatedReply)
            {
                TTStandardReply reply = (TTStandardReply) object;
                replyJSON.put(String.valueOf(reply.getPrimaryKey()), UIHelper.getJSONObject(reply));
            }
            obj.put("reply", replyJSON);
        }
        catch (Exception e)
        {
            logger.error("Exception while getting department reply: " + e.getMessage());
            logger.trace(e);
        }
        try
        {
            DynamicQuery query;
            if (assignedTo.equals("Affiliate"))
            {
                query = TTStandardReplyLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("forAffiliates").eq(true));
            }
            else
            {
                query = TTStandardReplyLocalServiceUtil.dynamicQuery()
                        .add(PropertyFactoryUtil.forName("ttStandardReplyIndex")
                                .in(TTReplyDeptLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("userGroupIndex").eq(userGroupIndex))
                                        .setProjection(PropertyFactoryUtil.forName("ttStandardReplyIndex"))));
            }
            List<Object> automatedReply = TTStandardReplyLocalServiceUtil.dynamicQuery(query);
            JSONObject replyJSON = JSONFactoryUtil.createJSONObject();
            for (Object object : automatedReply)
            {
                TTStandardReply reply = (TTStandardReply) object;
                replyJSON.put(String.valueOf(reply.getPrimaryKey()), UIHelper.getJSONObject(reply));
            }
            obj.put("reply", replyJSON);
        }
        catch (Exception e)
        {
            logger.error("Exception while getting department reply: " + e.getMessage());
            logger.trace(e);
        }
        return obj;
    }


    /**
     * Returns the lock status for the requested trouble ticket index.
     * 
     * @param ActionRequest
     * @return JSONObject (statusCode,statusText)
     * @throws Exception
     */
    private JSONObject getLockDetails(ActionRequest req) throws Exception
    {
        JSONObject obj = JSONFactoryUtil.createJSONObject();
        long troubleTicketIndex = GetterUtil.getLong(req.getParameter("troubleTicketIndex"));
        boolean isLocked = false;
        String userId = UserObjectThreadLocal.getObject().getUser().getScreenName();
        Map<String, String> templateMap = ConfUtil.getInstance().getConfiguration("admin", "", "TroubleTickets");
        String timeout = "";
        if (!templateMap.isEmpty())
        {
            timeout = templateMap.get("TROUBLETICKELOCKTIMEOUT");
        }
        logger.debug("fetching lock details for TT ID " + troubleTicketIndex);
        try
        {
            EntityLocks objLock = EntityLocksLocalServiceUtil.getEntityLocks(TroubleTickets.class.getName(), troubleTicketIndex);
            if (objLock != null && objLock.getLockID() != 0)
            {
                isLocked = calculateTimeout(timeout, objLock.getLockTime());
                if (isLocked && userId.equalsIgnoreCase(objLock.getLockedBy()))
                {
                    obj.put("statusCode", "100");
                    obj.put("statusText", "Lock");
                }
                else if (isLocked)
                {
                    obj.put("statusCode", "101");
                    obj.put("statusText", "You cannot update the ticket. Ticket is already locked by another user.");
                }
                else
                {
                    EntityLocksLocalServiceUtil.deleteEntityLocks(TroubleTickets.class.getName(), troubleTicketIndex);
                    long entityLockIndex = CounterLocalServiceUtil.increment(EntityLocks.class.getName());
                    EntityLocks objLockAdd = EntityLocksLocalServiceUtil.createEntityLocks(entityLockIndex);
                    objLockAdd.setEntity(TroubleTickets.class.getName());
                    objLockAdd.setLockID(troubleTicketIndex);
                    objLockAdd.setLockMode("UPDATE");
					objLockAdd.setLockTime(AjaxHelper.getCurrentDateTime()/* new Date() */);
                    objLockAdd.setLockedBy(userId);
                    EntityLocksLocalServiceUtil.addEntityLocks(objLockAdd);
                    obj.put("statusCode", "100");
                    obj.put("statusText", "Locked");
                }
            }
            else
            {
                obj.put("statusCode", "100");
                obj.put("statusText", "Lock");
                logger.debug("No lock on TT ID " + troubleTicketIndex + " Acquiring lock on TT ID " + troubleTicketIndex);
                long recId = CounterLocalServiceUtil.increment(EntityLocks.class.getName());
                EntityLocks entityLocks = EntityLocksLocalServiceUtil.createEntityLocks(recId);
                entityLocks.setEntity(TroubleTickets.class.getName());
                entityLocks.setLockID(troubleTicketIndex);
				entityLocks.setLockTime(AjaxHelper.getCurrentDateTime()/* new Date() */);
                entityLocks.setLockMode("UPDATE");
                entityLocks.setLockedBy(userId);
                EntityLocksLocalServiceUtil.addEntityLocks(entityLocks);
            }
        }
        catch (SystemException e)
        {
            logger.error("" + e.getCause());
            logger.trace(e);
            obj.put("statusCode", "99");
            obj.put("statusText", "Could not fetch the details");
        }
        catch (PortalException e)
        {
            logger.error("" + e.getCause());
            logger.trace(e);
            obj.put("statusCode", "99");
            obj.put("statusText", "Could not fetch the details");
        }
        return obj;
    }


    private boolean calculateTimeout(String timeout, Date lockTime)
    {
        String timeArray[];
        Calendar cal = Calendar.getInstance();
        cal.setTime(lockTime);
        String hours = "";
        String minutes = "";
        String seconds = "";
        if (!timeout.equals(""))
        {
            timeArray = timeout.split(":");
            if (timeArray.length > 0)
            {
                hours = timeArray[0];
                cal.add(Calendar.HOUR_OF_DAY, Integer.parseInt(hours));
            }
            if (timeArray.length > 1)
            {
                minutes = timeArray[1];
                cal.add(Calendar.MINUTE, Integer.parseInt(minutes));
            }
            if (timeArray.length > 2)
            {
                seconds = timeArray[2];
                cal.add(Calendar.SECOND, Integer.parseInt(seconds));
            }
			return cal.getTime().after(AjaxHelper.getCurrentDateTime()/* new Date() */);
        }
        else
        {
            return false;
        }
    }


    public ActionResponseClass processDeleteAttachment(ActionRequest req) throws AlepoCustomException
    {
        HttpSession session = PortalUtil.getHttpServletRequest(req).getSession();
        String timeout = "";
        ActionResponseClass response = new ActionResponseClass();
        try
        {
            if (null != session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX))
            {
                return new ActionResponseClass(999, "Delete Operation Not allowed.");
            }
            else
            {
                int deletedCount = 0;
                int notDeletedCount = 0;
                String[] pKeys = UIHelper.getStringValues(req, StringPoolExt.DELETEITEM);
                int totalCount = 0;
                StringBuffer fileNme = new StringBuffer();
                long troubleTicketIndex = 0L;
                if ((pKeys != null) && (pKeys.length != 0))
                {
                    totalCount = pKeys.length;
                    for (int i = 0; i < pKeys.length; i++)
                    {
                        // check lockout time for ticket
                        long ticketAttachmantIndex = Long.parseLong(pKeys[i]);
                        boolean isLocked = false;
                        TicketAttachments ticketAttachments = TicketAttachmentsLocalServiceUtil.getTicketAttachments(Long.parseLong(pKeys[i]));
                        troubleTicketIndex = ticketAttachments.getTicketIndex();
                        fileNme.append(ticketAttachments.getFilename() + ",");
                        Map<String, String> templateMap = ConfUtil.getInstance().getConfiguration("admin", "", "TroubleTickets");
                        if (!templateMap.isEmpty())
                        {
                            timeout = templateMap.get("TROUBLETICKELOCKTIMEOUT");
                        }
                        logger.debug("fetching lock details for TT ID " + ticketAttachmantIndex);
                        EntityLocks objLock = EntityLocksLocalServiceUtil.getEntityLocks(TroubleTickets.class.getName(), ticketAttachmantIndex);
                        if (objLock != null && objLock.getLockID() != 0)
                        {
                            isLocked = calculateTimeout(timeout, AjaxHelper.getTenantDateTimeAsDate(objLock.getLockTime()));
                        }
                        if (isLocked)
                        {
                            notDeletedCount++;
                        }
                        else
                        {
                            deletedCount++;
                            logger.debug("Deleting " + pKeys[i]);
                            TicketAttachmentsLocalServiceUtil.deleteTicketAttachments(ticketAttachmantIndex);
                            try
                            {
                                UserThreadObject userThreadObject = UserObjectThreadLocal.getObject();
                                ActionLogLocalServiceUtil.addActionLog(userThreadObject.getUser().getScreenName(), 3, ticketAttachments);
                            }
                            catch (Exception e)
                            {
                                logger.debug("Error while logging audit trail for delete");
                            }
                        }
                    }
                }
                fileNme.deleteCharAt(fileNme.length() - 1);
                TroubleTickets troubleTickets = TroubleTicketsLocalServiceUtil.getTroubleTickets(troubleTicketIndex);
                TroubleTicketsHistory history = TroubleTicketsLocalServiceUtil.getHistory(troubleTickets);
				history.setHistoryDate(AjaxHelper.getCurrentDateTime()/* new Date() */);
                logger.debug("Attachment named - " + fileNme.toString() + " DELETED");
                history.setInternalComments("Attachment named - " + fileNme.toString() + " DELETED");
                logger.debug("Ticket history : " + history);
                TroubleTicketsHistoryLocalServiceUtil.addTroubleTicketsHistory(history);
                if (deletedCount == totalCount)
                {
                    return new ActionResponseClass(0, "Record(s) Deleted Successfully");
                }
                else if (notDeletedCount == totalCount)
                {
                    return new ActionResponseClass(999,
                            notDeletedCount + " Ticket(s) cannot be deleted because it is locked for update. Please wait max. " + timeout
                                    + "(HH:MM:SS) time and try again");
                }
                else
                {
                    return new ActionResponseClass(999,
                            deletedCount + " Record(s) Deleted Successfully, " + notDeletedCount
                                    + " Ticket(s) cannot be deleted because it is locked for update. Please wait max. " + timeout
                                    + "(HH:MM:SS) time and try again");
                }
            }
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
            logger.trace(e);
            response.setStatusKey("Delete ", TroubleTicketErrorKeys.KEY_FAILED_TO_DELETE);
        }
        return response;
    }
}