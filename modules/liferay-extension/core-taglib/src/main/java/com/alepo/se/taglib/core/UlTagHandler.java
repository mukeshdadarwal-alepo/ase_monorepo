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
 * The UlTagHandler class is responsible for handling the custom behavior of the UL
 * (unordered list) HTML tag within JSP pages. This class extends the AlepoBodyTagSupport
 * class to leverage common tag handling functionality and implements the
 * DynamicAttributes interface to support dynamic attributes at runtime. It can be used to
 * modify the UL tag behavior, add additional processing logic, or handle dynamic
 * attributes that are not statically defined in the JSP.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class UlTagHandler extends AlepoBodyTagSupport implements DynamicAttributes
{

    private String dependson;
    /**
     * A map to hold tag attributes as key-value pairs. This map is used to store the
     * attributes assigned to the UL (unordered list) HTML tag that this handler will
     * process. The attributes can include standard HTML attributes such as 'class', 'id',
     * etc., and are populated at runtime based on the tag's usage in a JSP page.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    Log _logger = LogFactoryUtil.getLog(UlTagHandler.class);


    /**
     * Initializes the body of the tag. This method is called by the JSP engine after
     * doStartTag, if the tag's body is to be evaluated. It can be used to perform any
     * initialization needed before the body is processed.
     *
     * @throws JspException if an error occurs during initialization of the tag body.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void doInitBody() throws JspException
    {
        super.doInitBody();
    }


    /**
     * Processes the start of the tag. This method is invoked by the JSP engine when the
     * start tag of this tag is encountered. The method can perform initialization and
     * return a directive to the JSP engine, such as whether to evaluate the tag's body or
     * skip it.
     *
     * @return An integer constant indicating how the JSP engine should process the body
     *         of the tag. Standard return values include EVAL_BODY_INCLUDE or SKIP_BODY.
     *
     * @AIGeneratedComment.
     */
    public int doStartTag()
    {
        return EVAL_BODY_BUFFERED;
    }


    /**
     * Processes the end of the tag. This method is called when the end tag is encountered
     * in the JSP. The method can perform any necessary cleanup or processing after the
     * tag's body has been evaluated.
     *
     * @return An integer constant indicating how the JSP engine should proceed after the
     *         tag is processed. Standard return values include EVAL_PAGE or SKIP_PAGE.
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
                out.println("<ul " + attributes.toString() + " " + fixedAttr + " > " + str + "</ul>");
            }
            else
            {
                out.println("<ul " + attributes.toString() + " " + fixedAttr + " > " + "" + "</ul>");
            }
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
        return EVAL_PAGE;
    }


    /**
     * Retrieves the value of the 'dependson' attribute for this tag. This method allows
     * for checking which resource or tag this tag has declared a dependency on.
     *
     * @return The value of the 'dependson' attribute, indicating the dependency.
     *
     * @AIGeneratedComment.
     */
    public String getDependson()
    {
        return dependson;
    }


    /**
     * Sets the 'dependson' attribute of this tag, which may indicate a dependency on
     * another resource or tag. This method is typically used to define an execution order
     * or to specify that the current tag relies on the presence or state of another.
     *
     * @param dependson A String indicating the resource or tag that this tag depends on.
     *
     * @AIGeneratedComment.
     */
    public void setDependson(String dependson)
    {
        this.dependson = dependson;
    }


    /**
     * Retrieves a map of the attributes currently set on this tag. This method provides
     * access to all the attributes that have been set, which can be useful for debugging
     * or processing.
     *
     * @return A Map containing the current attribute names and values for this tag.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getTagAttributes()
    {
        return tagAttributes;
    }


    /**
     * Sets the attributes for this tag from a map of attribute names to their values.
     * This method allows for the bulk setting of tag attributes, which can simplify tag
     * configuration.
     *
     * @param tagAttributes A Map containing attribute names as keys and corresponding
     *            attribute values.
     *
     * @AIGeneratedComment.
     */
    public void setTagAttributes(Map<String, Object> tagAttributes)
    {
        this.tagAttributes = tagAttributes;
    }


    /**
     * Retrieves the logger currently associated with this tag. This method provides
     * access to the logger that was set using set_logger, allowing for message logging.
     *
     * @return The current Log instance associated with this tag.
     *
     * @AIGeneratedComment.
     */
    public Log get_logger()
    {
        return _logger;
    }


    /**
     * Assigns a logger to this tag for logging purposes. This method allows the tag to
     * log messages, which can be useful for debugging or auditing.
     *
     * @param logger The Log instance that will be used for logging messages.
     *
     * @AIGeneratedComment.
     */
    public void set_logger(Log logger)
    {
        _logger = logger;
    }


    /**
     * Sets a dynamic attribute with a local name and value on the tag. This method allows
     * the tag to support dynamic attributes, which are not explicitly defined as tag
     * attributes. If the attribute cannot be set, a JspException is thrown.
     *
     * @param arg0 The namespace URI of the attribute, which is ignored in this method as
     *            it supports only local names.
     * @param localName The local name of the dynamic attribute to be set.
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