package com.alepo.se.app.config.portlet;

import com.alepo.se.app.config.constants.ColorPalettePortletKeys;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.ParamUtil;
import org.osgi.service.component.annotations.Component;

import javax.portlet.*;
import java.io.IOException;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.persistence.*;
import com.alepo.se.administrator.model.*;
import com.alepo.se.administrator.service.*;


/**
 * @author jitendra.jaware
 */
@Component(
        property = {"com.liferay.portlet.add-default-resource=true", "com.liferay.portlet.display-category=category.hidden",
                "com.liferay.portlet.header-portlet-css=/css/main.css", "com.liferay.portlet.layout-cacheable=true",
                "com.liferay.portlet.private-request-attributes=false", "com.liferay.portlet.private-session-attributes=false",
                "com.liferay.portlet.render-weight=50", "com.liferay.portlet.use-default-template=true", "javax.portlet.display-name=ColorPalette",
                "javax.portlet.expiration-cache=0", "javax.portlet.init-param.template-path=/", "javax.portlet.init-param.view-template=/view.jsp",
                "javax.portlet.name=" + ColorPalettePortletKeys.COLORPALETTE, "javax.portlet.resource-bundle=content.Language",
                "javax.portlet.security-role-ref=power-user,user",}, service = Portlet.class)
public class ColorPalettePortlet extends MVCPortlet
{

    @Override
    public void doView(RenderRequest renderRequest, RenderResponse renderResponse) throws IOException, PortletException
    {
        String colorScheme = ConfUtil.get("colorScheme");
        renderRequest.setAttribute("colorSchemeValue", colorScheme);
        getPortletContext().getRequestDispatcher("/view.jsp").include(renderRequest, renderResponse);
    }


    @Override
    public void processAction(ActionRequest actionRequest, ActionResponse actionResponse) throws IOException, PortletException
    {
        String newConfigValue = ParamUtil.getString(actionRequest, "description");
        try
        {
            createColorPalette(newConfigValue);
        }
        catch (RuntimeException e)
        {
            actionResponse.setRenderParameter("errorMessage", "Validation Error: " + e.getMessage());
        }
    }


    public SystemConfigurations createColorPalette(String newConfigValue) throws RuntimeException
    {
        SystemConfigurationsPK systemConfigurationsPK = new SystemConfigurationsPK();
        systemConfigurationsPK.setSubSystemIndex(1);
        systemConfigurationsPK.setConfigGroup("Misc");
        systemConfigurationsPK.setConfigKey("colorScheme");
        SystemConfigurations config = null;
        try
        {
            config = SystemConfigurationsLocalServiceUtil.getSystemConfigurations(systemConfigurationsPK);
        }
        catch (PortalException e)
        {
            config = SystemConfigurationsLocalServiceUtil.createSystemConfigurations(systemConfigurationsPK);
        }
        config.setConfigValue(newConfigValue);
        return SystemConfigurationsLocalServiceUtil.updateSystemConfigurations(config);
    }
}