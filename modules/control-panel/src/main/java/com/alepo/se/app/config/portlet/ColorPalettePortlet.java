package com.alepo.se.app.config.portlet;

import com.alepo.se.administrator.model.SubSystems;
import com.alepo.se.administrator.service.SubSystemsLocalServiceUtil;
import com.alepo.se.app.config.constants.ColorPalettePortletKeys;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCPortlet;
import com.liferay.portal.kernel.util.ParamUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.servlet.SessionMessages;
import com.liferay.portal.kernel.servlet.SessionErrors;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import javax.portlet.*;
import java.io.IOException;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.administrator.service.persistence.*;
import com.alepo.se.administrator.model.*;
import com.alepo.se.administrator.service.*;
import org.osgi.service.component.annotations.Component;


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
                "javax.portlet.security-role-ref=power-user,user"},
        service = Portlet.class)
public class ColorPalettePortlet extends MVCPortlet
{

    private static final Log _log = LogFactoryUtil.getLog(ColorPalettePortlet.class);
    private static final Pattern COLOR_NAME_PATTERN = Pattern.compile("'([^']+)'\\s*:\\s*\\{");
    private static final Pattern COLOR_SHADE_PATTERN = Pattern.compile("'(\\d+)'\\s*:\\s*'(#[0-9a-fA-F]{6})'");
    private static final String[] REQUIRED_SHADES = {"50", "100", "200", "300", "400", "500", "600", "700", "800", "900", "950"};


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
            if (Validator.isNull(newConfigValue))
            {
                String errorMsg = "Color scheme value cannot be empty";
                _log.error(errorMsg);
                SessionErrors.add(actionRequest, "errorMsg", errorMsg);
                return;
            }
            validateColorPaletteFormat(newConfigValue);
            SystemConfigurations config = createColorPalette(newConfigValue);
            if (config != null)
            {
                SessionMessages.add(actionRequest, "successMsg");
                _log.info("Color scheme updated successfully");
            }
        }
        catch (Exception e)
        {
            String errorMsg = e.getMessage();
            _log.error("Error updating color scheme: " + errorMsg, e);
            SessionErrors.add(actionRequest, "errorMsg", errorMsg);
        }
    }


    private void validateColorPaletteFormat(String input) throws RuntimeException
    {
        if (input == null || input.trim().isEmpty())
        {
            throw new RuntimeException("Color palette cannot be empty");
        }
        // Split input into color definitions
        String[] colorBlocks = input.split("\\},");
        if (colorBlocks.length == 0)
        {
            throw new RuntimeException("No color definitions found");
        }
        for (String colorBlock : colorBlocks)
        {
            if (colorBlock.trim().isEmpty())
            {
                continue;
            }
            Matcher colorNameMatcher = COLOR_NAME_PATTERN.matcher(colorBlock);
            if (!colorNameMatcher.find())
            {
                throw new RuntimeException("Invalid color name format. Expected format: 'colorName': {");
            }
            for (String shade : REQUIRED_SHADES)
            {
                String shadePattern = "'" + shade + "'\\s*:\\s*'#[0-9a-fA-F]{6}'";
                if (!Pattern.compile(shadePattern).matcher(colorBlock).find())
                {
                    throw new RuntimeException("Missing or invalid shade '" + shade + "' for color '" + colorNameMatcher.group(1) + "'");
                }
            }
            Matcher shadeMatcher = COLOR_SHADE_PATTERN.matcher(colorBlock);
            while (shadeMatcher.find())
            {
                String hexCode = shadeMatcher.group(2);
                if (!hexCode.matches("#[0-9a-fA-F]{6}"))
                {
                    throw new RuntimeException("Invalid hex color code format: " + hexCode);
                }
            }
        }
    }


    public SystemConfigurations createColorPalette(String newConfigValue) throws PortalException
    {
        SystemConfigurationsPK systemConfigurationsPK = new SystemConfigurationsPK();
        long subSystemIndex = SubSystemsLocalServiceUtil.getSubSystemses(0, SubSystemsLocalServiceUtil.getSubSystemsesCount()).stream()
                .filter(subSystem -> "Admin".equals(subSystem.getSubSystemId())).map(SubSystems::getSubSystemIndex).findFirst().orElse(1l);
        systemConfigurationsPK.setSubSystemIndex(subSystemIndex);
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