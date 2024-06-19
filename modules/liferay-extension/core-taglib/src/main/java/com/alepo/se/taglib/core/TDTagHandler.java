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
 * The TDTagHandler class, a custom tag handler extending AlepoBodyTagSupport and
 * implementing DynamicAttributes.
 *
 * This class serves as a handler for custom tags within a JSP environment, providing
 * support for dynamic attributes. It enables the tag to accept arbitrary attributes at
 * runtime, which are then processed and stored in the tagAttributes map. The class is
 * typically involved in rendering custom UI components or processing data in a web
 * application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class TDTagHandler extends AlepoBodyTagSupport implements DynamicAttributes
{

    private String dependson;
    /**
     * A private map to hold tag attributes and their corresponding values. This map is
     * used to store the dynamic attributes passed to the custom tag and allows for easy
     * access and manipulation of tag attributes within the TDTagHandler class. The
     * HashMap implementation provides quick retrieval of attributes.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    Log _logger = LogFactoryUtil.getLog(TDTagHandler.class);


    /**
     * Initializes the body processing of the custom tag. This method is called after the
     * start tag is processed but before the body content is evaluated. It allows for
     * setup that is specific to the body processing of the tag.
     *
     * @throws JspException If an error occurs during the initialization of the tag body.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void doInitBody() throws JspException
    {
        super.doInitBody();
    }


    /**
     * Processes the start tag of the custom tag. This method is called by the JSP engine
     * when the start of the tag is encountered. It performs initialization and sets up
     * the necessary environment for the tag's body to be processed.
     *
     * @return An integer constant that determines how the tag's body is to be evaluated.
     *
     * @AIGeneratedComment.
     */
    public int doStartTag()
    {
        return EVAL_BODY_BUFFERED;
    }


    /**
     * Processes the end tag of the custom tag. This method is called when the JSP engine
     * encounters the end of the tag. It performs any necessary finalization such as
     * releasing resources or notifying listeners.
     *
     * @return An integer constant indicating how the rest of the JSP content should be
     *         processed.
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
                out.println("<td " + attributes.toString() + " " + fixedAttr + " > " + str + "</td>");
            }
            else
            {
                out.println("<td " + attributes.toString() + " " + fixedAttr + " > " + "" + "</td>");
            }
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
        return EVAL_PAGE;
    }


    /**
     * Retrieves the dependency identifier for the custom tag. This method can be used to
     * determine if the tag has any dependencies that must be satisfied before execution.
     *
     * @return A String representing the dependency identifier of the tag.
     *
     * @AIGeneratedComment.
     */
    public String getDependson()
    {
        return dependson;
    }


    /**
     * Sets a dependency identifier for the custom tag. This identifier can be used to
     * manage tag dependencies, ensuring that certain processing steps occur before the
     * tag is executed.
     *
     * @param dependson A String representing the dependency identifier for the tag.
     *
     * @AIGeneratedComment.
     */
    public void setDependson(String dependson)
    {
        this.dependson = dependson;
    }


    /**
     * Retrieves the map of attributes that have been set for this custom tag. This method
     * can be used to inspect the attributes which have been assigned to the tag,
     * potentially for debugging or logging purposes.
     *
     * @return A Map representing the current set of attributes for the tag.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getTagAttributes()
    {
        return tagAttributes;
    }


    /**
     * Sets the attributes for the custom tag from a map. This allows for dynamic
     * assignment of tag attributes at runtime, facilitating the use of the tag in various
     * contexts.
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
     * Retrieves the logger instance currently being used by this tag handler. This method
     * allows external entities to access the logger to perform logging operations.
     *
     * @return The Log instance currently set in the tag handler.
     *
     * @AIGeneratedComment.
     */
    public Log get_logger()
    {
        return _logger;
    }


    /**
     * Assigns the logger instance to be used by this tag handler. This method allows for
     * the injection of a logging utility which can be used throughout the tag's
     * processing.
     *
     * @param logger The Log instance to be used for logging purposes within the tag
     *            handler.
     *
     * @AIGeneratedComment.
     */
    public void set_logger(Log logger)
    {
        _logger = logger;
    }


    /**
     * Sets a dynamic attribute on the custom tag, allowing for additional data to be
     * associated with the tag that isn't explicitly defined as a tag attribute. This can
     * be used to pass data to the tag handler at runtime.
     *
     * @param arg0 The namespace URI of the attribute, or null if the attribute has no
     *            namespace or the tag handler is not namespace-aware.
     * @param localName The local name of the attribute (without prefix).
     * @param value The value to assign to the attribute.
     * @throws JspException If an error occurs while attempting to set the attribute.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void setDynamicAttribute(String arg0, String localName, Object value) throws JspException
    {
        tagAttributes.put(localName, value);
    }
}