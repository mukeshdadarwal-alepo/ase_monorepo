/*
 * Alepo Copyright
 */
package com.alepo.se.taglib.datatable;

import com.alepo.se.taglib.util.PortletMapClass;

import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;


// TODO: Auto-generated Javadoc
/**
 * The class RoleBasedAccess allows to instantiate a new role based access and is responsible for restricting system access to authorized users.
 */
public class RoleBasedAccess
{

    /** The portlet map class. */
    PortletMapClass portletMapClass;


    /**
     * Instantiates a new role based access.
     *
     * @param portletMapClass the portlet map class
     */
    public RoleBasedAccess(PortletMapClass portletMapClass)
    {
        this.portletMapClass = portletMapClass;
    }


    /**
     * Checks whether its showable.
     *
     * @param fldName the fld name
     * @return true, if is showable
     */
    public boolean isShowable(String fldName)
    {
        if (getDisplay(fldName).contains("none"))
            return false;
        else
            return true;
    }


    /**
     * Returns the display.
     *
     * @param fldName the fld name
     * @return the display
     */
    public String getDisplay(String fldName)
    {
        fldName += "display";
        Map<String, String> portletFieldAttrMap = portletMapClass.getPortletFieldAttrMap();
        if (portletFieldAttrMap.get(fldName) != null && !portletFieldAttrMap.get(fldName).equals(""))
            return portletFieldAttrMap.get(fldName);
        else
            return "";
    }


    /**
     * Returns the disabled.
     *
     * @param fldName the fld name
     * @return the disabled
     */
    public String getDisabled(String fldName)
    {
        fldName += "disabled";
        Map<String, String> portletFieldAttrMap = portletMapClass.getPortletFieldAttrMap();
        if (portletFieldAttrMap.get(fldName) != null && !portletFieldAttrMap.get(fldName).equals(""))
            return portletFieldAttrMap.get(fldName);
        else
            return "";
    }


    /**
     * Returns the read only.
     *
     * @param fldName the fld name
     * @return the readonly
     */
    public String getReadonly(String fldName)
    {
        fldName += "readonly";
        Map<String, String> portletFieldAttrMap = portletMapClass.getPortletFieldAttrMap();
        if (portletFieldAttrMap.get(fldName) != null && !portletFieldAttrMap.get(fldName).equals(""))
            return portletFieldAttrMap.get(fldName);
        else
            return "";
    }


    /**
     * Checks whether its read only.
     *
     * @param fldName the fld name
     * @return true, if is readonly
     */
    public boolean isReadonly(String fldName)
    {
        if (getReadonly(fldName).contains("readonly"))
            return true;
        else
            return false;
    }


    /**
     * Returns the required class.
     *
     * @param fldName the fld name
     * @return the required class
     */
    public String getRequiredClass(String fldName)
    {
        Map<String, String> portletFieldMandatoryMap = portletMapClass.getPortletFieldMandatoryMap();
        if (portletFieldMandatoryMap.get(fldName) != null && !portletFieldMandatoryMap.get(fldName).equals(""))
            return "required";
        else
            return "";
    }


    /**
     * Checks whether its required class.
     *
     * @param fldName the fld name
     * @return true, if is required
     */
    public boolean isRequired(String fldName)
    {
        if (getRequiredClass(fldName).contains("required"))
            return true;
        else
            return false;
    }


    /**
     * Returns the required font.
     *
     * @param fldName the fld name
     * @return the required font
     */
    public String getRequiredFont(String fldName)
    {
        Map<String, String> portletFieldMandatoryMap = portletMapClass.getPortletFieldMandatoryMap();
        if (portletFieldMandatoryMap.get(fldName) != null && !portletFieldMandatoryMap.get(fldName).equals(""))
            return "<font color=\"red\">*</font>";
        else
            return "";
    }


    /**
     * Returns the required field.
     *
     * @return the required fields
     */
    public Set<String> getRequiredFields()
    {
        Set<String> requiredFields = new HashSet<String>();
        Set<Entry<String, String>> entrySet = portletMapClass.getPortletFieldMandatoryMap().entrySet();
        for (Entry<String, String> entry : entrySet)
        {
            if (entry.getValue().contains("required"))
            {
                requiredFields.add(entry.getKey());
            }
        }
        return requiredFields;
    }
}
