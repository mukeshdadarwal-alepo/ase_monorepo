package com.alepo.se.theme;

import com.alepo.se.administrator.service.SystemConfigurationsLocalService;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.utils.constants.StringPoolExt;
import com.alepo.se.workflow.license.LicenseUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.document.library.kernel.exception.NoSuchFileEntryException;
import com.liferay.document.library.kernel.model.DLFolderConstants;
import com.liferay.document.library.kernel.service.DLAppLocalService;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.module.framework.ModuleServiceLifecycle;
import com.liferay.portal.kernel.repository.model.FileEntry;
import com.liferay.portal.kernel.template.TemplateContextContributor;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.CookieKeys;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.WebKeys;
import com.liferay.portal.util.PropsUtil;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


@Component(immediate = true, property = "type=" + TemplateContextContributor.TYPE_THEME, service = TemplateContextContributor.class)
public class AlepoTemplateContextContributor implements TemplateContextContributor
{

    //
    @Reference(target = ModuleServiceLifecycle.PORTAL_INITIALIZED)
    private ModuleServiceLifecycle _portalInitialized;
    // Liferay lifecycle service
    @Reference(target = ModuleServiceLifecycle.PORTLETS_INITIALIZED)
    private ModuleServiceLifecycle _portletsInitialized;
    // Liferay lifecycle service
    @Reference(target = ModuleServiceLifecycle.SYSTEM_CHECK)
    private ModuleServiceLifecycle _systmeCheckInitialized;
    @Reference
    SystemConfigurationsLocalService systemConfigurationsLocalService;
    private static final String DEFAULT_COLOR_SCHEME = "'bay-of-many': {'50': '#eff6ff','100': '#dbebfe','200': '#c0ddfd','300': '#94c8fc','400': '#62a9f8','500': '#3d87f4','600': '#2769e9','700': '#1f54d6','800': '#2045ad','900': '#1f3d88','950': '#182753'}";
    @Reference
    private DLAppLocalService dlAppLocalService;


    @Activate
    public void activate()
    {
        LOGGER.info(" activate() ");
    }


    @Override
    public void prepare(Map<String, Object> contextObjects, HttpServletRequest httpServletRequest)
    {
        ThemeDisplay themeDisplay = (ThemeDisplay) httpServletRequest.getAttribute(WebKeys.THEME_DISPLAY);
        HttpSession session = themeDisplay.getRequest().getSession();
        contextObjects.put("sample_text", "This is some sample text");
        contextObjects.put("show_control_menu", canShowControl(themeDisplay.getUser()));
        contextObjects.put("globalDateFormat", globalDateFormat());
        contextObjects.put("globalTimeFormat", globalTimeFormat());
        contextObjects.put("globalServerDateTime", globalServerDateTime());
        contextObjects.put("calendarDateFormat", calendarDateFormat());
        String userRoles = getRoles(themeDisplay.getUser());
        contextObjects.put("user_roles", userRoles);
        contextObjects.put("last_login_time", getLastLogin(themeDisplay.getUser()));
        contextObjects.put("toastTimeProperty", getToastTimeProperty());
        contextObjects.put("logo_light_path", getLogoUrl(themeDisplay, "logo-light"));
        contextObjects.put("logo_dark_path", getLogoUrl(themeDisplay, "logo-dark"));
        boolean isDarkTheme = GetterUtil.getBoolean(CookieKeys.getCookie(httpServletRequest, "darkTheme"), false);
        contextObjects.put("initial_logo_path", isDarkTheme ? getLogoUrl(themeDisplay, "logo-dark") : getLogoUrl(themeDisplay, "logo-light"));
        contextObjects.put("is_dark_theme", isDarkTheme);
        // If the user is logged in , then read the session varible which was set in
        // LicenseInfoTrackerOnLoginEvent, else read it directly from LicenseUtil. As
        // LicenseUtil.getMessageToSend() is heavy operation to perform which adversaly
        // impacts the loading time of the portal
        if (themeDisplay.isSignedIn())
        {
            contextObjects.put("license_expiration_message",
                    GetterUtil.getString(session.getAttribute("license_expiration_message_session"), StringPool.BLANK));
            prepareAgentAssistContext(contextObjects, userRoles, session, httpServletRequest);
        }
        else
        {
            contextObjects.put("license_expiration_message", LicenseUtil.getMessageToSend());
        }
        assignColors(contextObjects);
    }


    private void prepareAgentAssistContext(Map<String, Object> contextObjects, String userRoles, HttpSession session, HttpServletRequest request)
    {
        boolean isAgentAssistEnabled = GetterUtil
                .getBoolean(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "AgentAssist", "AgentAssistEnabled"), false);
        String aiAssistantSlug = GetterUtil.getString(
                SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "AgentAssist", "aiAssistantSlug"), StringPoolExt.BLANK);
        String aiAssistantDomain = GetterUtil.getString(
                SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "AgentAssist", "aiAssistantDomain"), StringPoolExt.BLANK);
        if (isAgentAssistEnabled && StringUtils.isNotBlank(aiAssistantSlug) && StringUtils.isNotBlank(aiAssistantDomain))
        {
            String[] agentAssistSupportedRoles = GetterUtil
                    .getString(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "AgentAssist", "AgentAssistSupportedRoles"),
                            StringPoolExt.BLANK)
                    .split(StringPoolExt.COMMA);
            String[] roles = userRoles.split(StringPoolExt.COMMA);
            boolean rolesMatch = (agentAssistSupportedRoles.length == 0 || agentAssistSupportedRoles[0].isEmpty())
                    || Arrays.stream(roles).map(String::trim).anyMatch(
                            role -> Arrays.stream(agentAssistSupportedRoles).map(String::trim).anyMatch(supportedRole -> supportedRole.equals(role)));
            if (rolesMatch)
            {
                contextObjects.put("is_aiAgentAssist_enabled", true);
                contextObjects.put("ai_assistant_slug", aiAssistantSlug);
                contextObjects.put("ai_assistant_domain", aiAssistantDomain);
                String accessToken = (String) session.getAttribute("accessToken");
                if (StringUtils.isNotBlank(accessToken))
                {
                    contextObjects.put("authToken", accessToken);
                }
                else
                {
                    LOGGER.warn("No token found in session for AI Assistant.");
                }
                contextObjects.put("company_domain", request.getServerName());
                contextObjects.put("server_port", request.getServerPort());
            }
        }
    }


    private String getLogoUrl(ThemeDisplay themeDisplay, String defaultFileName)
    {
        String fileName = defaultFileName.replace(".png", "");
        // Check theme settings for custom logo file names
        if ("logo-light".equals(fileName))
        {
            String lightLogo = themeDisplay.getThemeSetting("light-logo");
            fileName = (lightLogo != null && !lightLogo.isEmpty()) ? lightLogo : fileName;
        }
        else if ("logo-dark".equals(fileName))
        {
            String darkLogo = themeDisplay.getThemeSetting("dark-logo");
            fileName = (darkLogo != null && !darkLogo.isEmpty()) ? darkLogo : fileName;
        }
        try
        {
            // Attempt to get the file from the Document Library root
            FileEntry fileEntry = dlAppLocalService.getFileEntry(themeDisplay.getScopeGroupId(), DLFolderConstants.DEFAULT_PARENT_FOLDER_ID,
                    fileName);
            // Generate the URL for the file
            String url = "/documents/" + themeDisplay.getScopeGroupId() + "/" + fileEntry.getFolderId() + "/" + fileEntry.getTitle();
            LOGGER.debug("Logo URL generated: " + url);
            return url;
        }
        catch (NoSuchFileEntryException e)
        {
            // This is an expected scenario when the file doesn't exist, so we'll log it
            // as INFO
            LOGGER.trace("Logo not found in Document Library. Using default path.");
        }
        catch (PortalException e)
        {
            LOGGER.warn("Unexpected error retrieving logo image from Document Library");
        }
        // Fallback to the default logo in the theme
        return themeDisplay.getPathThemeImages() + "/logo/" + defaultFileName + ".png";
    }


    private void assignColors(Map<String, Object> contextObjects)
    {
        Map<String, String> colorMap = parseColorConfig(
                GetterUtil.getString(systemConfigurationsLocalService.get("colorScheme"), DEFAULT_COLOR_SCHEME));
        if (!colorMap.isEmpty())
        {
            contextObjects.put("alepoColor50", colorMap.get("50"));
            contextObjects.put("alepoColor100", colorMap.get("100"));
            contextObjects.put("alepoColor200", colorMap.get("200"));
            contextObjects.put("alepoColor300", colorMap.get("300"));
            contextObjects.put("alepoColor400", colorMap.get("400"));
            contextObjects.put("alepoColor500", colorMap.get("500"));
            contextObjects.put("alepoColor600", colorMap.get("600"));
            contextObjects.put("alepoColor700", colorMap.get("700"));
            contextObjects.put("alepoColor800", colorMap.get("800"));
            contextObjects.put("alepoColor900", colorMap.get("900"));
            contextObjects.put("alepoColor950", colorMap.get("950"));
        }
    }


    private Map<String, String> parseColorConfig(String colorConfig)
    {
        Map<String, String> colorMap = new HashMap<>();
        int startIndex = colorConfig.indexOf("{");
        int endIndex = colorConfig.lastIndexOf("}");
        if (startIndex != -1 && endIndex != -1 && startIndex < endIndex)
        {
            // Extract the content inside the curly braces, if curly braces are added in
            // input
            colorConfig = colorConfig.substring(startIndex + 1, endIndex).trim();
        }
        String[] colorPairs = colorConfig.split(",");
        for (String colorPair : colorPairs)
        {
            String[] parts = colorPair.trim().split(":");
            if (parts.length == 2)
            {
                String key = parts[0].trim().replace("'", "");
                String value = parts[1].trim().replace("'", "");
                colorMap.put(key, value);
            }
        }
        return colorMap;
    }


    private Object getLastLogin(User user)
    {
        String dateFormat = StringPool.BLANK;
        try
        {
            dateFormat = AjaxHelper.formatDate(user.getLastLoginDate());
        }
        catch (Exception e)
        {
            LOGGER.error("Administrator module not initialized ! Exception:" + e.getMessage());
            // dateFormat = "First Login";
            dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        }
        return dateFormat;
    }


    private String globalServerDateTime()
    {
        String dateFormat = StringPool.BLANK;
        try
        {
            dateFormat = AjaxHelper.getCurrentDateTimeAsString();
        }
        catch (Exception e)
        {
            LOGGER.error("Administrator module not initialized ! Exception:" + e.getMessage());
            dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        }
        return dateFormat;
    }


    private String globalTimeFormat()
    {
        String dateFormat = "HH:mm:ss";
        try
        {
            dateFormat = AjaxHelper.getAlepoTimeFormat();
        }
        catch (SystemException e)
        {
            LOGGER.error("Administrator module not initialized ! SystemException:" + e.getMessage());
        }
        catch (Exception e)
        {
            LOGGER.error("Administrator module not initialized ! Exception:" + e.getMessage());
        }
        return dateFormat;
    }


    private String globalDateFormat()
    {
        String dateFormat = "yyyy-MM-dd";
        try
        {
            dateFormat = AjaxHelper.getAlepoDateFormat();
        }
        catch (SystemException e)
        {
            LOGGER.error("Administrator module not initialized ! SystemException:" + e.getMessage());
        }
        catch (Exception e)
        {
            LOGGER.error("Administrator module not initialized ! Exception:" + e.getMessage());
        }
        return dateFormat;
    }


    private String calendarDateFormat()
    {
        String dateFormat = "dd-M-yy";
        try
        {
            dateFormat = AjaxHelper.getAlepoJavaScriptDateFormat();
        }
        catch (SystemException e)
        {
            LOGGER.error("Administrator module not initialized ! SystemException:" + e.getMessage());
        }
        catch (Exception e)
        {
            LOGGER.error("Administrator module not initialized ! Exception:" + e.getMessage());
        }
        return dateFormat;
    }


    /**
     * The data read from portal-ext.properties should be read from Theme configuration
     *
     * @param httpServletRequest
     * @return
     */
    private boolean canShowControl(User user)
    {
        try
        {
            List<String> controlMenuRoleList = Arrays
                    .asList(GetterUtil.get(PropsUtil.get("alepo.control.menu.admin.role"), "Administrator,Power User").split(","));
            long count = user.getRoles().stream().filter(role -> controlMenuRoleList.contains(role.getName())).count();
            return count > 0;
        }
        catch (Exception e)
        {
            return false;
        }
    }


    private String getRoles(User user)
    {
        try
        {
            return user.getRoles().stream().filter(role -> !role.getName().equalsIgnoreCase("User")).map(role -> role.getName())
                    .collect(Collectors.joining(","));
        }
        catch (Exception e)
        {
            return "";
        }
    }


    /**
     * Retrieves the toast time duration from properties.
     * 
     * @return the toast time duration as a {@link String}, or an empty string if property
     *         not found.
     */
    private String getToastTimeProperty()
    {
        String toastTime = PropsUtil.get("toaster.message.duration");
        return toastTime != null ? toastTime : (String) StringPoolExt.EMPTY;
    }

    /** The Constant logger. */
    private static final Log LOGGER = LogFactoryUtil.getLog(AlepoTemplateContextContributor.class);
}
