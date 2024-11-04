package com.alepo.se.rest.api.util;

import com.alepo.se.workflow.pojo.Subsystem;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.audit.AuditRequestThreadLocal;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.UserLocalServiceUtil;
import com.liferay.portal.kernel.servlet.PortalSessionContext;
import com.liferay.portal.kernel.servlet.PortalSessionThreadLocal;
import com.liferay.portal.kernel.servlet.SessionMessages;
import com.liferay.portal.kernel.util.GetterUtil;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.ws.rs.core.MultivaluedMap;


public class RestUtil
{

    private final static Log logger_ = LogFactoryUtil.getLog(RestUtil.class);


    public static boolean validateQueryParam(MultivaluedMap<String, String> queryParams, String[] requiredKeys, boolean allowNone)
    {
        boolean isRequiredKeyExist = true;
        for (String key : requiredKeys)
        {
            if (!queryParams.containsKey(key))
            {
                isRequiredKeyExist = false;
                break;
            }
        }
        if (queryParams.size() == 0 && allowNone)
        {
            return true;
        }
        else if (!isRequiredKeyExist)
        {
            queryParams.add("invalidQueryParam", GetterUtil.getString(queryParams.entrySet().stream().findFirst().get().getKey(), StringPool.BLANK));
        }
        return isRequiredKeyExist;
    }
    /**
     * Clears and invalidates the HTTP session associated with the given request. This
     * method performs thorough cleanup of session-related data and contexts.
     *
     * @param httpServletRequest The HTTP servlet request object
     */
    public static void clearAndInvalidateSession(HttpServletRequest httpServletRequest)
    {
        logger_.trace("trying to clear and invalidate the session ");
        HttpSession session = httpServletRequest.getSession(false);
        if (session != null)
        {
            session.setMaxInactiveInterval(1);
            httpServletRequest.removeAttribute("HTTPS_INITIAL");
            PortalSessionContext.remove(session.getId());
            SessionMessages.clear(httpServletRequest);
            session.invalidate();
        }
        AuditRequestThreadLocal.removeAuditThreadLocal();
        ServiceContextThreadLocal.pushServiceContext(null);
        if (PortalSessionThreadLocal.getHttpSession() != null)
        {
            PortalSessionThreadLocal.setHttpSession(null);
        }
    }


    public static boolean hasAllowedApiRole(long companyId, long userId)
    {
        boolean isUserHasAllowedApiRoles = false;
        String[] allowedRoles = Subsystem.ALLOWED_API_ROLES_FOR_API.split(",");
        for (String allowedRole : allowedRoles)
        {
            try
            {
                if (UserLocalServiceUtil.hasRoleUser(companyId, allowedRole, userId, true))
                {
                    isUserHasAllowedApiRoles = true;
                    return isUserHasAllowedApiRoles;
                }
            }
            catch (PortalException e)
            {
                logger_.error("unable to validate role " + allowedRole);
            }
        }
        return isUserHasAllowedApiRoles;
    }
}
