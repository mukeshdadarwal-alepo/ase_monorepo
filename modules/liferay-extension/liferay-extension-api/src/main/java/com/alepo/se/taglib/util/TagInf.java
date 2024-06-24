package com.alepo.se.taglib.util;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.theme.PortletDisplay;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.WebKeys;

import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;


/**
 * The TagInf interface defines the contract for classes that will handle tagging
 * functionality.
 *
 * Implementing classes are expected to provide methods for associating tags with various
 * objects within the system, retrieving tags for these objects, and managing tag
 * metadata. The interface is designed to be flexible enough to work with different types
 * of tags and objects, allowing for a consistent tagging experience across the
 * application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public interface TagInf
{

    Log _logger = LogFactoryUtil.getLog(TagInf.class);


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
