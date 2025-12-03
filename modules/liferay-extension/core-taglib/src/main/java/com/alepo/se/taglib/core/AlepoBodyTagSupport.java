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
import javax.servlet.jsp.tagext.BodyTagSupport;

import org.apache.commons.lang.StringUtils;


/**
 * The AlepoBodyTagSupport class, an extension of the BodyTagSupport, implements the
 * TagInf interface, providing custom tag support for the Alepo system.
 *
 * This class is designed to facilitate the creation and management of custom JSP tags
 * that can interact with the Alepo system. It provides a foundation for developers to
 * build upon when implementing new tags or modifying existing ones, ensuring consistent
 * behavior and integration with the Alepo infrastructure.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@SuppressWarnings("serial")
public class AlepoBodyTagSupport extends BodyTagSupport implements TagInf
{

    private static Log _logger = LogFactoryUtil.getLog(AlepoBodyTagSupport.class);
    Map<Long, String> roleMap = new ConcurrentHashMap<Long, String>();
    private String name;


    /**
     * Fetches the AlepoPortletMapClass instance associated with the current
     * AlepoBodyTagSupport instance. This method is responsible for providing access to
     * the PortletMapClass which contains mappings between portlet identifiers and their
     * corresponding classes. This is essential for the dynamic rendering of portlets
     * based on the configurations.
     * 
     * @return The PortletMapClass instance containing the portlet mappings.
     * @throws Exception If there is an issue retrieving the PortletMapClass instance.
     *
     * @AIGeneratedComment.
     */
    @SuppressWarnings({"unused", "unchecked", "rawtypes"})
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
     * Gets the unique element identifier for the AlepoBodyTagSupport instance. This
     * identifier is used internally to uniquely identify different elements within the
     * Alepo system. It is crucial for tasks such as updating or retrieving specific
     * elements from a data store.
     * 
     * @return The unique identifier for the element.
     *
     * @AIGeneratedComment.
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
     * Retrieves the name property of an AlepoBodyTagSupport instance. This method is used
     * to obtain the name that has been set for a particular tag or component within the
     * Alepo system. The name is typically used for identification or display purposes.
     * 
     * @return The name assigned to the tag or component.
     *
     * @AIGeneratedComment.
     */
    public String getName()
    {
        return name;
    }


    /**
     * Sets the name property of an AlepoBodyTagSupport instance. This method is used to
     * define the name that may be associated with a particular tag or component within
     * the Alepo system.
     * 
     * @param name The human-readable name to be assigned to the tag or component.
     *
     * @AIGeneratedComment.
     */
    public void setName(String name)
    {
        this.name = name;
    }
}
