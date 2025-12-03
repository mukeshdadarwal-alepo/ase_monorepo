package com.alepo.se.taglib.core;

import com.alepo.se.taglib.util.FetchRoles;
import com.alepo.se.taglib.util.PortletMapClass;
import com.alepo.se.taglib.util.TagInf;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.PortalUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.jsp.tagext.TagSupport;


/**
 * The AlepoTagSupport class provides custom tag support for Alepo applications, extending
 * the standard TagSupport class. It implements the TagInf interface to provide additional
 * tag functionalities that are specific to the Alepo system. This class is typically used
 * to create reusable custom tags that can be used within JSP pages to simplify page
 * development and maintenance.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class AlepoTagSupport extends TagSupport implements TagInf
{

    private static Log _logger = LogFactoryUtil.getLog(AlepoTagSupport.class);
    Map<Long, String> roleMap = new ConcurrentHashMap<Long, String>();


    /**
     * Retrieves an instance of PortletMapClass that represents the mapping between Alepo
     * portlets and their configurations. This method is critical for obtaining the
     * configuration necessary to render the correct portlet based on the current context.
     * If the mapping cannot be retrieved, an exception is thrown.
     *
     * @return An instance of PortletMapClass representing the portlet configurations.
     * @throws Exception if there is an error retrieving the portlet map class.
     *
     * @AIGeneratedComment.
     */
    public PortletMapClass getAlepoPortletMapClass() throws Exception
    {
        PortletMapClass portletMapClass;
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
        User user = PortalUtil.getUser(request);
        portletMapClass = FetchRoles.getPortletMapClass(getPortletId(request), request, user);
        roleMap = portletMapClass.getRoleMap();
        return portletMapClass;
    }


    /**
     * Constructor for AlepoTagSupport class initializes a new instance of the tag
     * support. This constructor is typically used to set up any necessary default values
     * or configurations.
     *
     * @AIGeneratedComment.
     */
    public AlepoTagSupport()
    {
    }
}
