package com.alepo.se.taglib.core;

import com.alepo.se.taglib.util.RoleBasedAccess;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.DynamicAttributes;

import org.apache.commons.lang.StringUtils;


/**
 * The SubmitTagHandler class extends the functionality of AlepoBodyTagSupport to handle
 * custom tag attributes dynamically.
 *
 * This class is specifically designed to process and manage custom tags in JSP pages that
 * require dynamic attributes not predefined in the tag library descriptor. It implements
 * the DynamicAttributes interface to support the addition of arbitrary attributes to
 * custom tags at runtime, providing flexibility in custom tag development and usage.
 *
 * @AIGeneratedComment.
 *
 * @author jitendra.jaware
 */
@SuppressWarnings("serial")
public class SubmitTagHandler extends AlepoBodyTagSupport implements DynamicAttributes
{

    private String dependson;
    private String languageKey;
    private String iconClass;

    /**
     * A map to store the attributes for this tag. The map is used to hold attributes that
     * are dynamically added to this tag and are not defined as standard tag attributes.
     * It provides flexibility to add additional information to the tag during its
     * processing.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    private static Log _logger = LogFactoryUtil.getLog(SubmitTagHandler.class);


    /**
     * Processes the start tag for this tag handler. This method is called by the JSP
     * container when the opening tag of the custom tag is encountered. It performs
     * initial processing and determines if the tag's body should be evaluated.
     *
     * @return An integer constant indicating whether the body of the tag should be
     *         evaluated or skipped.
     *
     * @AIGeneratedComment.
     */
    public int doStartTag()
    {
        return EVAL_BODY_BUFFERED;
    }


    /**
     * Processes the end tag for this tag handler. This method is called by the JSP
     * container when the end tag of the custom tag is encountered. It performs any
     * necessary cleanup and evaluates the tag's body.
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
            String fixedAttr = rolebasedAccess.getDisplay(dependson);
            fixedAttr = fixedAttr + " " + rolebasedAccess.getDisabled(dependson);
            for (Entry<String, Object> tagAttribute : tagAttributes.entrySet())
            {
                attributes.append(" " + tagAttribute.getKey() + "='" + tagAttribute.getValue() + "'");
            }
            if (!StringUtils.isEmpty(str)) {

                out.println("<button type='submit' name='" + dependson + "' " + attributes.toString() + " " + fixedAttr + ">");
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
                out.println("<button type='submit' name='" + dependson + "' " + attributes.toString() + " " + fixedAttr + ">");
                // Check if iconClass is defined and not empty
                if (iconClass != null && !iconClass.trim().isEmpty())
                {
                    out.println("<i class='" + iconClass + "'></i> " + value);
                }
                else
                {
                    // If no iconClass, just output the value text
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
     * Retrieves the map of attributes that have been set for this tag. This map may
     * contain additional information that can be used during the processing of the tag.
     *
     * @return A Map containing the attributes set for this tag.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getTagAttributes()
    {
        return tagAttributes;
    }


    /**
     * Assigns a map of attributes to this tag. The attributes can be used to store
     * additional information that can be accessed during the tag's processing.
     *
     * @param tagAttributes A Map containing the attributes to be set for this tag.
     *
     * @AIGeneratedComment.
     */
    public void setTagAttributes(Map<String, Object> tagAttributes)
    {
        this.tagAttributes = tagAttributes;
    }


    /**
     * Retrieves the dependency information for this tag. This can be used to determine
     * the order of tag processing based on the 'dependson' attribute values.
     *
     * @return The dependency string set for this tag.
     *
     * @AIGeneratedComment.
     */
    public String getDependson()
    {
        return dependson;
    }


    /**
     * Specifies a dependency for this tag. The 'dependson' attribute can be used to
     * ensure that this tag is processed only after the specified dependencies have been
     * met.
     *
     * @param dependson A String specifying the dependencies for this tag.
     *
     * @AIGeneratedComment.
     */
    public void setDependson(String dependson)
    {
        this.dependson = dependson;
    }


    /**
     * Retrieves the language key that has been set for this tag. The language key is used
     * for localization purposes to render content in the appropriate language.
     *
     * @return The current language key set for this tag.
     *
     * @AIGeneratedComment.
     */
    public String getLanguageKey()
    {
        return languageKey;
    }


    /**
     * Sets the language key for this tag. The language key is used to determine the
     * localization context for rendering the tag content.
     *
     * @param languageKey The key that identifies the language or locale.
     *
     * @AIGeneratedComment.
     */
    public void setLanguageKey(String languageKey)
    {
        this.languageKey = languageKey;
    }


    /**
     * Sets a dynamic attribute to this tag instance. Dynamic attributes are additional
     * attributes that are not statically defined on the tag; they are typically specified
     * in the tag's body in the JSP page. This method is invoked by the JSP container to
     * pass attribute information to the tag handler.
     *
     * @param arg0 The namespace URI of the attribute, or null if the attribute has no
     *            namespace or the tag handler is not namespace-aware.
     * @param localName The local name of the attribute (without prefix).
     * @param value The value of the attribute to set.
     * @throws JspException if an error occurs while setting the attribute.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void setDynamicAttribute(String arg0, String localName, Object value) throws JspException
    {
        tagAttributes.put(localName, value);
    }
    /**
     * Retrieves the CSS class of the icon for a submit button.
     *
     * This method returns the name of the CSS class that has been set for the icon of the submit button.
     * If no CSS class has been set, this method may return null or a default value, depending on the implementation.
     * The returned value can be used to query or manipulate the button's icon style.
     *
     * @return The CSS class name of the submit button's icon.
     * @AIGeneratedComment.
     */

    public String getIconClass()
    {
        return iconClass;
    }

    /**
     * Sets the CSS class for the icon of a submit button in a web form.
     *
     * This method allows the customization of the button's icon appearance by applying a specified CSS class.
     * The iconClass parameter should be a valid CSS class that will be applied to the icon element within the button.
     *
     * @param iconClass The CSS class to apply to the submit button's icon.
     * @AIGeneratedComment.
     */

    public void setIconClass(String iconClass)
    {
        this.iconClass = iconClass;
    }


}
