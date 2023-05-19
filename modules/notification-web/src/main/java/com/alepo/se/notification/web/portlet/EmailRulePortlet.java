/*
 * Alepo Copyright
 */
package com.alepo.se.notification.web.portlet;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.portlet.GenericCRUDPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.notification.constants.NotificationErrorKeys;
import com.alepo.se.notification.model.EmailRule;
import com.alepo.se.notification.processors.factory.CustomEmailRuleScheduleEventProcessor;
import com.alepo.se.notification.processors.factory.NotificationSchedulerFactory;
import com.alepo.se.notification.service.EmailRuleLocalServiceUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.scheduler.SchedulerException;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;

import java.util.Calendar;
import java.util.Date;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;


// TODO: Auto-generated Javadoc
/**
 * The class EmailRuleAction is used to process the email rule as well as perform the
 * email rule operation.
 */
public class EmailRulePortlet extends GenericCRUDPortlet
{

    /** The log. */
    private static Log log = LogFactoryUtil.getLog(EmailRulePortlet.class);
    /** The factory. */
    private static NotificationSchedulerFactory factory = NotificationSchedulerFactory.getInstance();
    /** The Constant EVENT_PROCESSING_CLASS. */
    private static final String EVENT_PROCESSING_CLASS = CustomEmailRuleScheduleEventProcessor.class.getName();
    /** The calendar. */
    private final Calendar calendar;
    /** The Constant STATUS_CODE. */
    private final static String STATUS_CODE = "statusCode";


    /**
     * Instantiates a new email rule action.
     */
    public EmailRulePortlet()
    {
        calendar = Calendar.getInstance();
        log.debug("Create calander object. ");
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.action.GenericCRUDAction#processDelete(ActionRequest, Class)
     */
    @Override
    public ActionResponseClass processDelete(ActionRequest req, Class<?> entity) throws AlepoCustomException
    {
        return deleteScheduleEmailRuleProcess(req);
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.action.GenericAction#processSpecific(javax.portlet.ActionRequest,
     * javax.portlet.PortletURL, java.lang.Class)
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String cmd = GetterUtil.getString(req.getParameter("CMD"));
        log.info("CMD : " + cmd);
        if ("callQueryBuilder".equals(cmd))
        {
            return getGeneratedQuery(req);
        }
        else if ("scheduleEmailRuleProcess".equals(cmd))
        {
            return scheduleEmailRuleProcess(req, entity);
        }
        else if ("editScheduleEmailRuleProcess".equals(cmd))
        {
            return editScheduleEmailRuleProcess(req, entity);
        }
        else if ("startScheduledEmailRule".equals(cmd))
        {
            return startScheduledEmailRuleProcess(req, entity);
        }
        else if ("stopScheduledEmailRule".equals(cmd))
        {
            return stopScheduledEmailRuleProcess(req);
        }
        return new ActionResponseClass(99999, "Invalid CMD");
    }


    /**
     * Deletes the scheduled email rule process.
     *
     * @param req the req
     * @return the action response class
     */
    private ActionResponseClass deleteScheduleEmailRuleProcess(ActionRequest req)
    {
        ActionResponseClass response = new ActionResponseClass(9999, "Request not processed");
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String[] primaryKeys = ParamUtil.getStringValues(req, "deleteItem[]");
        try
        {
            if (primaryKeys != null && primaryKeys.length != 0)
            {
                for (int itrator = 0; itrator < primaryKeys.length; itrator++)
                {
                    EmailRule actualEmailRuleObj = EmailRuleLocalServiceUtil.getEmailRule(Long.valueOf(primaryKeys[itrator]));
                    log.info("Name : " + actualEmailRuleObj.getEmailEventName());
                    String ruleName = actualEmailRuleObj.getEmailEventName();
                    factory.removeScheduledJob(ruleName, EVENT_PROCESSING_CLASS);
                    log.info("Email rule remove from scheduler successfully");
                    json.put("statusCode", "0");
                }
            }
        }
        catch (SystemException e)
        {
            log.info(e.getMessage());
            json.put(STATUS_CODE, NotificationErrorKeys.KEY_UNKNOWN_ERROR);
        }
        catch (PortalException e)
        {
            log.info(e.getMessage());
            json.put(STATUS_CODE, NotificationErrorKeys.KEY_UNKNOWN_ERROR);
        }
        return response;
    }


    /**
     * Stops the scheduled email rule process.
     *
     * @param req the req
     * @return the action response class
     */
    private ActionResponseClass stopScheduledEmailRuleProcess(ActionRequest req)
    {
        ActionResponseClass response = new ActionResponseClass(9999, "Request not processed");
        JSONObject json = JSONFactoryUtil.createJSONObject();
        String ruleName = GetterUtil.getString(req.getParameter("ruleName"));
        factory.removeScheduledJob(ruleName, EVENT_PROCESSING_CLASS);
        log.info("Email rule remove from scheduler successfully");
        json.put(STATUS_CODE, NotificationErrorKeys.KEY_SUCCESS);
        response.setAdditionalAttributes(json);
        return response;
    }


    /**
     * Starts the scheduled email rule process.
     *
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws ClassNotFoundException the class not found exception
     * @throws AlepoCustomException the alepo custom exception
     * @throws SystemException the system exception
     */
    private ActionResponseClass startScheduledEmailRuleProcess(ActionRequest req, Class<?> entity)
            throws ClassNotFoundException, AlepoCustomException, SystemException
    {
        JSONObject json = JSONFactoryUtil.createJSONObject();
        EmailRule objEmailRule = (EmailRule) UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));
        Date startDate = calendar.getTime();
        calendar.add(Calendar.YEAR, 10);
        Date endDate = calendar.getTime();
        objEmailRule.setStartDate(startDate);
        boolean flag = scheduleEmailRule(objEmailRule.getRuleName(), objEmailRule.getRunSchedule(), startDate, endDate, EVENT_PROCESSING_CLASS);
        if (flag)
        {
            EmailRuleLocalServiceUtil.updateEmailRule(objEmailRule);
            log.info("Email rule added in scheduler successfully and update start date field.");
            json.put("statusCode", NotificationErrorKeys.KEY_SUCCESS);
        }
        else
        {
            throw new AlepoCustomException("UN_ABLE_TO_SCHEDULE_EMAIL");
        }
        ActionResponseClass response = new ActionResponseClass(9999, "Request not processed");
        response.setAdditionalAttributes(json);
        return response;
    }


    /**
     * Edits the scheduled email rule process.
     * 
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws AlepoCustomException the alepo custom exception
     * @throws ClassNotFoundException the class not found exception
     * @throws PortalException the portal exception
     * @throws SystemException the system exception
     */
    private ActionResponseClass editScheduleEmailRuleProcess(ActionRequest req, Class<?> entity)
            throws AlepoCustomException, ClassNotFoundException, PortalException, SystemException
    {
        EmailRule objEmailRule = (EmailRule) UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));
        EmailRule oldEmailRule = EmailRuleLocalServiceUtil.getEmailRule(objEmailRule.getRuleIndex());
        ActionResponseClass actionResponse = new ActionResponseClass();
        actionResponse.setStatusCode(9999);
        actionResponse.setStatusText("Emailrule not updated");
        if (objEmailRule.getRunSchedule().equals(oldEmailRule.getRunSchedule()))
        {
            EmailRuleLocalServiceUtil.updateEmailRule(objEmailRule);
            actionResponse.setStatusCode(0);
            actionResponse.setStatusText("Emailrule updated successfully");
            // generateAuditTrails(req, objEmailRule, UPDATE);
            log.debug("Email rule added successfully");
            return actionResponse;
        }
        else
        {
            try
            {
                Date startDate = calendar.getTime();
                calendar.add(Calendar.YEAR, 10);
                Date endDate = calendar.getTime();
                objEmailRule.setStartDate(startDate);
                boolean flag = scheduleEmailRule(objEmailRule.getRuleName(), objEmailRule.getRunSchedule(), startDate, endDate,
                        EVENT_PROCESSING_CLASS);
                if (flag)
                {
                    EmailRuleLocalServiceUtil.updateEmailRule(objEmailRule);
                    actionResponse.setStatusCode(0);
                    actionResponse.setStatusText("Emailrule updated and re-scheduled successfully");
                    // generateAuditTrails(req, objEmailRule, UPDATE);
                    log.debug("Email rule added and rescheduled successfully");
                }
                else
                {
                    log.info("Unable to schedule email rule, throw exception");
                    throw new Exception();
                }
            }
            catch (Exception e)
            {
                log.info(e.getMessage());
                factory.removeScheduledJob(objEmailRule.getRuleName(), EVENT_PROCESSING_CLASS);
            }
        }
        return actionResponse;
    }


    /**
     * Schedules the email rule process based on action request.
     * 
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws Exception the exception
     */
    private ActionResponseClass scheduleEmailRuleProcess(ActionRequest req, Class<?> entity) throws Exception
    {
        ActionResponseClass actionResponse = new ActionResponseClass();
        actionResponse.setStatusCode(9999);
        actionResponse.setStatusText("Request not scheduled");
        String ruleName = GetterUtil.getString(req.getParameter("ruleName"));
        log.debug("Schedule Email rule name : " + ruleName);
        String cronText = GetterUtil.getString(req.getParameter("runSchedule"));
        Date startDate = calendar.getTime();
        calendar.add(Calendar.YEAR, 10);
        Date endDate = calendar.getTime();
        try
        {
            boolean flag = scheduleEmailRule(ruleName, cronText, startDate, endDate, EVENT_PROCESSING_CLASS);
            if (flag)
            {
                EmailRule objEmailRule = (EmailRule) UIHelper.getObject(req, UIHelper.returnEntityIMPL(entity));
                objEmailRule.setRuleIndex(CounterLocalServiceUtil.increment(EmailRule.class.getName()));
                objEmailRule.setStartDate(startDate);
                EmailRuleLocalServiceUtil.addEmailRule(objEmailRule);
                actionResponse.setStatusCode(0);
                actionResponse.setStatusText("Emailrule scheduled successfully");
                log.debug("Email rule added successfully");
                // generateAuditTrails(req, objEmailRule, ADD);
            }
        }
        catch (Exception e)
        {
            log.info(e.getMessage());
            factory.removeScheduledJob(ruleName, EVENT_PROCESSING_CLASS);
        }
        return actionResponse;
    }


    /**
     * Schedules the email rule based on rule name, cron text, start date, end date and
     * event processing class.
     *
     * @param ruleName the rule name
     * @param cronText the cron text
     * @param startDate the start date
     * @param endDate the end date
     * @param eventProcessingClass the event processing class
     * @return true, if successful
     */
    private boolean scheduleEmailRule(String ruleName, String cronText, Date startDate, Date endDate, String eventProcessingClass)
    {
        try
        {
            factory.scheduleEvent(ruleName, cronText, startDate, endDate, eventProcessingClass);
            log.debug("Schedule email rule successfully");
            return true;
        }
        catch (SchedulerException e)
        {
            log.debug(e.getMessage());
            log.info("Unable to schedule email rule.");
        }
        return false;
    }


    /**
     * Returns the generated query.
     *
     * @param req the req
     * @return the generated query
     */
    private ActionResponseClass getGeneratedQuery(ActionRequest req)
    {
        ActionResponseClass response = new ActionResponseClass(0, "Request processed successfully");
        JSONObject json = JSONFactoryUtil.createJSONObject();
        try
        {/*
            String templateIndex = req.getParameter("templateIndex");
            log.info("Template Index : " + templateIndex);
            StringBuilder templateQuery = new StringBuilder();
            String selectedFields = "*";
            String tables = "";
            String whereClauseFields = "";
            //ExportTemplate expTemp;
            //expTemp = ExportTemplateLocalServiceUtil.getExportTemplate(Long.parseLong(templateIndex));
            templateQuery.append("Select ");
            if (!StringUtils.isEmpty(expTemp.getSelectedFields()))
            {
                selectedFields = expTemp.getSelectedFields();
                log.debug("Selected fileds : " + selectedFields);
            }
            templateQuery.append(selectedFields);
            templateQuery.append(" from ");
            if (!StringUtils.isEmpty(expTemp.getTplTables()))
            {
                tables = expTemp.getTplTables();
                log.debug("Selected tables : " + tables);
            }
            templateQuery.append(tables);
            if (!StringUtils.isEmpty(expTemp.getWhereClause()))
            {
                templateQuery.append(" where ");
                whereClauseFields = expTemp.getWhereClause();
                templateQuery.append(whereClauseFields);
                log.debug("Where clause fields: " + whereClauseFields);
            }
            logger.debug("Query : " + templateIndex);
            json.put("templateQuery", templateQuery.toString());
            json.put(STATUS_CODE, NotificationErrorKeys.KEY_SUCCESS);
            */
        }
        catch (RuntimeException e)
        {
            log.debug(e.getMessage());
            json.put(STATUS_CODE, NotificationErrorKeys.KEY_UNKNOWN_ERROR);
        }
        catch (Exception e)
        {
            log.debug(e.getMessage());
            json.put(STATUS_CODE, NotificationErrorKeys.KEY_UNKNOWN_ERROR);
        }
        response.setAdditionalAttributes(json);
        return response;
    }
}
