/*
 * Alepo Copyright
 */
package com.alepo.se.taglib.core;

import com.alepo.se.taglib.util.FetchRoles;
import com.alepo.se.taglib.util.PortletMapClass;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.theme.PortletDisplay;
import com.liferay.portal.kernel.theme.ThemeDisplay;
import com.liferay.portal.kernel.util.WebKeys;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.jsp.tagext.BodyTagSupport;

import org.apache.commons.lang.StringUtils;


/**
 * The class AlepoBodyTagSupport extends support which allows to create the custom Alepo
 * body tags.
 */
@SuppressWarnings("serial")
public class AlepoBodyTagSupport extends BodyTagSupport
{

    /** The _logger. */
    private static Log _logger = LogFactoryUtil.getLog(AlepoBodyTagSupport.class);
    /** The role map. */
    Map<Long, String> roleMap = new ConcurrentHashMap<Long, String>();
    /** The name. */
    private String name;


    /**
     * Returns the alepo portlet map class.
     *
     * @return the alepo portlet map class
     * @throws Exception the exception
     */
    @SuppressWarnings({"unused", "unchecked", "rawtypes"})
    public PortletMapClass getAlepoPortletMapClass() throws Exception
    {
        PortletMapClass portletMapClass;
        String plns1 = getNameSpace();
        HttpServletRequest request = (HttpServletRequest) pageContext.getRequest();
        if (request.getSession().getAttribute("filterKey") == null)
        {
            Map searchMap = new HashMap();
            searchMap.put("customerId", new ArrayList());
            searchMap.put("recId", new ArrayList());
            request.getSession().setAttribute("filterKey", searchMap);
        }
        Map search = (Map) request.getSession().getAttribute("filterKey");
        if (search.get("customerId") == null)
        {
            search.put("customerId", new ArrayList());
        }
        if (search.get("recId") == null)
        {
            search.put("recId", new ArrayList());
        }
        User user = getUser();
        portletMapClass = FetchRoles.getPortletMapClass(plns1, request, user);
        roleMap = portletMapClass.getRoleMap();
        // _logger.info("UserId:" + user.getUserId());
        return portletMapClass;
    }


    /**
     * Returns the user.
     *
     * @return the user
     */
    public User getUser()
    {
        HttpServletRequest request = (HttpServletRequest) pageContext.getRequest();
        ThemeDisplay themeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
        User user_ = themeDisplay.getUser();
        return user_;
    }


    /**
     * Returns the name space.
     *
     * @return the name space
     */
    public String getNameSpace()
    {
        String nameSpace = "";
        try
        {
            HttpServletRequest request = (HttpServletRequest) pageContext.getRequest();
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


    /**
     * Returns the element identifier.
     *
     * @return the element identifier
     */
    public String getElementIdentifier()
    {
        if (StringUtils.isNotBlank(getId()))
        {
            return getId();
        }
        return getName();
    }


    /**
     * Returns the name.
     *
     * @return the name
     */
    public String getName()
    {
        return name;
    }


    /**
     * Sets the name.
     *
     * @param name the new name
     */
    public void setName(String name)
    {
        this.name = name;
    }
}
