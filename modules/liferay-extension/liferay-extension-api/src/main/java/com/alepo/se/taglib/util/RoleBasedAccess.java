package com.alepo.se.taglib.util;

import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;


/**
 * The RoleBasedAccess class manages the access control based on user roles within the
 * system.
 *
 * It provides mechanisms to assign roles to users and to check if a user has the
 * necessary permissions to perform certain actions. This class is typically used in
 * conjunction with user authentication to ensure that each user is only able to perform
 * actions that are allowed by their assigned role(s).
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class RoleBasedAccess
{

    PortletMapClass portletMapClass;


    /**
     * Constructs a RoleBasedAccess object with the specified portlet mapping
     * configuration. This constructor initializes the object with mappings that define
     * how access control should be applied to various fields based on the user's role.
     *
     * @param portletMapClass The portlet mapping configuration that contains role-based
     *            access rules.
     *
     * @AIGeneratedComment.
     */
    public RoleBasedAccess(PortletMapClass portletMapClass)
    {
        this.portletMapClass = portletMapClass;
    }


    /**
     * Checks if a field should be displayed to the user. This method can be used to
     * implement conditional field visibility in the UI, often based on user roles or
     * other business logic.
     *
     * @param fldName The name of the field to check for visibility.
     * @return true if the field should be shown; false if it should be hidden.
     *
     * @AIGeneratedComment.
     */
    public boolean isShowable(String fldName)
    {
        if (getDisplay(fldName).contains("none"))
            return false;
        else
            return true;
    }


    /**
     * Retrieves the display status of a field, determining its visibility on the UI. This
     * method is useful for dynamically showing or hiding fields based on certain
     * conditions or user permissions.
     *
     * @param fldName The name of the field for which the display status is to be
     *            retrieved.
     * @return The display status, which could be 'none' to hide the field or
     *         'block'/'inline' to show the field.
     *
     * @AIGeneratedComment.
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
     * Retrieves the disabled status of a specific field as a String. This method is used
     * to prevent user interaction with certain fields that should not be modified, by
     * rendering them inactive in the UI.
     *
     * @param fldName The name of the field for which the disabled status is to be
     *            retrieved.
     * @return The disabled status of the field, typically 'disabled' if true, or an empty
     *         string if false.
     *
     * @AIGeneratedComment.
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
     * Retrieves the read-only status of a specific field as a String. This may be used to
     * set HTML form field attributes directly, indicating whether a field is editable or
     * not.
     *
     * @param fldName The name of the field for which the read-only status is to be
     *            retrieved.
     * @return The read-only status of the field, typically 'readonly' if true, or an
     *         empty string if false.
     *
     * @AIGeneratedComment.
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
     * Determines whether a field should be read-only. This method is used to lock fields
     * from being edited by the user, often because the value is auto-generated or should
     * not be changed after initial setup.
     *
     * @param fldName The name of the field to check for read-only status.
     * @return true if the field is read-only; false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isReadonly(String fldName)
    {
        if (getReadonly(fldName).contains("readonly"))
            return true;
        else
            return false;
    }


    /**
     * Retrieves the CSS class name that should be applied to a specific field. This can
     * be used to add styling to fields that have certain validation requirements or to
     * highlight mandatory fields on a form.
     *
     * @param fldName The name of the field for which the required CSS class is to be
     *            retrieved.
     * @return The CSS class name for the field, or an empty string if no specific class
     *         is required.
     *
     * @AIGeneratedComment.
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
     * Checks if a given field is required. This method is typically used in form
     * validation to ensure that all mandatory fields are filled out by the user.
     *
     * @param fldName The name of the field to check for its requirement status.
     * @return true if the field is required; false otherwise.
     *
     * @AIGeneratedComment.
     */
    public boolean isRequired(String fldName)
    {
        if (getRequiredClass(fldName).contains("required"))
            return true;
        else
            return false;
    }


    /**
     * Determines the font required for a specific field by its name. This method may be
     * used to apply specific font styles to fields that have particular display
     * requirements.
     *
     * @param fldName The name of the field for which the required font is to be
     *            retrieved.
     * @return The name of the font that is required for the field, or null if there is no
     *         specific requirement.
     *
     * @AIGeneratedComment.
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
     * Retrieves a set of field names that are required for a particular operation. This
     * method is used to ensure that all necessary fields are provided before proceeding
     * with a process that relies on their values.
     *
     * @return A Set of Strings representing the names of required fields.
     *
     * @AIGeneratedComment.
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
