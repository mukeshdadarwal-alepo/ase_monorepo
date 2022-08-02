/*
 * Alepo Copyright
 */
package com.alepo.se.notification.web.portlet;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.json.JSONFactoryUtil;
import com.liferay.portal.kernel.json.JSONObject;
import com.liferay.portal.kernel.util.GetterUtil;

import java.text.ParseException;
import java.util.Date;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;

import org.apache.commons.lang.StringUtils;


// TODO: Auto-generated Javadoc
/**
 * The class CronBuilderAction is used to build and validate the cron expression.
 */
@Deprecated
public class CronBuilderPortlet extends GenericPortlet
{

    /*
     * (non-Javadoc)
     * 
     * @see com.alepo.action.GenericAction#processSpecific(javax.portlet.ActionRequest,
     * javax.portlet.PortletURL, java.lang.Class) This method is moved to
     * ScheduledEventPortlet class
     */
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String cmd = GetterUtil.getString(req.getParameter("CMD"));
        if (cmd.equalsIgnoreCase("build"))
        {
            return buildAndValidateExpression(req);
        }
        return new ActionResponseClass(99999, "Invalid CMD");
    }


    /**
     * Builds and validates the cron expression.
     *
     * @param req the req
     * @return the action response class
     * @throws ParseException the parse exception
     * @throws AlepoCustomException the alepo custom exception
     */
    private ActionResponseClass buildAndValidateExpression(ActionRequest req) throws ParseException, AlepoCustomException
    {
        String cronExpression = GetterUtil.getString(req.getParameter("cronExpression"));
        if (StringUtils.isEmpty(cronExpression))
        {
            throw new AlepoCustomException("Invalid cron expression");
        }
        JSONObject additionalAttributes = JSONFactoryUtil.createJSONObject();
        StringBuilder nextFireDates = new StringBuilder();
        // TODO: compiler resolve
        // CronExpression exp = new CronExpression(cronExpression);
        Date dd = new Date();
        additionalAttributes.put("startDate", AjaxHelper.formatDate(dd));
        for (int itrator = 1; itrator <= 8; itrator++)
        {
            // dd = exp.getNextValidTimeAfter(dd);
            nextFireDates.append(itrator + ". " + AjaxHelper.formatDate(dd) + "</br>");
            dd.setTime(dd.getTime() + 1000);
        }
        ActionResponseClass response = new ActionResponseClass(0, "Request processed successfully");
        additionalAttributes.put("nextFireDates", nextFireDates.toString());
        additionalAttributes.put("cronExpression", cronExpression);
        response.setAdditionalAttributes(additionalAttributes);
        return response;
    }
}
