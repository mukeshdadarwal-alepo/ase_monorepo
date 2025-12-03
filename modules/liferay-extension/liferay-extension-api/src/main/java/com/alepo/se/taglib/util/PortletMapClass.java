package com.alepo.se.taglib.util;

import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;


/**
 * The PortletMapClass serves as a data structure to hold mappings between portlet
 * identifiers and their corresponding display names or configurations. This class
 * implements Serializable to allow portlet mappings to be easily saved and retrieved
 * across different sessions and persisted states.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
public class PortletMapClass implements Serializable
{

    private static final long serialVersionUID = 1L;
    /**
     * A concurrent map to store attributes associated with portlet fields, with field
     * names as keys. Similar to the mandatory map, the CASE_INSENSITIVE_ORDER comparator
     * is used for case-insensitive key comparison.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> portletFieldAttrMap = new ConcurrentSkipListMap<String, String>(String.CASE_INSENSITIVE_ORDER);
    /**
     * A concurrent map to store the mandatory status of portlet fields with field names
     * as keys. The CASE_INSENSITIVE_ORDER comparator ensures that the field names are
     * treated in a case-insensitive manner.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> portletFieldMandatoryMap = new ConcurrentSkipListMap<String, String>(String.CASE_INSENSITIVE_ORDER);
    /**
     * A concurrent map to hold role information with role IDs as keys and role names as
     * values. The use of ConcurrentSkipListMap ensures thread-safe access and updates to
     * the role information.
     *
     * @AIGeneratedComment.
     */
    private Map<Long, String> roleMap = new ConcurrentSkipListMap<Long, String>();


    /**
     * Constructor for PortletMapClass. Initializes the class and sets up the necessary
     * data structures for storing portlet related mappings such as roles, mandatory
     * fields, and field attributes.
     *
     * @AIGeneratedComment.
     */
    public PortletMapClass()
    {
        // logger.debug("Initializing PortletMapClass");
    }


    /**
     * Sets the attribute map for portlet fields with the provided information. The map
     * should have field names as keys and field attributes as values. These attributes
     * are used to define additional characteristics of portlet fields.
     *
     * @param portletFieldAttrMap The map with field names as keys and attributes as
     *            values to be set.
     *
     * @AIGeneratedComment.
     */
    public void setPortletFieldAttrMap(Map<String, String> portletFieldAttrMap)
    {
        this.portletFieldAttrMap = portletFieldAttrMap;
    }


    /**
     * Retrieves a map containing the attributes of portlet fields. The keys are the names
     * of the fields, and the values are the attributes associated with those fields.
     *
     * @return A map with field names as keys and their attributes as values.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getPortletFieldAttrMap()
    {
        return portletFieldAttrMap;
    }


    /**
     * Sets the map detailing which portlet fields are mandatory. This map is used to
     * enforce required fields within the system's portlets.
     *
     * @param portletFieldMandatoryMap The map with field names as keys and mandatory
     *            status as values to be set.
     *
     * @AIGeneratedComment.
     */
    public void setPortletFieldMandatoryMap(Map<String, String> portletFieldMandatoryMap)
    {
        this.portletFieldMandatoryMap = portletFieldMandatoryMap;
    }


    /**
     * Fetches the map containing portlet field information where each field's mandatory
     * status is indicated. The key represents the field name, and the value indicates
     * whether the field is mandatory or not.
     *
     * @return A map with portlet field names as keys and their mandatory status as
     *         values.
     *
     * @AIGeneratedComment.
     */
    public Map<String, String> getPortletFieldMandatoryMap()
    {
        return portletFieldMandatoryMap;
    }


    /**
     * Sets the role map with given role information. The role map is expected to have
     * role IDs as keys and role names as values. This map is utilized for assigning and
     * managing roles within the system.
     *
     * @param roleMap The map containing role IDs and names to be set.
     *
     * @AIGeneratedComment.
     */
    public void setRoleMap(Map<Long, String> roleMap)
    {
        this.roleMap = roleMap;
    }


    /**
     * Retrieves a map of roles where the key is the role ID and the value is the role
     * name. This map is used for quickly accessing role names based on their unique
     * identifiers.
     *
     * @return A map with role IDs as keys and role names as values.
     *
     * @AIGeneratedComment.
     */
    public Map<Long, String> getRoleMap()
    {
        return roleMap;
    }
}
