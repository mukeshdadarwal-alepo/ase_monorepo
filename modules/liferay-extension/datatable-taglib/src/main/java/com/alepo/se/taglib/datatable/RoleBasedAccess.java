package com.alepo.se.taglib.datatable;

import com.alepo.se.taglib.util.PortletMapClass;

import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;


/**
 * The RoleBasedAccess class is designed to handle the authorization mechanism within an
 * application.
 *
 * This class provides the functionality to check user roles and permissions to ensure
 * that users can only perform actions that they are authorized to do. It typically
 * interacts with user management and security components to enforce role-based access
 * control (RBAC) rules.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class RoleBasedAccess
{

    PortletMapClass portletMapClass;


    /**
     * Constructor for RoleBasedAccess, initializing the class with a portlet map. This
     * constructor sets up the RoleBasedAccess object with a reference to a
     * PortletMapClass instance, which contains the mapping of fields to their attributes
     * based on user roles.
     *
     * @param portletMapClass The PortletMapClass instance containing role-based field
     *            mappings.
     *
     * @AIGeneratedComment.
     */
    public RoleBasedAccess(PortletMapClass portletMapClass)
    {
        this.portletMapClass = portletMapClass;
    }


    /**
     * Checks if a field should be displayed to the user. This method determines whether a
     * field should be shown or hidden in the UI, which can be used to tailor the
     * interface to different user needs or permissions.
     *
     * @param fldName The name of the field to check.
     * @return true if the field should be displayed; false otherwise.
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
     * Fetches the display property for a field. This method is used to ascertain the
     * visibility of a field in the UI, which can be essential for dynamic form rendering
     * based on user roles or other conditions.
     *
     * @param fldName The name of the field for which the display property is requested.
     * @return The display property as a String, or an empty string if the field has no
     *         specific display property set.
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
     * Retrieves the disabled attribute for a field. This method is used to determine if a
     * field should be rendered as disabled, preventing user interaction with that
     * particular field.
     *
     * @param fldName The name of the field for which the disabled attribute is requested.
     * @return The disabled attribute as a String, or null if the field is not disabled.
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
     * Gets the read-only attribute for a field. This method returns the read-only
     * attribute value which might be used to render the field as non-editable in the UI.
     *
     * @param fldName The name of the field for which the read-only attribute is
     *            requested.
     * @return The read-only attribute as a String, or null if the field is not read-only.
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
     * Determines if a field is read-only. This method checks the read-only status of a
     * field, indicating whether the field's value can be modified by the user or not.
     *
     * @param fldName The name of the field to check.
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
     * Retrieves the CSS class for a required field. This method is used to apply specific
     * styling to required fields, typically to highlight them on a form or interface.
     *
     * @param fldName The name of the field for which the CSS class is requested.
     * @return The CSS class as a String, or an empty string if no specific class is set.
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
     * Checks if a given field is required. This method determines whether a specific
     * field is marked as mandatory, which is critical for ensuring that all necessary
     * data is collected from the user.
     *
     * @param fldName The name of the field to check.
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
     * Gets the font specification for a required field. This method is used to fetch the
     * font style that should be applied to a field in the UI when it is marked as
     * required, enhancing user experience and guiding input.
     *
     * @param fldName The name of the field for which the required font is requested.
     * @return The font specification as a String, or null if the field is not required.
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
     * Retrieves a set of field names that are marked as required. This method is used to
     * identify all the fields that must be provided by the user to satisfy the
     * application's data integrity rules.
     *
     * @return A set of strings representing the names of required fields.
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
