package com.alepo.se.taglib.core;

import com.alepo.se.taglib.util.RoleBasedAccess;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.DynamicAttributes;


/**
 * The MessageTagHandler class is a custom tag handler that extends the
 * AlepoBodyTagSupport to provide additional functionality for message handling in JSPs.
 * It supports dynamic attributes, allowing developers to add custom attributes to the tag
 * that can influence its behavior at runtime.
 *
 * This class is typically used to create custom tags that can output messages, handle
 * localization, or perform other message-related operations within a JSP.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class MessageTagHandler extends AlepoBodyTagSupport implements DynamicAttributes
{

    private String dependson = "";
    private String key;
    /**
     * A collection to store tag-specific attributes. The keys represent the attribute
     * names, and the corresponding values are the attribute values. This map is used to
     * dynamically handle the attributes that are set on the custom tag within the JSP.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    Log _logger = LogFactoryUtil.getLog(MessageTagHandler.class);


    /**
     * Prepares the body of the tag for execution. This method is invoked after
     * doStartTag() if the tag evaluation includes the body. It can be used to set up any
     * necessary resources or state before the body is processed.
     *
     * @throws JspException if an error occurred while processing the body.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void doInitBody() throws JspException
    {
        super.doInitBody();
    }


    /**
     * Executes at the start of the tag being encountered within the JSP. This method is
     * used to perform tag initialization and to output any content to the JSP writer.
     *
     * @return SKIP_BODY to skip the tag body execution or EVAL_BODY_INCLUDE to process
     *         the tag body.
     * @throws JspException if a JSP error occurs.
     *
     * @AIGeneratedComment.
     */
    public int doStartTag()
    {
        return EVAL_BODY_BUFFERED;
    }


    /**
     * Completes the processing of the tag. This method is called when the JSP engine
     * encounters the tag's end tag. It can perform any post-processing, such as releasing
     * resources or forwarding to another page.
     *
     * @return An integer constant deciding what action the JSP engine should take next.
     * @throws JspException If an error occurred while processing the end tag.
     *
     * @AIGeneratedComment.
     */
    public int doEndTag()
    {
        try
        {
            bodyContent = getBodyContent();
            RoleBasedAccess rolebasedAccess = new RoleBasedAccess(getAlepoPortletMapClass());
            JspWriter out = pageContext.getOut();
            HttpServletRequest request = (HttpServletRequest) pageContext.getRequest();
            String value = LanguageUtil.get(request.getLocale(), key);
            out.println(value + rolebasedAccess.getRequiredFont(dependson));
        }
        catch (Exception e)
        {
            _logger.error(e);
        }
        return EVAL_PAGE;
    }


    /**
     * Retrieves the dependency relationship for this tag. The returned string represents
     * the tags that this tag depends on, which affects the processing order.
     *
     * @return A string representing the dependencies of this tag.
     *
     * @AIGeneratedComment.
     */
    public String getDependson()
    {
        return dependson;
    }


    /**
     * Assigns a dependency relationship for this tag. The 'dependson' attribute is used
     * to specify other tags that this tag depends on, ensuring proper processing order.
     *
     * @param dependson A string representing the other tags this tag depends on.
     *
     * @AIGeneratedComment.
     */
    public void setDependson(String dependson)
    {
        this.dependson = dependson;
    }


    /**
     * Retrieves the map of tag attributes. This map contains the names and values of all
     * attributes that have been set for this tag.
     *
     * @return A map of attribute names to their corresponding values.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getTagAttributes()
    {
        return tagAttributes;
    }


    /**
     * Sets the tag attributes which are used when rendering the tag. This method provides
     * a way to set multiple attributes at once using a map.
     *
     * @param tagAttributes A map containing attribute names and their corresponding
     *            values.
     *
     * @AIGeneratedComment.
     */
    public void setTagAttributes(Map<String, Object> tagAttributes)
    {
        this.tagAttributes = tagAttributes;
    }


    /**
     * Retrieves the logger instance associated with this tag. The logger can be used to
     * log information, warnings, or errors encountered by the tag handler.
     *
     * @return The Log instance currently associated with this tag handler.
     *
     * @AIGeneratedComment.
     */
    public Log get_logger()
    {
        return _logger;
    }


    /**
     * Sets the logger instance for this tag. The logger is used for logging information,
     * warnings, or errors that occur during the processing of the tag.
     *
     * @param logger The Log instance to be associated with this tag handler.
     *
     * @AIGeneratedComment.
     */
    public void set_logger(Log logger)
    {
        _logger = logger;
    }


    /**
     * Retrieves the key attribute of the tag. The key is used to identify associated
     * values or messages that this tag represents.
     *
     * @return The key currently set for this tag.
     *
     * @AIGeneratedComment.
     */
    public String getKey()
    {
        return key;
    }


    /**
     * Sets the key attribute of the tag. This key is typically used as an identifier to
     * retrieve corresponding values or messages from resource bundles or similar.
     *
     * @param key The key to set for this tag.
     *
     * @AIGeneratedComment.
     */
    public void setKey(String key)
    {
        this.key = key;
    }


    /**
     * Sets a dynamic attribute to be used in the JSP tag. This method allows custom
     * attributes that are not statically defined in the tag class to be set. The method
     * stores the attribute in a map, which will then be processed when the tag is
     * rendered.
     *
     * @param arg0 The namespace URI of the attribute or null if it does not belong to any
     *            namespace.
     * @param localName The local name of the attribute (without prefix).
     * @param value The value of the attribute to be set.
     * @throws JspException If an error occurs while setting the dynamic attribute.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void setDynamicAttribute(String arg0, String localName, Object value) throws JspException
    {
        tagAttributes.put(localName, value);
    }
}