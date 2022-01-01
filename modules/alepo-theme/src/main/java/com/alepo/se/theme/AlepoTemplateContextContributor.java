package com.alepo.se.theme;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.PortalException;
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
        contextObjects.put("globalDateFormat", AjaxHelper.getAlepoDateFormat());
        contextObjects.put("globalTimeFormat", AjaxHelper.getAlepoTimeFormat());
        contextObjects.put("globalServerDateTime", AjaxHelper.formatDate(new Date()));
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
}
