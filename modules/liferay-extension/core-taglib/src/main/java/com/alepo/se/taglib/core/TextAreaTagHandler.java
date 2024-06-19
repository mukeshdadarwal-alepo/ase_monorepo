package com.alepo.se.taglib.core;

import com.alepo.se.taglib.util.RoleBasedAccess;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import javax.servlet.ServletRequest;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.DynamicAttributes;

import org.apache.commons.lang.StringUtils;


/**
 * The TextAreaTagHandler class, a custom tag handler for handling 'textarea' tags in JSP.
 *
 * This class extends the AlepoBodyTagSupport to provide additional support for body
 * content and implements DynamicAttributes to allow for arbitrary attributes. It is
 * designed to handle the 'textarea' HTML element within JSP pages, providing a way to set
 * and manage attributes dynamically at runtime.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class TextAreaTagHandler extends AlepoBodyTagSupport implements DynamicAttributes
{

    /**
     * A map to hold tag attributes for this tag handler. This private field stores the
     * attributes that are set on this tag during processing. The map keys are the
     * attribute names, and the values are the corresponding attribute values.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    Log _logger = LogFactoryUtil.getLog(TextAreaTagHandler.class);


    /**
     * Processes the start tag of this tag handler. This method is called when the start
     * tag is encountered, and it performs initialization and processing as needed. The
     * return value determines how to proceed with the tag body.
     *
     * @return An integer constant from the Tag interface, indicating whether to evaluate
     *         the tag body or skip it.
     *
     * @AIGeneratedComment.
     */
    public int doStartTag()
    {
        return EVAL_BODY_BUFFERED;
    }


    /**
     * Processes the end tag of this tag handler. This method is called when the end tag
     * is encountered, and it performs any necessary finalization. The return value
     * indicates what the JSP engine should do next.
     *
     * @return An integer constant from the Tag interface, indicating the next step in the
     *         JSP processing lifecycle.
     *
     * @AIGeneratedComment.
     */
    public int doEndTag()
    {
        try
        {
            bodyContent = getBodyContent();
            String str = "";
            if (bodyContent != null)
            {
                str = bodyContent.getString();
            }
            if (str == null)
            {
                str = "";
            }
            RoleBasedAccess rolebasedAccess = new RoleBasedAccess(getAlepoPortletMapClass());
            JspWriter out = pageContext.getOut();
            StringBuilder attributes = new StringBuilder();
            String fixedAttr = rolebasedAccess.getDisplay(getName());
            fixedAttr = fixedAttr + rolebasedAccess.getReadonly(getName());
            String requiredClass = rolebasedAccess.getRequiredClass(getName());
            boolean requiredAppended = false;
            for (Entry<String, Object> tagAttribute : tagAttributes.entrySet())
            {
                if (tagAttribute.getKey() != null && tagAttribute.getKey().equals("class"))
                {
                    attributes.append(" " + tagAttribute.getKey() + "='" + tagAttribute.getValue() + " " + requiredClass + "'");
                    requiredAppended = true;
                }
                else if (tagAttribute.getKey().equals("id"))
                {
                    setId((String) tagAttribute.getValue());
                }
                else
                {
                    attributes.append(" " + tagAttribute.getKey() + "='" + tagAttribute.getValue() + "'");
                }
            }
            if (!StringUtils.isEmpty(requiredClass) && !requiredAppended)
            {
                out.println("<textarea class='required' id='" + getElementIdentifier() + "'  name='" + getNameSpace(pageContext.getRequest())
                        + getName() + "'" + attributes.toString() + " " + fixedAttr + ">" + str + "</textarea>");
            }
            else
            {
                out.println("<textarea id='" + getElementIdentifier() + "'  name='" + getNameSpace(pageContext.getRequest()) + getName() + "'"
                        + attributes.toString() + " " + fixedAttr + " >" + str + "</textarea>");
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
     * Retrieves the current set of tag attributes. This method returns a map of
     * attributes that have been set for this tag handler.
     *
     * @return A map representing the current set of tag attributes, where the key is the
     *         attribute name and the value is the attribute value.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getTagAttributes()
    {
        return tagAttributes;
    }


    /**
     * Sets the tag attributes for this tag handler. This method accepts a map of
     * attributes that are to be applied to the tag during processing.
     *
     * @param tagAttributes A map containing the attributes to set, where the key is the
     *            attribute name and the value is the attribute value.
     *
     * @AIGeneratedComment.
     */
    public void setTagAttributes(Map<String, Object> tagAttributes)
    {
        this.tagAttributes = tagAttributes;
    }


    /**
     * Retrieves the logger instance used by this tag handler. This method returns the Log
     * instance that was set for logging activities within the tag handler.
     *
     * @return The Log instance used by this tag handler.
     *
     * @AIGeneratedComment.
     */
    public Log get_logger()
    {
        return _logger;
    }


    /**
     * Assigns the logger instance to this tag handler. This method is used to set a
     * logger that can be used within the tag handler for logging purposes.
     *
     * @param logger The Log instance to be used by this tag handler.
     *
     * @AIGeneratedComment.
     */
    public void set_logger(Log logger)
    {
        _logger = logger;
    }


    /**
     * Sets a dynamic attribute to the tag handler. This method allows the tag to accept
     * arbitrary attributes dynamically at runtime. The attribute name is given by
     * 'localName', and the corresponding value is 'value'.
     *
     * @param arg0 A string representing the namespace URI, if the attribute is
     *            namespaced, otherwise null.
     * @param localName The local name of the dynamic attribute without the prefix.
     * @param value The value of the dynamic attribute to be set.
     * @throws JspException if an error occurs while setting the dynamic attribute.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void setDynamicAttribute(String arg0, String localName, Object value) throws JspException
    {
        tagAttributes.put(localName, value);
    }
}