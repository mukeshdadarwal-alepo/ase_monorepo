package com.alepo.se.taglib.core;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.DynamicAttributes;

import org.apache.commons.lang.StringUtils;

import com.alepo.se.taglib.util.RoleBasedAccess;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * The DivTagHandler class is responsible for handling the custom tag functionality for a
 * DIV element in a JSP page. It extends the AlepoBodyTagSupport class to leverage the tag
 * support infrastructure provided by Alepo and implements the DynamicAttributes interface
 * to handle dynamic attributes set on the custom tag. This allows for flexible tag
 * attributes which are not statically defined in the TLD file.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class DivTagHandler extends AlepoBodyTagSupport implements DynamicAttributes
{

    private String dependson;
    /**
     * This map holds the dynamic attributes associated with a DIV HTML tag. It is used to
     * store the attributes and their corresponding values which can be later retrieved
     * and processed to render the DIV element with these attributes.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    Log _logger = LogFactoryUtil.getLog(DivTagHandler.class);


    /**
     * Initializes the body processing of the tag. This method is called to perform any
     * necessary setup before the body of the tag is processed.
     *
     * @throws JspException If an error occurs during body initialization
     *
     * @AIGeneratedComment.
     */
    @Override
    public void doInitBody() throws JspException
    {
        super.doInitBody();
    }


    /**
     * Processes the start tag for this tag handler. This method is called when the start
     * tag is encountered, and it performs initialization and processing needed before the
     * body is evaluated.
     *
     * @return An integer constant indicating whether to evaluate the body or skip it
     *
     * @AIGeneratedComment.
     */
    public int doStartTag()
    {
        return EVAL_BODY_BUFFERED;
    }


    /**
     * Processes the end tag for this tag handler. This method is called when the end tag
     * is encountered, and it performs any necessary finalization or cleanup.
     *
     * @return An integer constant indicating the processing behavior following the tag
     *
     * @AIGeneratedComment.
     */
    public int doEndTag()
    {
        try
        {
            bodyContent = getBodyContent();
            String str = bodyContent.getString();
            RoleBasedAccess rolebasedAccess = new RoleBasedAccess(getAlepoPortletMapClass());
            JspWriter out = pageContext.getOut();
            StringBuilder attributes = new StringBuilder();
            String fixedAttr = rolebasedAccess.getDisplay(dependson);
            for (Entry<String, Object> tagAttribute : tagAttributes.entrySet())
            {
                attributes.append(" " + tagAttribute.getKey() + "='" + tagAttribute.getValue() + "'");
            }
            if (!StringUtils.isEmpty(str))
            {
                out.println("<div " + attributes.toString() + " " + fixedAttr + " > " + str + "</div>");
            }
            else
            {
                out.println("<div " + attributes.toString() + " " + fixedAttr + " > " + "" + "</div>");
            }
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
        return EVAL_PAGE;
    }


    /**
     * Retrieves the dependency information for this tag. This information can be used to
     * determine what resources or other tags this tag relies on.
     *
     * @return A string representing the dependencies of this tag
     *
     * @AIGeneratedComment.
     */
    public String getDependson()
    {
        return dependson;
    }


    /**
     * Specifies a dependency for this tag on another resource or tag. This is used to
     * ensure that the tag is processed only after its dependencies have been met.
     *
     * @param dependson A string representing the resource or tag that this tag depends on
     *
     * @AIGeneratedComment.
     */
    public void setDependson(String dependson)
    {
        this.dependson = dependson;
    }


    /**
     * Retrieves the map of attributes set on this tag. This map contains the names and
     * values of all attributes that have been set, which can be used for processing or
     * inspection.
     *
     * @return A map of attribute names to their corresponding values
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getTagAttributes()
    {
        return tagAttributes;
    }


    /**
     * Sets the attributes for this tag from a map. This allows dynamic configuration of
     * the tag's attributes, which can be used at runtime to control tag behavior.
     *
     * @param tagAttributes A map containing attribute names and their corresponding
     *            values
     *
     * @AIGeneratedComment.
     */
    public void setTagAttributes(Map<String, Object> tagAttributes)
    {
        this.tagAttributes = tagAttributes;
    }


    /**
     * Retrieves the logger associated with this tag handler. This logger is used for
     * logging operations within the tag.
     *
     * @return The logging instance used by this tag handler
     *
     * @AIGeneratedComment.
     */
    public Log get_logger()
    {
        return _logger;
    }


    /**
     * Assigns a logger to this tag handler. This allows the tag to perform logging
     * operations, such as reporting errors or tracing.
     *
     * @param logger The logging instance to be used by this tag handler
     *
     * @AIGeneratedComment.
     */
    public void set_logger(Log logger)
    {
        _logger = logger;
    }


    /**
     * Sets a dynamic attribute to the tag, which is not explicitly defined as a tag
     * attribute in the TLD. This is used to support the tag's dynamic attributes feature,
     * allowing users to set custom attributes.
     *
     * @param arg0 The namespace URI, or null if no namespace is associated with the
     *            attribute
     * @param localName The local name of the attribute
     * @param value The value of the dynamic attribute to be set
     * @throws JspException If an error occurs while setting the dynamic attribute
     *
     * @AIGeneratedComment.
     */
    @Override
    public void setDynamicAttribute(String arg0, String localName, Object value) throws JspException
    {
        tagAttributes.put(localName, value);
    }
}