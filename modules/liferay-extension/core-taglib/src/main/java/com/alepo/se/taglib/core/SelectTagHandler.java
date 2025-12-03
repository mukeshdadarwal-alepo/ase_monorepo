package com.alepo.se.taglib.core;

import com.alepo.se.taglib.util.RoleBasedAccess;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.DynamicAttributes;

import org.apache.commons.lang.StringUtils;


/**
 * The SelectTagHandler class extends the functionality of AlepoBodyTagSupport to provide
 * custom handling of select tags in JSP pages. It supports dynamic attributes, allowing
 * developers to add additional attributes to the select tag that are not predefined in
 * the tag library descriptor.
 *
 * This class is typically used in conjunction with custom tag libraries that enhance the
 * functionality of standard HTML form elements within JSP pages.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@SuppressWarnings("serial")
public class SelectTagHandler extends AlepoBodyTagSupport implements DynamicAttributes
{

    /**
     * A map to hold tag attributes. This is used internally to manage the attributes that
     * have been set on this tag, allowing for the dynamic addition and retrieval of tag
     * attributes throughout the tag's lifecycle.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    private static final Log _logger = LogFactoryUtil.getLog(SelectTagHandler.class);


    /**
     * Begins the processing of the tag. This method is called by the JSP container when
     * the start tag is encountered. It is responsible for setting up any necessary state
     * or output that is required before the body of the tag is processed.
     *
     * @return An integer constant indicating how the JSP container should proceed with
     *         the body of the tag. Typically, it returns EVAL_BODY_INCLUDE or SKIP_BODY.
     *
     * @AIGeneratedComment.
     */
    public int doStartTag()
    {
        return EVAL_BODY_BUFFERED;
    }


    /**
     * Completes the processing of the tag. This method is called by the JSP container
     * when the end tag is encountered. Any resources allocated during the tag's lifecycle
     * can be released here, and post-processing of the tag's work can be performed.
     *
     * @return An integer constant indicating how the JSP container should proceed after
     *         the tag is processed. Typically, it returns EVAL_PAGE or SKIP_PAGE.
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
            if (StringUtils.isEmpty(str))
            {
                str = "<option></option>";
            }
            RoleBasedAccess rolebasedAccess = new RoleBasedAccess(getAlepoPortletMapClass());
            JspWriter out = pageContext.getOut();
            StringBuilder attributes = new StringBuilder();
            String fixedAttr = rolebasedAccess.getDisplay(getName());
            fixedAttr = fixedAttr + rolebasedAccess.getDisabled(getName());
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
                    attributes.append(" " + tagAttribute.getKey() + "=\"" + tagAttribute.getValue() + "\"");
                }
            }
            if (!StringUtils.isEmpty(requiredClass) && !requiredAppended)
            {
                out.println("<select class='required' id='" + getElementIdentifier() + "' name='" + getNameSpace(pageContext.getRequest()) + getName()
                        + "'" + attributes.toString() + " " + fixedAttr + " > " + str + "</select>");
            }
            else
            {
                out.println("<select  id='" + getElementIdentifier() + "' name='" + getNameSpace(pageContext.getRequest()) + getName() + "'"
                        + attributes.toString() + " " + fixedAttr + " > " + str + "</select>");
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
     * Retrieves the attributes currently set on this tag. This method provides access to
     * the internal state of the tag, allowing for inspection of the attributes that have
     * been set, typically for debugging or logging purposes.
     *
     * @return A map containing the current attributes of this tag, with attribute names
     *         as keys and their corresponding values as map values.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getTagAttributes()
    {
        return tagAttributes;
    }


    /**
     * Sets the attributes for this tag from a map. This method allows setting multiple
     * attributes at once and is typically used to initialize the tag with a set of
     * attributes at the beginning of tag processing.
     *
     * @param tagAttributes A map containing attribute names as keys and their
     *            corresponding values as map values.
     *
     * @AIGeneratedComment.
     */
    public void setTagAttributes(Map<String, Object> tagAttributes)
    {
        this.tagAttributes = tagAttributes;
    }


    /**
     * Sets a dynamic attribute to this tag handler. Dynamic attributes allow this tag to
     * accept additional attributes that are not statically defined. This is typically
     * used for tag libraries that support data-* attributes or other custom attributes.
     *
     * @param arg0 The namespace URI of the attribute, which is ignored in this
     *            implementation since dynamic attributes do not have a namespace.
     * @param localName The local name of the attribute (without the prefix).
     * @param value The value to be set for the attribute.
     * @throws JspException if an error occurs while setting the attribute.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void setDynamicAttribute(String arg0, String localName, Object value) throws JspException
    {
        tagAttributes.put(localName, value);
    }
}
