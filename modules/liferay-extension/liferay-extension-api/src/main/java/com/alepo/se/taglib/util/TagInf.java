package com.alepo.se.taglib.util;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.theme.PortletDisplay;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.WebKeys;

import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;


public interface TagInf
{

    /** The _logger. */
    Log _logger = LogFactoryUtil.getLog(TagInf.class);


    /**
     * Returns the name space.
     *
     * @return the name space
     */
    public default String getNameSpace(ServletRequest servletRequest)
    {
        String nameSpace = "";
        try
        {
            HttpServletRequest request = (HttpServletRequest) servletRequest;
            ThemeDisplay themeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
            PortletDisplay portletDisplay = themeDisplay.getPortletDisplay();
            nameSpace = portletDisplay.getNamespace();
        }
        catch (Exception ex)
        {
            _logger.error(ex);
        }
        return nameSpace;
    }


    public default String getPortletId(ServletRequest servletRequest)
    {
        String nameSpace = "";
        try
        {
            HttpServletRequest request = (HttpServletRequest) servletRequest;
            ThemeDisplay themeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
            nameSpace = themeDisplay.getPortletDisplay().getId() + "5231";
        }
        catch (Exception ex)
        {
            _logger.error(ex);
        }
        return nameSpace;
    }
}
