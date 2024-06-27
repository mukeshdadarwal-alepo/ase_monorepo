package com.alepo.se.taglib.core;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.DynamicAttributes;

import org.apache.commons.lang.StringUtils;

import com.alepo.se.taglib.util.RoleBasedAccess;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;


/**
 * The ButtonTagHandler class extends the functionality of AlepoBodyTagSupport to handle
 * custom button elements in a web application.
 *
 * This class provides the ability to process custom button tags within JSP pages and
 * supports dynamic attributes that can be added at runtime. It is typically used to
 * create interactive buttons that can trigger events or actions defined in a web
 * application's business logic. The implementation of DynamicAttributes interface allows
 * this tag handler to accept arbitrary attributes beyond the tag's standard set, making
 * it highly flexible and adaptable to different use cases.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@SuppressWarnings("serial")
public class ButtonTagHandler extends AlepoBodyTagSupport implements DynamicAttributes
{

    private String dependson;
    private String languageKey;
    private String iconClass;
    /**
     * A map to hold tag attributes. This map serves as a container for all the attributes
     * set on the custom tag, allowing for dynamic attribute setting and retrieval.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    private static Log _logger = LogFactoryUtil.getLog(ButtonTagHandler.class);

    /**
     * Begins processing of the tag. This method is called before the body of the tag is
     * processed (if any). It can be used to set up resources or to output initial content
     * to the JSP writer.
     *
     * @return an integer constant indicating whether to evaluate the tag's body content
     *
     * @AIGeneratedComment.
     */
    public int doStartTag()
    {
        return EVAL_BODY_BUFFERED;
    }


    /**
     * Completes the processing of the tag. This method is called after the JSP engine
     * processes the tag's body content (if any). It can be used to perform cleanup or to
     * output content to the JSP writer.
     *
     * @return an integer constant indicating how to proceed with the JSP processing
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
            RoleBasedAccess rolebasedAccess = new RoleBasedAccess(getAlepoPortletMapClass());
            HttpServletRequest request = (HttpServletRequest) pageContext.getRequest();
            String value = LanguageUtil.get(request.getLocale(), languageKey);
            JspWriter out = pageContext.getOut();
            StringBuilder attributes = new StringBuilder();
            if (dependson == null)
            {
                dependson = "";
            }
            if (iconClass == null)
            {
                iconClass = "";
            }
            String fixedAttr = rolebasedAccess.getDisplay(dependson);
            fixedAttr = fixedAttr + " " + rolebasedAccess.getDisabled(dependson);
            for (Entry<String, Object> tagAttribute : tagAttributes.entrySet())
            {
                if (tagAttribute.getKey().equals("id"))
                {
                    setId((String) tagAttribute.getValue());
                }
                else
                {
                    attributes.append(" " + tagAttribute.getKey() + "='" + tagAttribute.getValue() + "'");
                }
            }
            if (!StringUtils.isEmpty(str))
            {
                out.println("<button type='button' id='" + getElementIdentifier() + "' name='" + dependson + "' " + attributes.toString() + " "
                        + fixedAttr + ">");
                if (iconClass != null && !iconClass.trim().isEmpty()) {
                    out.println("<i class='" + iconClass + "'></i> " + value);
                }
                else{

                    out.println(value);
                }
                out.println("</button>");
            }
            else
            {
                out.println("<button type='button' id='" + getElementIdentifier() + "' name='" + dependson + "' " + attributes.toString() + " "
                        + fixedAttr + ">");
                if (iconClass != null && !iconClass.trim().isEmpty()) {
                    out.println("<i class='" + iconClass + "'></i> " + value);
                }
                else{

                    out.println(value);
                }
                out.println("</button>");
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
     * Retrieves the map of attributes that have been set for this tag. This map can be
     * used to access the data and configurations provided to the tag.
     *
     * @return the map containing the attributes set for this tag
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getTagAttributes()
    {
        return tagAttributes;
    }


    /**
     * Sets the attributes for the tag. This can be used to pass in data and
     * configurations for the tag from the JSP page.
     *
     * @param tagAttributes a map containing the attributes to set for this tag
     *
     * @AIGeneratedComment.
     */
    public void setTagAttributes(Map<String, Object> tagAttributes)
    {
        this.tagAttributes = tagAttributes;
    }


    /**
     * Gets the identifier of the tag on which the current tag depends. This method is
     * typically used to determine if a tag's processing should be altered based on the
     * state of another tag.
     *
     * @return the identifier of the dependent tag
     *
     * @AIGeneratedComment.
     */
    public String getDependson()
    {
        return dependson;
    }


    /**
     * Specifies a dependency for the tag. This can be used to indicate that the current
     * tag's processing should be conditional based on the presence or state of another
     * tag.
     *
     * @param dependson the identifier of the tag on which the current tag depends
     *
     * @AIGeneratedComment.
     */
    public void setDependson(String dependson)
    {
        this.dependson = dependson;
    }


    /**
     * Retrieves the language key that has been set for this tag. This key can be used to
     * obtain the appropriate translation for the tag content.
     *
     * @return the language key set for this tag
     *
     * @AIGeneratedComment.
     */
    public String getLanguageKey()
    {
        return languageKey;
    }


    /**
     * Sets the language key attribute, which may be used to localize the content of the
     * tag. This key is typically used to fetch the appropriate translation for the tag
     * content.
     *
     * @param languageKey the key representing the language or translation string
     *
     * @AIGeneratedComment.
     */
    public void setLanguageKey(String languageKey)
    {
        this.languageKey = languageKey;
    }


    /**
     * Sets a dynamic attribute as per the JSP custom tag contract. This allows users of
     * the tag to set attributes that are not statically defined. Typically used to
     * support data-* attributes in HTML5.
     *
     * @param arg0 the URI of the attribute (ignored in this implementation)
     * @param localName the local name of the attribute to set
     * @param value the value of the attribute to set
     * @throws JspException if an error occurs while attempting to set the attribute
     *
     * @AIGeneratedComment.
     */
    @Override
    public void setDynamicAttribute(String arg0, String localName, Object value) throws JspException
    {
        tagAttributes.put(localName, value);
    }


    /**
     * Retrieves the CSS class of the button's icon. This class can be used to identify
     * the icon style and is typically used in conjunction with stylesheets to render the
     * visual representation of the icon.
     *
     * @return The CSS class name of the button's icon. @AIGeneratedComment.
     */
    public String getIconClass()
    {
        return iconClass;
    }


    /**
     * Sets the CSS class for the icon on the button. This class is used to apply specific
     * styles to the button icon, typically to display an icon image or to style the icon
     * container.
     *
     * @param iconClass The CSS class to set for the button icon. @AIGeneratedComment.
     */
    public void setIconClass(String iconClass)
    {
        this.iconClass = iconClass;
    }
}
