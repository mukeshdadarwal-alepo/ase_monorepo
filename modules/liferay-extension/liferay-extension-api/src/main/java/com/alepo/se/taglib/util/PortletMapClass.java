/*
 * Alepo Copyright
 */
package com.alepo.se.taglib.util;

import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;


/**
 * The class PortletMapClass is responsible to map the portlet and get the authorized
 * portlet for the user.
 */
public class PortletMapClass implements Serializable
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    /** The portlet field attr map. */
    private Map<String, String> portletFieldAttrMap = new ConcurrentSkipListMap<String, String>(String.CASE_INSENSITIVE_ORDER);
    /** The portlet field mandatory map. */
    private Map<String, String> portletFieldMandatoryMap = new ConcurrentSkipListMap<String, String>(String.CASE_INSENSITIVE_ORDER);
    /** The role map. */
    private Map<Long, String> roleMap = new ConcurrentSkipListMap<Long, String>();


    /**
     * Instantiates a new portlet map class.
     */
    public PortletMapClass()
    {
        // logger.debug("Initializing PortletMapClass");
    }


    /**
     * Sets the portlet field attribute map.
     * 
     * @param portletFieldAttrMap the portlet field attr map
     */
    public void setPortletFieldAttrMap(Map<String, String> portletFieldAttrMap)
    {
        this.portletFieldAttrMap = portletFieldAttrMap;
    }


    /**
     * Returns the portlet field attribute map.
     * 
     * @return the portlet field attr map
     */
    public Map<String, String> getPortletFieldAttrMap()
    {
        return portletFieldAttrMap;
    }


    /**
     * Sets the portlet field mandatory map.
     * 
     * @param portletFieldMandatoryMap the portlet field mandatory map
     */
    public void setPortletFieldMandatoryMap(Map<String, String> portletFieldMandatoryMap)
    {
        this.portletFieldMandatoryMap = portletFieldMandatoryMap;
    }


    /**
     * Returns the portlet field mandatory map.
     * 
     * @return the portlet field mandatory map
     */
    public Map<String, String> getPortletFieldMandatoryMap()
    {
        return portletFieldMandatoryMap;
    }


    /**
     * Sets the role map.
     * 
     * @param roleMap the role map
     */
    public void setRoleMap(Map<Long, String> roleMap)
    {
        this.roleMap = roleMap;
    }


    /**
     * Returns the role map.
     * 
     * @return the role map
     */
    public Map<Long, String> getRoleMap()
    {
        return roleMap;
    }
}
