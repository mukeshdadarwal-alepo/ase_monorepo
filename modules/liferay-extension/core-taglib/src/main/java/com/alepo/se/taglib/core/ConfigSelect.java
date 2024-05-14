/*
 * Alepo Copyright
 */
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
 * The class ConfigSelect extends tag support to select configuration group and implements
 * dynamic attribute to get the value.
 */
@SuppressWarnings("serial")
public class ConfigSelect extends AlepoBodyTagSupport implements DynamicAttributes
{

    /** The config group. */
    private String configGroup;
    /** The sub system id. */
    private String subSystemId = "admin";
    /** The defualt selected. */
    private String defualtSelected = "";
    /** The tag attributes. */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    /** The Constant _logger. */
    private static final Log _logger = LogFactoryUtil.getLog(ConfigSelect.class);


    /*
     * (non-Javadoc)
     * 
     * @see javax.servlet.jsp.tagext.BodyTagSupport#doStartTag()
     */
    public int doStartTag()
    {
        return EVAL_BODY_BUFFERED;
    }


    /*
     * (non-Javadoc)
     * 
     * @see javax.servlet.jsp.tagext.BodyTagSupport#doEndTag()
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
     * Returns the default selected attribute.
     *
     * @param key the key
     * @return the defualt selected attr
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
     * Returns the tag attribute.
     *
     * @return the tag attributes
     */
    public Map<String, Object> getTagAttributes()
    {
        return tagAttributes;
    }


    /**
     * Sets the tag attribute.
     *
     * @param tagAttributes the tag attributes
     */
    public void setTagAttributes(Map<String, Object> tagAttributes)
    {
        this.tagAttributes = tagAttributes;
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * javax.servlet.jsp.tagext.DynamicAttributes#setDynamicAttribute(java.lang.String,
     * java.lang.String, java.lang.Object)
     */
    @Override
    public void setDynamicAttribute(String arg0, String localName, Object value) throws JspException
    {
        tagAttributes.put(localName, value);
    }


    /**
     * Returns the config group.
     *
     * @return the config group
     */
    public String getConfigGroup()
    {
        return configGroup;
    }


    /**
     * Sets the config group.
     *
     * @param configGroup the new config group
     */
    public void setConfigGroup(String configGroup)
    {
        this.configGroup = configGroup;
    }


    /**
     * Returns the sub system id.
     *
     * @return the sub system id
     */
    public String getSubSystemId()
    {
        return subSystemId;
    }


    /**
     * Sets the sub system id.
     *
     * @param subSystemId the new sub system id
     */
    public void setSubSystemId(String subSystemId)
    {
        this.subSystemId = subSystemId;
    }


    /**
     * Checks whether its selected.
     *
     * @return the string
     */
    public String isSelected()
    {
        return defualtSelected;
    }


    /**
     * Sets the selected.
     *
     * @param selected the new selected
     */
    public void setSelected(String selected)
    {
        this.defualtSelected = selected;
    }


    /**
     * Returns the system configuration.
     *
     * @return the system configuration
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
