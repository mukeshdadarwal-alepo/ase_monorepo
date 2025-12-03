package com.alepo.se.taglib.core;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.taglib.util.RoleBasedAccess;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.DynamicAttributes;

import org.apache.commons.lang.StringUtils;


/**
 * The SpanTagHandler class is a custom JSP tag handler that extends AlepoBodyTagSupport.
 * It supports dynamic attributes, allowing it to process additional attributes that are
 * not statically defined in the tag class. This class is designed to handle the <span>
 * tag with custom behavior and attributes in JSP pages.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class SpanTagHandler extends AlepoBodyTagSupport implements DynamicAttributes
{

    private String dependson;
    /**
     * A map to store the dynamic attributes set on the SpanTagHandler. This map holds
     * attributes which are not explicitly defined by the tag but are added at runtime.
     * These attributes can be accessed and manipulated during the tag's lifecycle.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    Log _logger = LogFactoryUtil.getLog(SpanTagHandler.class);


    /**
     * Initializes the body processing of the SpanTagHandler. This method is called to
     * prepare the tag handler for its body content processing. It is invoked before the
     * body content is evaluated and is typically used to set up initial state or perform
     * setup tasks.
     *
     * @throws JspException if an error occurred while processing this tag
     *
     * @AIGeneratedComment.
     */
    @Override
    public void doInitBody() throws JspException
    {
        super.doInitBody();
    }


    /**
     * Processes the start tag of this custom tag. This method is called when the start
     * tag of the custom tag is encountered. It initializes necessary resources and
     * prepares the tag for execution.
     *
     * @return An integer constant indicating what to do next (e.g., SKIP_BODY,
     *         EVAL_BODY_INCLUDE).
     *
     * @AIGeneratedComment.
     */
    public int doStartTag()
    {
        return EVAL_BODY_BUFFERED;
    }


    /**
     * Processes the end tag of this custom tag. This method is called when the end tag of
     * the custom tag is encountered. It performs any necessary finalization tasks and
     * evaluates the tag's body.
     *
     * @return An integer constant indicating the processing action to take next.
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
                if (tagAttribute.getKey().equals("currencyFormat") && tagAttribute.getValue().equals("true"))
                {
                    str = currencyFormatter(str);
                }
                attributes.append(" " + tagAttribute.getKey() + "='" + tagAttribute.getValue() + "'");
            }
            if (!StringUtils.isEmpty(str))
            {
                out.println("<span " + attributes.toString() + " " + fixedAttr + " > " + str + "</span>");
            }
            else
            {
                out.println("<span " + attributes.toString() + " " + fixedAttr + " > " + "" + "</span>");
            }
        }
        catch (Exception e)
        {
            _logger.debug(e.getMessage());
            System.out.println(e);
        }
        return EVAL_PAGE;
    }


    /**
     * Formats the given tag content as a currency string. This private method is used
     * internally to format text that represents monetary values, ensuring consistent
     * currency formatting across the application.
     *
     * @param tagContent The string content to be formatted as currency.
     * @return The formatted currency string.
     *
     * @AIGeneratedComment.
     */
    private String currencyFormatter(String tagContent)
    {
        String decimalPlaces = StringPool.BLANK;
        try
        {
            decimalPlaces = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "UICurrencyFormat");
        }
        catch (SystemException e)
        {
            _logger.debug(e.getMessage());
        }
        NumberFormat nFormatter = new DecimalFormat(decimalPlaces);
        return nFormatter.format(Double.parseDouble(tagContent.trim()));
    }


    /**
     * Retrieves the dependency information for the tag. This method provides access to
     * the dependency information that has been set for the tag, which can be used to
     * determine processing order.
     *
     * @return A string representing the dependencies of the tag.
     *
     * @AIGeneratedComment.
     */
    public String getDependson()
    {
        return dependson;
    }


    /**
     * Sets the dependency information for the tag. This method is used to define on which
     * other resources or tags the current tag depends on, which can be crucial for
     * correct tag processing order.
     *
     * @param dependson A string representing the dependencies of the tag.
     *
     * @AIGeneratedComment.
     */
    public void setDependson(String dependson)
    {
        this.dependson = dependson;
    }


    /**
     * Retrieves the map of attributes assigned to the tag. This method provides access to
     * the attributes that have been set for the tag, which can be used during tag
     * processing.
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
     * Assigns a map of attributes to be used by the tag. This method allows for the bulk
     * setting of tag attributes, which can be accessed and used when the tag is
     * processed.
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
     * Retrieves the logger instance currently in use by this class. This method is
     * typically used to obtain the logger for diagnostic purposes.
     *
     * @return The current Log instance used for logging.
     *
     * @AIGeneratedComment.
     */
    public Log get_logger()
    {
        return _logger;
    }


    /**
     * Sets the logger instance for this class. This method allows for the injection of a
     * logging mechanism which can be used throughout the class to log important
     * information or errors.
     *
     * @param logger The Log instance to be used for logging purposes.
     *
     * @AIGeneratedComment.
     */
    public void set_logger(Log logger)
    {
        _logger = logger;
    }


    /**
     * Sets a dynamic attribute with a given local name to a specified value. This method
     * is typically used in custom tag development to handle tag-specific attributes
     * dynamically at runtime.
     *
     * @param arg0 The namespace URI of the attribute to set, or null if the attribute has
     *            no namespace URI or if namespace awareness is not being used for the JSP
     *            page.
     * @param localName The local name of the attribute to set.
     * @param value The value to assign to the attribute.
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