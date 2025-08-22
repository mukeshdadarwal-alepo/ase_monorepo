/*
 * Alepo Copyright
 */
package com.alepo.se.notification.web.portlet;

import com.alepo.notification.processors.vo.SchedulerRequestNotification;
import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.model.ActionLog;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.service.ActionLogLocalServiceUtil;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.administrator.utils.TimezoneHelper;
import com.alepo.se.notification.Helper.CronConverterHelper;
import com.alepo.se.notification.processor.SchedulerAjaxProcessor;
import com.alepo.se.notification.processors.factory.CustomScheduleEventProcessor;
import com.alepo.se.notification.processors.factory.NotificationSchedulerFactory;
import com.alepo.se.notification.utils.ProcessEventUtil;
import com.alepo.se.workflow.audit.AuditTrailHelper;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import javax.portlet.ActionRequest;
import javax.portlet.PortletException;
import javax.portlet.PortletURL;
import javax.portlet.ResourceRequest;
import javax.portlet.ResourceResponse;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;


/**
 * The class ScheduledEventAction extends a generic action class to perform the scheduled
 * event and return action response.
 */
public class ScheduledEventPortlet extends GenericPortlet
{

    /** The factory. */
    private static NotificationSchedulerFactory factory = NotificationSchedulerFactory.getInstance();
    /** The log. */
    private static Log log = LogFactoryUtil.getLog(ScheduledEventPortlet.class);
    /** The Constant EVENT_PROCESSING_CLASS. */
    private static final String EVENT_PROCESSING_CLASS = CustomScheduleEventProcessor.class.getName();


    /*
     * Processes the specific action request.
     * 
     * @see com.alepo.action.GenericAction#processSpecific(javax.portlet.ActionRequest,
     * javax.portlet.PortletURL, java.lang.Class)
     */
    @SuppressWarnings("deprecation")
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String cmd = GetterUtil.getString(req.getParameter("CMD"));
        if ("AddUpdateJob".equals(cmd))
        {
            String eventName = GetterUtil.getString(req.getParameter("eventName"));
            String startDateText = GetterUtil.getString(req.getParameter("startDate"));
            String cronText = GetterUtil.getString(req.getParameter("cronText"));
            String endDateText = GetterUtil.getString(req.getParameter("endDate"));
            Date startDate = null;
            Date endDate = null;
            if (!startDateText.equalsIgnoreCase(""))
            {
                String systemTzStart = TimezoneHelper.convertToSystemTimezone(startDateText);
                startDate = AjaxHelper.parseDate(systemTzStart);
            }
            if (!endDateText.equalsIgnoreCase(""))
            {
                String systemTzEnd = TimezoneHelper.convertToSystemTimezone(endDateText);
                endDate = AjaxHelper.parseDate(systemTzEnd);
            }
            TimeZone systemTimeZone = TimeZone.getDefault();
            TimeZone userTimeZone = ServiceContextThreadLocal.getServiceContext().getTimeZone();
            String cronForSystemTz = CronConverterHelper.convertCron(cronText, userTimeZone, systemTimeZone);
            factory.scheduleEvent(eventName, cronForSystemTz, startDate, endDate, EVENT_PROCESSING_CLASS);
            ActionResponseClass actionResponse = new ActionResponseClass();
            actionResponse.setStatusCode(0);
            actionResponse.setStatusText("Event Scheduled Successfully");
            generateAuditTrails(req, eventName, AuditTrailHelper.ADD);
            return actionResponse;
        }
        else if ("RemoveScheduleEvent".equals(cmd))
        {
            return processScheduleDelete(req, entity);
        }
        else if ("PauseEvent".equals(cmd))
        {
            return processSchedulePauseEvent(req, entity);
        }
        else if ("ResumeEvent".equals(cmd))
        {
            return processScheduleResumeEvent(req, entity);
        }
        else if ("ExecuteNow".equals(cmd))
        {
            return processExecuteNowEvent(req, entity);
        }
        else if (cmd.equalsIgnoreCase("build"))
        {
            return buildAndValidateExpression(req);
        }
        return new ActionResponseClass(99999, "Invalid CMD");
    }


    /**
     * Processes the scheduled pause event.
     * 
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws Exception the exception
     */
    @SuppressWarnings("deprecation")
    public ActionResponseClass processSchedulePauseEvent(ActionRequest req, Class<?> entity) throws Exception
    {
        String jobName = GetterUtil.getString(req.getParameter("jobId"));
        factory.pause(jobName);
        return new ActionResponseClass(0, "Record(s) Deleted Successfully");
    }


    /**
     * Processes the scheduled resume event.
     * 
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws Exception the exception
     */
    @SuppressWarnings("deprecation")
    public ActionResponseClass processScheduleResumeEvent(ActionRequest req, Class<?> entity) throws Exception
    {
        String jobName = GetterUtil.getString(req.getParameter("jobId"));
        factory.resume(jobName);
        return new ActionResponseClass(0, "Record(s) Deleted Successfully");
    }


    /**
     * Processes the execute now event.
     * 
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws Exception the exception
     */
    @SuppressWarnings("deprecation")
    public ActionResponseClass processExecuteNowEvent(ActionRequest req, Class<?> entity) throws Exception
    {
        String jobName = GetterUtil.getString(req.getParameter("jobId"));
        ProcessEventUtil.getInstance().triggerScheduler(jobName, jobName);
        return new ActionResponseClass(0, "Executed Successfully");
    }


    /**
     * Processes the scheduled delete action.
     * 
     * @param req the req
     * @param entity the entity
     * @return the action response class
     * @throws Exception the exception
     */
    public ActionResponseClass processScheduleDelete(ActionRequest req, Class<?> entity) throws Exception
    {
        String[] pKeys = ParamUtil.getStringValues(req, "deleteItem[]");
        Map<String, String[]> parameterMap = new HashMap<String, String[]>();
        parameterMap.put("pKeys", pKeys);
        if (pKeys != null && pKeys.length != 0)
        {
            for (int i = 0; i < pKeys.length; i++)
            {
                generateAuditTrails(req, pKeys[i], AuditTrailHelper.DELETE);
                factory.removeScheduledJob(pKeys[i]);
            }
        }
        return new ActionResponseClass(0, "Record(s) Deleted Successfully");
    }


    /**
     * Generates the audit trails.
     * 
     * @param req the req
     * @param name the name
     * @param operation the operation
     */
    protected void generateAuditTrails(ActionRequest req, String name, int operation)
    {
        try
        {
            List<SchedulerRequestNotification> scList = factory.getScheduledEvents();
            Date currentDate = new Date();
            ActionLog actionLog = ActionLogLocalServiceUtil.createActionLog(0L);
            for (SchedulerRequestNotification sc : scList)
            {
                if (sc.getJobName().equals(name) || sc.getDescription().equals(name))
                {
                    actionLog.setPrimaryKey(CounterLocalServiceUtil.increment(ActionLog.class.getName()));
                    actionLog.setActionTime(currentDate);
                    actionLog.setOperation(operation);
                    actionLog.setUserId(PortalUtil.getUser(req).getScreenName());
                    String actionlog = "JobName=" + sc.getJobName() + ", EventName=" + sc.getDescription() + ", Cron Text=" + sc.getCronText()
                            + ", StartDate=" + sc.getStartDate() + ", EndDate=" + sc.getEndDate();
                    actionLog.setActionLogData(actionlog);
                    actionLog.setTableName("SchedulerRequest");
                    actionLog.setRecordId(sc.getDescription());
                    ActionLogLocalServiceUtil.addActionLog(actionLog);
                    return;
                }
            }
        }
        catch (Exception e)
        {
            log.debug(e.getMessage());
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.action.GenericAction#serveResource(org.apache.struts.action.
     * ActionMapping, org.apache.struts.action.ActionForm, javax.portlet.PortletConfig,
     * javax.portlet.ResourceRequest, javax.portlet.ResourceResponse)
     */
    @Override
    public void serveResource(ResourceRequest resourceRequest, ResourceResponse resourceResponse) throws PortletException, IOException
    {
        PrintWriter pw = PortalUtil.getHttpServletResponse(resourceResponse).getWriter();
        try
        {
            HttpServletRequest request = PortalUtil.getHttpServletRequest(resourceRequest);
            SchedulerAjaxProcessor processor = SchedulerAjaxProcessor.getInstance();
            pw.print(processor.processRequest(request));
        }
        catch (Exception ex)
        {
            log.error(ex.getMessage(), ex);
        }
        finally
        {
            pw.close();
        }
    }


    /**
     * Builds and validates the cron expression.
     *
     * @param req the req
     * @return the action response class
     * @throws ParseException the parse exception
     * @throws AlepoCustomException the alepo custom exception
     */
    @SuppressWarnings("deprecation")
    private ActionResponseClass buildAndValidateExpression(ActionRequest req) throws ParseException, AlepoCustomException
    {
        String cronExpression = GetterUtil.getString(req.getParameter("cronExpression"));
        log.debug("Received cron expression: " + cronExpression);
        if (StringUtils.isEmpty(cronExpression))
        {
            log.error("Invalid cron expression: empty or null");
            throw new AlepoCustomException("Invalid cron expression");
        }
        JSONObject additionalAttributes = JSONFactoryUtil.createJSONObject();
        StringBuilder nextFireDates = new StringBuilder();
        Date currentDate = new Date();
        additionalAttributes.put("startDate", AjaxHelper.formatDate(currentDate));
        for (int iterator = 1; iterator <= 8; iterator++)
        {
            currentDate = factory.calculateNextExecutionDate(cronExpression, currentDate);
            String formattedDate = AjaxHelper.formatDate(currentDate);
            log.info("Execution " + iterator + ": next fire date formatted as " + formattedDate);
            nextFireDates.append(iterator).append(". ").append(formattedDate).append("<br>");
            currentDate = new Date(currentDate.getTime() + 1000); // Add 1 second
        }
        ActionResponseClass response = new ActionResponseClass(0, "Request processed successfully");
        additionalAttributes.put("nextFireDates", nextFireDates.toString());
        additionalAttributes.put("cronExpression", cronExpression);
        log.debug("Additional attributes: " + additionalAttributes);
        response.setAdditionalAttributes(additionalAttributes);
        log.info("Response prepared successfully with 8 next fire dates for cron expression: " + cronExpression);
        return response;
    }
}
