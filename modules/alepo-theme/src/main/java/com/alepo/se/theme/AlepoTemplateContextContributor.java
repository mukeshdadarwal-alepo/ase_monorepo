package com.alepo.se.theme;

import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.Role;
import com.liferay.portal.kernel.template.TemplateContextContributor;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.WebKeys;
import com.liferay.portal.util.PropsUtil;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.servlet.http.HttpServletRequest;

import org.osgi.service.component.annotations.Component;


@Component(immediate = true, property = "type=" + TemplateContextContributor.TYPE_THEME, service = TemplateContextContributor.class)
public class AlepoTemplateContextContributor implements TemplateContextContributor
{

    @Override
    public void prepare(Map<String, Object> contextObjects, HttpServletRequest httpServletRequest)
    {
        contextObjects.put("sample_text", "This is some sample text");
        contextObjects.put("show_control_menu", canShowControl(httpServletRequest));
        contextObjects.put("globalDateFormat", globalDateFormat());
        contextObjects.put("globalTimeFormat", globalTimeFormat());
        contextObjects.put("globalServerDateTime", globalServerDateTime());
        contextObjects.put("calendarDateFormat", calendarDateFormat());
        contextObjects.put("user_roles", getUserRoles(httpServletRequest));
    }


    private String getUserRoles(HttpServletRequest httpServletRequest)
    {
        try
        {
            List<String> roleSubTypeList = Arrays.asList("Affiliate Admin", "System Admin");
            ThemeDisplay themeDisplay = (ThemeDisplay) httpServletRequest.getAttribute(WebKeys.THEME_DISPLAY);
            Stream<Role> stream = themeDisplay.getUser().getRoles().stream().filter(role -> roleSubTypeList.contains(role.getSubtype()));
            if (stream.count() > 0)
            {
                return StringPool.BLANK;
            }
            else
            {
                return "Roles: " + stream.map(role -> role.getName()).collect(Collectors.joining(", "));
            }
        }
        catch (Exception e)
        {
            return StringPool.BLANK;
        }
    }


    private String globalServerDateTime()
    {
        String dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        try
        {
            dateFormat = AjaxHelper.formatDate(new Date());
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
    private boolean canShowControl(HttpServletRequest httpServletRequest)
    {
        try
        {
            List<String> controlMenuRoleList = Arrays
                    .asList(GetterUtil.get(PropsUtil.get("alepo.control.menu.admin.role"), "Administrator,Power User").split(","));
            ThemeDisplay themeDisplay = (ThemeDisplay) httpServletRequest.getAttribute(WebKeys.THEME_DISPLAY);
            long count = themeDisplay.getUser().getRoles().stream().filter(role -> controlMenuRoleList.contains(role.getName())).count();
            return count > 0;
        }
        catch (Exception e)
        {
            return false;
        }
    }

    /** The Constant logger. */
    private static final Log LOGGER = LogFactoryUtil.getLog(AlepoTemplateContextContributor.class);
}
