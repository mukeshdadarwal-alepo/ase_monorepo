package com.alepo.se.crm.subscriber.web;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.portlet.GenericPortlet;
import com.alepo.se.administrator.utils.ActionResponseClass;
import com.alepo.se.crm.subscriber.action.utils.BulkEmailProcessorHelper;
import com.alepo.se.crm.subscriber.action.utils.BulkSMSProcessorHelper;
import com.alepo.se.extension.constants.RoleBasedAccessConstants;
import com.alepo.se.utils.io.FileUtils;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.model.UserGroupRole;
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


public class ProcessEmailAction extends GenericPortlet
{

    private static Log _log = LogFactoryUtil.getLog(ProcessEmailAction.class);


    @Override
    public ActionResponseClass processSpecific(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String emailTo = "";
        String type = GetterUtil.getString(req.getParameter("type"));
        logger.debug("type : " + type);
        String eventType = req.getParameter("eventType");
        if ("file".equals(type) || "csv-email-userindices".equalsIgnoreCase(type.trim()))
        {
            return fileBulkEmail(req, url, entity);
        }
        else
        {
            emailTo = req.getParameter("to");
            HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
            request.getSession().setAttribute("to", emailTo);
            if (eventType != null && "sendbulkemail".equalsIgnoreCase(eventType.trim()))
            {
                return processBulkEmail(req, url, entity);
            }
            else if (eventType != null && "sendindividualemail".equalsIgnoreCase(eventType.trim()))
            {
                return processIndividualBulkEmail(req, url, entity);
            }
        }
        return new ActionResponseClass(9999, "Invalid Request");
    }


    private ActionResponseClass processIndividualBulkEmail(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String usersString = GetterUtil.getString(req.getParameter("userIndexes"));
        HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
        if (usersString.equals(StringPool.BLANK))
        {
            usersString = GetterUtil.getString(request.getSession().getAttribute("userIndexes") + "");
            if (StringUtils.isEmpty(usersString) || "null".equals(usersString))
            {
                return new ActionResponseClass(9999, "No User Selected");
            }
        }
        HttpSession session = request.getSession();
        String loggedUser = (String) session.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER);
        _log.info("Sending Individual Email to " + usersString + ", Sender User " + loggedUser);
        return processBulkEmail(req, url, entity);
    }


    private ActionResponseClass fileBulkEmail(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        String emailTo = "";
        List<String> dataFileContent = null;
        Map<String, String[]> parameterMap = new TreeMap<String, String[]>(String.CASE_INSENSITIVE_ORDER);
        parameterMap.putAll(req.getParameterMap());
        logger.debug("Data File Content : " + Arrays.asList(parameterMap.get("file")));
        String fileLocation = System.getProperty("catalina.base");
        logger.info("File Location defined in catalina.base : " + fileLocation);
        File f = new File(fileLocation + "/temp.out");
        FileUtils.remoteFileUpload(req, f, "file");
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
            String value = ConfUtil.getInstance().getKeyValue("BulkEmail", propName, "admin.conf");
            int propTimeOut = GetterUtil.getInteger(value);
            if (propTimeOut > roleLimit)
                roleLimit = propTimeOut;
        }
        List<Role> roleids1 = user.getRoles();
        for (Role id : roleids1)
        {
            String propName = id.getName();
            logger.debug("Email Looking for Role Name === " + propName);
            String value = ConfUtil.getInstance().getKeyValue("BulkEmail", propName, "admin.conf");
            int propTimeOut = GetterUtil.getInteger(value);
            if (propTimeOut > roleLimit)
                roleLimit = propTimeOut;
        }
        if (roleLimit == 0)
        {
            return new ActionResponseClass(9999, "You are un-authorized to send bulk Email(s).");
        }
        if (roleLimit < dataSize)
        {
            return new ActionResponseClass(9999,
                    "You are only authorized to send :" + roleLimit + " Email(s), Un-authorized to send " + dataSize + " Email(s)");
        }
        boolean confirmed = GetterUtil.getBoolean(req.getParameter("confirmed"));
        if (!confirmed)
        {
            return new ActionResponseClass(2, "" + dataSize);
        }
        logger.info("dataSize :" + dataSize);
        for (Iterator iterator = dataFileContent.iterator(); iterator.hasNext();)
        {
            String string = (String) iterator.next();
            if (StringUtils.isEmpty(emailTo))
            {
                emailTo = string;
            }
            else
            {
                emailTo = emailTo + ", " + string;
            }
        }
        HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
        if ("csv-email-userindices".equals(req.getParameter("type")))
        {
            request.getSession().setAttribute("userIndexes", emailTo);
            return processIndividualBulkEmail(req, url, entity);
        }
        else
        {
            request.getSession().setAttribute("to", emailTo);
            return processBulkEmail(req, url, entity);
        }
        // return new ActionResponseClass(0, "Email Send Request is Queued for
        // Processing");
    }


    private ActionResponseClass processBulkEmail(ActionRequest req, PortletURL url, Class<?> entity) throws Exception
    {
        HttpSession session= PortalUtil.getHttpServletRequest(req).getSession();
        String propertyFile = System.getProperty("catalina.base") + File.separator + "webapps" + File.separator + req.getContextPath()
                + File.separator + "WEB-INF" + File.separator + "sql" + File.separator + "vanilla-module.properties";
        String type = GetterUtil.getString(req.getParameter("type"));
        String eventType = req.getParameter("eventType");
        /*
         * if ("csv-email-userindices".equals(type)) { } else
         */
        if (!"email".equals(type))
        {
            User user = PortalUtil.getUser(req);
            List<UserGroupRole> roles = UserGroupRoleLocalServiceUtil.getUserGroupRoles(user.getUserId());
            int roleLimit = 0;
            for (UserGroupRole role : roles)
            {
                String propName = role.getRole().getName();
                logger.debug("Email Looking for Role Name === " + propName);
                String value = ConfUtil.getInstance().getKeyValue("BulkEmail", propName, "admin.conf");
                int propTimeOut = GetterUtil.getInteger(value);
                if (propTimeOut > roleLimit)
                    roleLimit = propTimeOut;
            }
            List<Role> roleids1 = user.getRoles();
            for (Role id : roleids1)
            {
                String propName = id.getName();
                logger.debug("Email Looking for Role Name === " + propName);
                String value = ConfUtil.getInstance().getKeyValue("BulkEmail", propName, "admin.conf");
                int propTimeOut = GetterUtil.getInteger(value);
                if (propTimeOut > roleLimit)
                    roleLimit = propTimeOut;
            }
            if (roleLimit == 0)
            {
                return new ActionResponseClass(9999, "You are un-authorized to send bulk E-Mails.");
            }
            int dataSize = 0;
            HttpServletRequest request = PortalUtil.getHttpServletRequest(req);
            if (eventType != null && eventType.trim().equalsIgnoreCase("sendbulkemail"))
            {
                if ("file".equals(type))
                {
                    String emailTo = GetterUtil.getString((String) request.getSession().getAttribute("to"));
                    dataSize = emailTo.split(",").length;
                }
                else
                {
                    BulkSMSProcessorHelper helper = new BulkSMSProcessorHelper(req, propertyFile, false, session);
                    dataSize = helper.getUserBulkSMSCount();
                }
            }
            else if (eventType != null
                    && ("sendindividualemail".equalsIgnoreCase(eventType.trim()) || "csv-email-userindices".equalsIgnoreCase(eventType.trim())))
            {
                String emailTo = GetterUtil.getString(req.getParameter("userIndexes"));
                if (StringUtils.isEmpty(emailTo))
                {
                    emailTo = GetterUtil.getString(req.getAttribute("userIndexes") + "");
                }
                dataSize = emailTo.split(",").length;
            }
            if (roleLimit < dataSize)
            {
                return new ActionResponseClass(9999,
                        "You are only authorized to send:" + roleLimit + " E-Mails, (Un-authorized to send " + dataSize + " E-Mails)");
            }
            boolean confirmed = GetterUtil.getBoolean(req.getParameter("confirmed"));
            if (!confirmed)
            {
                return new ActionResponseClass(2, "" + dataSize);
            }
        }
        new Thread(new BulkEmailProcessorHelper(req, propertyFile, false, session)).start();
        return new ActionResponseClass(0, "Email Send Request is Queued for Processing");
    }
}