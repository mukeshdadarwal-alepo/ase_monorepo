package com.alepo.se.theme;

import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.RoleLocalServiceUtil;
import com.liferay.portal.kernel.template.TemplateContextContributor;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.util.PropsUtil;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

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


    private boolean canShowControl(HttpServletRequest httpServletRequest)
    {
        try
        {
            User user = PortalUtil.getUser(httpServletRequest);
            String[] names = GetterUtil.get(PropsUtil.get("alepo.control.menu.admin.role"), "Administrator,Power User").split(",");
            return RoleLocalServiceUtil.hasUserRoles(user.getUserId(), PortalUtil.getDefaultCompanyId(), names, false);
        }
        catch (PortalException | NullPointerException e)
        {
            return false;
        }
    }

    /** The Constant logger. */
    private static final Log LOGGER = LogFactoryUtil.getLog(AlepoTemplateContextContributor.class);
}
