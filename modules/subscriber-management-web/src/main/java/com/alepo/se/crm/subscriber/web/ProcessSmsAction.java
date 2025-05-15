package com.alepo.se.crm.subscriber.web;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.subscriber.action.utils.BulkSMSProcessorHelper;
import com.alepo.se.extension.constants.RoleBasedAccessConstants;
import com.alepo.se.utils.io.FileUtils;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.model.UserGroupRole;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.service.UserGroupRoleLocalServiceUtil;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;

import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.portlet.ActionRequest;
import javax.portlet.PortletURL;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;


/**
 * The ProcessSmsAction class extends the GenericPortlet class to provide SMS processing
 * capabilities. It includes methods to handle different types of SMS processing requests
 * such as individual, bulk, or file-based SMS actions. The class is designed to be used
 * within a portlet environment where SMS processing is needed.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class ProcessSmsAction extends GenericPortlet
{

    private static Log _log = LogFactoryUtil.getLog(ProcessSmsAction.class);


    /**
     * Processes a specific type of SMS request, identified by the ActionRequest
     * parameters, and generates a PortletURL for the response. This method may handle
     * specialized SMS processing scenarios. Exception handling is included to address any
     * potential processing issues.
     *
     * @param req The ActionRequest containing the details for processing the specific SMS
     *            type.
     * @param url The PortletURL to which the response should be directed.
     * @param entity The class of the entity associated with the SMS processing.
     * @return An instance of ActionResponseClass containing the outcome of processing the
     *         specific SMS request.
     * @throws Exception if there is an error during the processing of the specific SMS
     *             request.
     *
     * @AIGeneratedComment.
     */
    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String mobileNo = "";
        String eventType = GetterUtil.getString(req.getParameter("eventType"));
        String sendtype = req.getParameter("sendtype");
        mobileNo = req.getParameter("smsTo");
        logger.debug("type : " + sendtype);
        HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
        request.getSession().setAttribute("smsTo", mobileNo);
        if (null != sendtype && (sendtype.equals("file") || sendtype.equals("csv-sms-userindices")))
        {
            return processFileSMS(req, url, entity, sendtype);
        }
        else
        {
            if (eventType.trim().equalsIgnoreCase("sendindividualsms"))
            {
                return processIndividualSMS(req, url, entity);
            }
            else if (eventType.trim().equalsIgnoreCase("sendbulksms"))
            {
                return processBulkSMS(req, url, entity);
            }
            else
            {
                return new ActionResponseClass(9999, "Event [" + eventType + "] - Not supported");
            }
        }
    }


    /**
     * Processes individual SMS messages by handling the ActionRequest and generating a
     * PortletURL. This method is tailored for operations on single SMS messages, such as
     * sending or updating a specific record. It includes exception handling for any
     * processing errors that may occur.
     *
     * @param req The ActionRequest containing the necessary data for processing the
     *            individual SMS.
     * @param url The PortletURL to which the response should be directed.
     * @param entity The class of the entity related to the SMS processing.
     * @return An instance of ActionResponseClass containing the result of the individual
     *         SMS processing.
     * @throws Exception if there is an error during the individual SMS processing.
     *
     * @AIGeneratedComment.
     */
    private ActionResponseClass processIndividualSMS(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String usersString = GetterUtil.getString(req.getParameter("userIndexes"));
        if (StringUtils.isEmpty(usersString))
        {
            HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
            HttpSession session = request.getSession();
            usersString = session.getAttribute("userIndexes") + "";
            if (StringUtils.isEmpty(usersString) || usersString.equals("null"))
            {
                return new ActionResponseClass(9999, "No User Selected");
            }
        }
        HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
        HttpSession session = request.getSession();
        String loggedUser = (String) session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER);
        _log.info("Sending Individual SMS to " + usersString + ", Sender User " + loggedUser);
        session.setAttribute("userIndexes", usersString);
        return processBulkSMS(req, url, entity);
    }


    /**
     * Processes SMS requests that are based on file inputs, such as uploading a file with
     * multiple SMS messages. It handles the ActionRequest, generates a PortletURL, and
     * uses the specified send type. Exceptions are thrown for any issues encountered
     * during the file processing.
     *
     * @param req The ActionRequest containing the file and data for processing the SMS.
     * @param url The PortletURL to which the response should be directed.
     * @param entity The class of the entity related to the SMS processing.
     * @param sendtype The type of sending operation to be performed.
     * @return An instance of ActionResponseClass containing the result of the file-based
     *         SMS processing.
     * @throws Exception if there is an error during the file SMS processing.
     *
     * @AIGeneratedComment.
     */
    private ActionResponseClass processFileSMS(ActionRequest req, PortletURL url, Class<?> entity, String sendtype) throws Exception
    {
        // if confirm and has limit less than allowed...
        String inputString = "";
        String send_type = sendtype;
        List<String> dataFileContent = null;
        /**
         * Initializes a TreeMap to store parameter names and values with case-insensitive
         * ordering. This is typically used to handle HTTP request parameters where the
         * case of the parameter names should not affect the retrieval of the values.
         *
         * @AIGeneratedComment.
         */
        Map<String, String[]> parameterMap = new TreeMap<String, String[]>(String.CASE_INSENSITIVE_ORDER);
        parameterMap.putAll(req.getParameterMap());
        logger.debug("Data File Content : " + Arrays.asList(parameterMap.get("smsfile")));
        String fileLocation = System.getProperty("catalina.base");
        logger.info("File Location defined in catalina.base : " + fileLocation);
        File f = new File(fileLocation + "/temp.out");
        FileUtils.remoteFileUpload(req, f, "smsfile");
        dataFileContent = FileUtils.readContents(f);
        int dataSize = dataFileContent.size();
        // role limit....
        User user = PortalUtil.getUser(req);
        List<UserGroupRole> roles = UserGroupRoleLocalServiceUtil.getUserGroupRoles(user.getUserId());
        int roleLimit = 0;
        for (UserGroupRole role : roles)
        {
            String propName = role.getRole().getName();
            logger.debug("Email Looking for Role Name === " + propName);
            String value = ConfUtil.getInstance().getKeyValue("BulkSMS", propName, "admin.conf");
            int propTimeOut = GetterUtil.getInteger(value);
            if (propTimeOut > roleLimit)
                roleLimit = propTimeOut;
        }
        long[] roleids1 = user.getRoleIds();
        for (long id : roleids1)
        {
            String propName = RoleLocalServiceUtil.getRole(id).getName();
            logger.debug("Email Looking for Role Name === " + propName);
            String value = ConfUtil.getInstance().getKeyValue("BulkSMS", propName, "admin.conf");
            int propTimeOut = GetterUtil.getInteger(value);
            if (propTimeOut > roleLimit)
                roleLimit = propTimeOut;
        }
        if (roleLimit == 0)
        {
            return new ActionResponseClass(9999, "You are un-authorized to send bulk SMS.");
        }
        if (roleLimit < dataSize)
        {
            return new ActionResponseClass(9999,
                    "You are only authorized to send :" + roleLimit + " SMS, Un-authorized to send " + dataSize + " SMS");
        }
        boolean confirmed = GetterUtil.getBoolean(req.getParameter("confirmed"));
        if (!confirmed)
        {
            return new ActionResponseClass(2, "" + dataSize);
        }
        logger.info("dataSize :" + dataSize);
        if (send_type == null)
        {
            send_type = "file";
            logger.info("sendtype found NULL ; defaulting it to: '" + send_type + "'");
        }
        for (Iterator iterator = dataFileContent.iterator(); iterator.hasNext();)
        {
            String string = (String) iterator.next();
            if (StringUtils.isEmpty(inputString))
            {
                inputString = string;
            }
            else
            {
                inputString = inputString + ", " + string;
            }
        }
        if (!StringUtils.isEmpty(inputString) && send_type.equals("file"))
        {
            HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
            request.getSession().setAttribute("smsTo", inputString);
            processBulkSMS(req, url, entity);
        }
        else if (!StringUtils.isEmpty(inputString) && send_type.equals("csv-sms-userindices"))
        {
            HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
            request.getSession().setAttribute("userIndexes", inputString);
            processIndividualSMS(req, url, entity);
        }
        return new ActionResponseClass(0, "SMS Send Request is Queued for Processing");
    }


    /**
     * Processes bulk SMS requests by handling the relevant ActionRequest and generating a
     * PortletURL. This method is intended for bulk operations on SMS messages and may
     * involve operations such as batch sending or updating multiple SMS records at once.
     * Exception handling is required due to potential issues during processing.
     *
     * @param req The ActionRequest containing the necessary data for processing the bulk
     *            SMS.
     * @param url The PortletURL to which the response should be directed.
     * @param entity The class of the entity related to the SMS processing.
     * @return An instance of ActionResponseClass containing the result of the bulk SMS
     *         processing.
     * @throws Exception if there is an error during the bulk SMS processing.
     *
     * @AIGeneratedComment.
     */
    private ActionResponseClass processBulkSMS(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        HttpSession session = PortalUtil.getHttpServletRequest(req).getSession();
        String propertyFile = System.getProperty("catalina.base") + File.separator + "webapps" + File.separator + req.getContextPath()
                + File.separator + "WEB-INF" + File.separator + "sql" + File.separator + "vanilla-module.properties";
        String eventType = req.getParameter("eventType");
        User user = PortalUtil.getUser(req);
        List<UserGroupRole> roles = UserGroupRoleLocalServiceUtil.getUserGroupRoles(user.getUserId());
        int roleLimit = 0;
        for (UserGroupRole role : roles)
        {
            String propName = role.getRole().getName();
            logger.debug("SMS Looking for Role Name === " + propName);
            String value = ConfUtil.getInstance().getKeyValue("BulkSMS", propName, "admin.conf");
            int propTimeOut = GetterUtil.getInteger(value);
            if (propTimeOut > roleLimit)
                roleLimit = propTimeOut;
        }
        logger.debug("gettind data for sms" + roleLimit);
        List<Role> roleids = user.getRoles();
        for (Role id : roleids)
        {
            String propName = id.getName();
            logger.debug("Checking Role [ " + propName + "] in configuration");
            String value = ConfUtil.getInstance().getKeyValue("BulkSMS", propName, "admin.conf");
            int propTimeOut = GetterUtil.getInteger(value);
            if (propTimeOut > roleLimit)
                roleLimit = propTimeOut;
        }
        if (roleLimit == 0)
        {
            return new ActionResponseClass(9999, "You are un-authorized to send bulk SMS.");
        }
        int dataSize = 0;
        String type = GetterUtil.getString(req.getParameter("sendtype"));
        logger.info("eventType: " + eventType);
        if (eventType != null && !eventType.trim().equalsIgnoreCase("sendindividualsms"))
        {
            if (type.equals("user"))
            {
                BulkSMSProcessorHelper helper = new BulkSMSProcessorHelper(req, propertyFile, false, session, CompanyThreadLocal.getCompanyId());
                dataSize = helper.getUserBulkSMSCount();
            }
            else if (type.equals("mobile"))
            {
                String smsTo = GetterUtil.getString(req.getParameter("toMobile"));
                dataSize = smsTo.split(",").length;
            }
        }
        else
        {
            String smsTo = GetterUtil.getString(req.getParameter("userIndexes"));
            dataSize = smsTo.split(",").length;
        }
        if (roleLimit < dataSize)
        {
            return new ActionResponseClass(9999,
                    "You are only authorized to send :" + roleLimit + " SMS (Un-authorized to send " + dataSize + " SMS)");
        }
        boolean confirmed = GetterUtil.getBoolean(req.getParameter("confirmed"));
        if (!confirmed)
        {
            return new ActionResponseClass(2, "" + dataSize);
        }
        new Thread(new BulkSMSProcessorHelper(req, propertyFile, false, session, CompanyThreadLocal.getCompanyId())).start();
        return new ActionResponseClass(0, "Send SMS Request is queued for processing");
    }
}