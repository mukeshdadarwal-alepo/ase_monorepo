package com.alepo.se.taglib.core;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.taglib.util.RoleBasedAccess;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.DynamicAttributes;

import org.apache.commons.lang.StringUtils;


/**
 * The ConfigSelect class is a custom JSP tag for selecting configuration options. It
 * extends AlepoBodyTagSupport to leverage common tag functionalities and implements
 * DynamicAttributes to support dynamic attribute setting at runtime. This class is
 * responsible for rendering select elements with configuration options and handling their
 * selection logic.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@SuppressWarnings("serial")
public class ConfigSelect extends AlepoBodyTagSupport implements DynamicAttributes
{

    private String configGroup;
    private String subSystemId = "admin";
    private String defualtSelected = "";
    /**
     * A map to hold tag attributes. It stores the attributes provided to the ConfigSelect
     * tag, which will be used during the processing of the tag.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    private static final Log _logger = LogFactoryUtil.getLog(ConfigSelect.class);


    /**
     * Processes the start tag of ConfigSelect. This method is invoked by the JSP engine
     * when it encounters the start of the tag. It prepares the necessary resources and
     * initiates processing of the tag.
     *
     * @return An integer constant indicating what the JSP engine should do next after the
     *         start tag is processed.
     *
     * @AIGeneratedComment.
     */
    public int doStartTag()
    {
        return EVAL_BODY_BUFFERED;
    }


    /**
     * Processes the end tag of ConfigSelect. This method is called when the JSP engine
     * encounters the tag's end marker. It finalizes any resources and processes necessary
     * to complete the tag's lifecycle.
     *
     * @return An integer constant indicating how the JSP engine should proceed after the
     *         tag is processed.
     *
     * @AIGeneratedComment.
     */
    public int doEndTag()
    {
        try
        {
            bodyContent = getBodyContent();
            StringBuilder options = new StringBuilder();
            if (bodyContent != null)
            {
                options.append(bodyContent.getString());
            }
            Map<String, String> systemConfigurations = getSystemConfiguration();
            if (systemConfigurations != null)
            {
                Iterator<Map.Entry<String, String>> itr = systemConfigurations.entrySet().iterator();
                while (itr.hasNext())
                {
                    Map.Entry<String, String> entry = itr.next();
                    options.append("<option value='" + getDefualtSelectedAttr(entry.getKey()) + "'>" + entry.getValue() + "</option>");
                }
            }
            RoleBasedAccess rolebasedAccess = new RoleBasedAccess(getAlepoPortletMapClass());
            JspWriter out = pageContext.getOut();
            StringBuilder attributesStrBuilder = new StringBuilder();
            String fixedAttr = rolebasedAccess.getDisplay(getName());
            fixedAttr = fixedAttr + rolebasedAccess.getDisabled(getName());
            String requiredClass = rolebasedAccess.getRequiredClass(getName());
            boolean requiredAppended = false;
            for (Entry<String, Object> tagAttribute : tagAttributes.entrySet())
            {
                if (tagAttribute.getKey().equals("class"))
                {
                    attributesStrBuilder.append(" " + tagAttribute.getKey() + "='" + tagAttribute.getValue() + " " + requiredClass + "'");
                    requiredAppended = true;
                }
                else if (tagAttribute.getKey().equals("id"))
                {
                    setId((String) tagAttribute.getValue());
                }
                else
                {
                    attributesStrBuilder.append(" " + tagAttribute.getKey() + "='" + tagAttribute.getValue() + "'");
                }
            }
            String attributes = attributesStrBuilder.toString();
            if (!StringUtils.isEmpty(requiredClass) && !requiredAppended)
            {
                out.println("<select class='required' id='" + getElementIdentifier() + "' name='" + getName() + "'" + attributes + " " + fixedAttr
                        + " > " + options.toString() + "</select>");
            }
            else
            {
                out.println("<select id='" + getElementIdentifier() + "' name='" + getName() + "'" + attributes + " " + fixedAttr + " > "
                        + options.toString() + "</select>");
            }
        }
        catch (Exception e)
        {
            _logger.error(e);
            _logger.debug(e);
        }
        return EVAL_PAGE;
    }


    /**
     * Retrieves the default selected attribute for a given key from the tag attributes.
     * If the key does not exist within the tag attributes, null is returned.
     *
     * @param key The key for which the default selected attribute should be retrieved.
     * @return The default selected attribute if the key exists, otherwise null.
     *
     * @AIGeneratedComment.
     */
    private String getDefualtSelectedAttr(String key)
    {
        if (StringUtils.isNotEmpty(defualtSelected) && StringUtils.equalsIgnoreCase(key, defualtSelected))
        {
            return key + "'selected'";
        }
        return key;
    }


    /**
     * Retrieves the map of attributes assigned to a custom JSP tag. This method returns
     * the map that contains all the attributes set for the custom tag. It can be used
     * within the tag implementation to access attribute values.
     *
     * @return A Map containing attribute names and values set for the custom tag.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getTagAttributes()
    {
        return tagAttributes;
    }


    /**
     * Assigns a map of attributes to a custom JSP tag. This method is used to set
     * multiple attributes for a custom tag at once. The attributes can be accessed within
     * the tag implementation to control tag behavior.
     *
     * @param tagAttributes A Map containing attribute names as keys and their
     *            corresponding values.
     *
     * @AIGeneratedComment.
     */
    public void setTagAttributes(Map<String, Object> tagAttributes)
    {
        this.tagAttributes = tagAttributes;
    }


    /**
     * Sets a dynamic attribute to be used within a JSP tag. This method allows custom
     * attributes to be set on a tag that are not predefined in the tag's TLD. It is
     * typically used to pass data to custom JSP tags at runtime.
     *
     * @param arg0 The namespace URI of the attribute, or null if it belongs to no
     *            namespace.
     * @param localName The local name of the attribute (without prefix).
     * @param value The value of the attribute to set.
     * @throws JspException if an error occurs while setting the attribute.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void setDynamicAttribute(String arg0, String localName, Object value) throws JspException
    {
        tagAttributes.put(localName, value);
    }


    /**
     * Retrieves the configuration group name. This method returns the name of the
     * configuration group to which the current settings belong. It can be used to
     * identify or manage different sets of configuration parameters.
     *
     * @return The name of the configuration group.
     *
     * @AIGeneratedComment.
     */
    public String getConfigGroup()
    {
        return configGroup;
    }


    /**
     * Sets the configuration group name. This method is used to specify the configuration
     * group to which the current settings belong. It can help in categorizing and
     * managing different sets of configuration parameters.
     *
     * @param configGroup The name of the configuration group.
     *
     * @AIGeneratedComment.
     */
    public void setConfigGroup(String configGroup)
    {
        this.configGroup = configGroup;
    }


    /**
     * Retrieves the subsystem identifier. This method returns the unique string
     * identifier assigned to the subsystem. It can be used to identify or retrieve
     * subsystem-specific information.
     *
     * @return The unique string identifier for the subsystem.
     *
     * @AIGeneratedComment.
     */
    public String getSubSystemId()
    {
        return subSystemId;
    }


    /**
     * Sets the subsystem identifier. This method assigns a unique string identifier to
     * the subsystem, which can be used for subsystem-specific processing or
     * identification.
     *
     * @param subSystemId The unique string identifier for the subsystem.
     *
     * @AIGeneratedComment.
     */
    public void setSubSystemId(String subSystemId)
    {
        this.subSystemId = subSystemId;
    }


    /**
     * Checks if an item is selected. This method returns the string identifier of the
     * selected item. If no item is selected, it may return null or an empty string.
     *
     * @return The string identifier of the selected item.
     *
     * @AIGeneratedComment.
     */
    public String isSelected()
    {
        return defualtSelected;
    }


    /**
     * Sets the selected attribute value. This method is used to mark an item as selected
     * by assigning it the provided string identifier.
     *
     * @param selected The string identifier that marks an item as selected.
     *
     * @AIGeneratedComment.
     */
    public void setSelected(String selected)
    {
        this.defualtSelected = selected;
    }


    /**
     * Retrieves a map of the system configuration settings. This method fetches key-value
     * pairs representing the system's configuration parameters. It is used internally to
     * initialize or update the system's configuration state.
     *
     * @return A Map object containing system configuration key-value pairs.
     *
     * @AIGeneratedComment.
     */
    private Map<String, String> getSystemConfiguration()
    {
        try
        {
            return SystemConfigurationsLocalServiceUtil.getConfiguration(this.subSystemId, this.configGroup);
        }
        catch (SystemException e)
        {
            _logger.error(
                    "enabled to fetech the value for subSystemId" + this.subSystemId + "and configuration group" + this.configGroup + e.getMessage());
            _logger.debug(e);
            return null;
        }
    }
}
