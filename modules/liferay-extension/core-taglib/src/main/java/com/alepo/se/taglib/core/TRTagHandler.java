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
 * The TRTagHandler class is responsible for handling the
 * <tr>
 * (table row) tag in a dynamic and customizable way. It extends from AlepoBodyTagSupport
 * to gain tag-processing capabilities and implements the DynamicAttributes interface to
 * support additional attributes that are not statically defined in the tag library
 * descriptor. This class allows for the dynamic addition of attributes to the
 * <tr>
 * tag, which can be useful for adding styles, classes, or custom attributes that enhance
 * the functionality or appearance of table rows in the rendered HTML.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class TRTagHandler extends AlepoBodyTagSupport implements DynamicAttributes
{

    private String dependson;
    /**
     * The tagAttributes map holds the dynamic attributes associated with a TR (table row)
     * HTML tag. It is used to store attributes such as 'class', 'style', 'id', etc.,
     * which can be added to the TR tag at runtime. This map gets populated through the
     * DynamicAttributes interface implemented by this class.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    Log _logger = LogFactoryUtil.getLog(TRTagHandler.class);


    /**
     * Initializes the body of the tag. This method is called after doStartTag() if the
     * tag handler implements BodyTag. It is used to set up any necessary state or to
     * output content before the body of the tag is evaluated.
     *
     * @throws JspException If an error occurred while initializing the body.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void doInitBody() throws JspException
    {
        super.doInitBody();
    }


    /**
     * Starts the processing of the tag. This method is called when the JSP engine
     * encounters the start tag of a custom tag. It can be used to perform setup
     * operations or to output content to the JSP output stream.
     *
     * @return An integer constant indicating what action the JSP engine should take next.
     *
     * @AIGeneratedComment.
     */
    public int doStartTag()
    {
        return EVAL_BODY_BUFFERED;
    }


    /**
     * Completes the processing of the tag. This method is called when the JSP engine
     * encounters the end tag of a custom tag. It can be used to perform any
     * post-processing or cleanup required after the tag body has been evaluated.
     *
     * @return An integer constant indicating how the rest of the page should be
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
                out.println("<tr " + attributes.toString() + " " + fixedAttr + " > " + str + "</tr>");
            }
            else
            {
                out.println("<tr " + attributes.toString() + " " + fixedAttr + " > " + "" + "</tr>");
            }
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
        return EVAL_PAGE;
    }


    /**
     * Retrieves the dependency information for the custom JSP tag. This can be used to
     * check if there is a prerequisite that must be met before the tag can be processed.
     *
     * @return A String representing the dependency.
     *
     * @AIGeneratedComment.
     */
    public String getDependson()
    {
        return dependson;
    }


    /**
     * Specifies a dependency for the custom JSP tag. This can be used to define a
     * prerequisite that must be met before the tag can be processed.
     *
     * @param dependson A String representing the dependency.
     *
     * @AIGeneratedComment.
     */
    public void setDependson(String dependson)
    {
        this.dependson = dependson;
    }


    /**
     * Retrieves the attributes set on a custom JSP tag. The attributes are returned as a
     * map where each key-value pair represents the attribute name and its value.
     *
     * @return A Map containing the attributes set on the tag.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getTagAttributes()
    {
        return tagAttributes;
    }


    /**
     * Sets the attributes for a custom JSP tag. The attributes are provided as a map
     * where each key-value pair represents the attribute name and its value.
     *
     * @param tagAttributes A Map containing the attributes to set on the tag.
     *
     * @AIGeneratedComment.
     */
    public void setTagAttributes(Map<String, Object> tagAttributes)
    {
        this.tagAttributes = tagAttributes;
    }


    /**
     * Retrieves the logger associated with the current instance. This logger is used to
     * log messages for the operations performed by the instance.
     *
     * @return The Log instance associated with this class.
     *
     * @AIGeneratedComment.
     */
    public Log get_logger()
    {
        return _logger;
    }


    /**
     * Assigns a logger to the current instance. This logger is used to log messages for
     * the operations performed by the instance.
     *
     * @param logger The Log instance to be associated with this class.
     *
     * @AIGeneratedComment.
     */
    public void set_logger(Log logger)
    {
        _logger = logger;
    }


    /**
     * Sets a dynamic attribute on a custom JSP tag. It allows the tag handler to accept
     * arbitrary attributes by storing them in a key-value pair format. The method throws
     * a JspException if the attribute cannot be set for some reason.
     *
     * @param arg0 The namespace URI of the attribute, which can be null if it does not
     *            belong to any namespace.
     * @param localName The local name of the attribute (i.e., without prefix).
     * @param value The value of the attribute to be set.
     * @throws JspException If setting the attribute fails.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void setDynamicAttribute(String arg0, String localName, Object value) throws JspException
    {
        tagAttributes.put(localName, value);
    }
}