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
 * The RadioTagHandler class, an extension of the AlepoInputTag, handles the custom JSP
 * tag for radio button inputs. It implements the DynamicAttributes interface to allow
 * additional HTML attributes that are not explicitly declared in the tag class to be
 * passed to the tag during JSP processing.
 * 
 * This class provides the functionality to process the <radio> tag in JSP files, render
 * the appropriate HTML output, and manage dynamic attributes that are set at runtime.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class RadioTagHandler extends AlepoInputTag implements DynamicAttributes
{

    /**
     * A collection to hold the attributes of the RadioTagHandler. This map stores the
     * attributes passed to the tag handler, which are later used for rendering the radio
     * input element in the JSP page.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    Log _logger = LogFactoryUtil.getLog(RadioTagHandler.class);


    /**
     * Processes the start tag for the Radio input element. This method is invoked by the
     * JSP engine to process the custom tag's start tag, preparing the environment to
     * process the body (if present) and doEndTag.
     * 
     * @return An integer constant indicating how to proceed with the body content of the
     *         tag. SKIP_BODY is typically returned for empty tags, and EVAL_BODY_INCLUDE
     *         for tags that have body content.
     * @throws JspException If an error occurs while processing the start tag.
     *
     * @AIGeneratedComment.
     */
    @Override
    public int doStartTag() throws JspException
    {
        try
        {
            RoleBasedAccess rolebasedAccess = new RoleBasedAccess(getAlepoPortletMapClass());
            JspWriter out = pageContext.getOut();
            // Perform substr operation on string.
            StringBuilder attributes = new StringBuilder();
            rolebasedAccess.isShowable(getName());
            String fixedAttr = " ";
            String displayNone = rolebasedAccess.getDisplay(getName());
            fixedAttr = fixedAttr + " " + displayNone;
            fixedAttr = fixedAttr + " " + rolebasedAccess.getDisabled(getName());
            String clas = rolebasedAccess.getRequiredClass(getName());
            boolean requiredAppended = false;
            for (Entry<String, Object> tagAttribute : tagAttributes.entrySet())
            {
                String value = tagAttribute.getValue() + "";
                if (tagAttribute.getKey() != null && tagAttribute.getKey().equals("class"))
                {
                    value = value + " " + clas;
                    requiredAppended = true;
                    attributes.append(" " + tagAttribute.getKey() + "='" + value + "'");
                }
                else if (tagAttribute.getKey().equals("id"))
                {
                    setId((String) tagAttribute.getValue());
                }
                else
                {
                    attributes.append(" " + tagAttribute.getKey() + "='" + value + "'");
                }
            }
            if (!requiredAppended && !StringUtils.isEmpty(clas))
            {
                out.println("<input type='radio' name='" + getName() + "' " + attributes.toString() + "" + fixedAttr + " class='required' >");
            }
            else
            {
                out.println("<input type='radio' name='" + getName() + "' " + attributes.toString() + "" + fixedAttr + " >");
            }
        }
        catch (Exception e)
        {
            _logger.error(e);
        }
        return SKIP_BODY;
    }


    /**
     * Sets a dynamic attribute for the RadioTagHandler. This method allows the tag
     * handler to accept additional attributes that are not statically defined in the
     * class.
     * 
     * @param arg0 The namespace URI of the attribute to set, or null if the attribute has
     *            no namespace or the handler does not need to differentiate by namespace.
     * @param localName The local name of the attribute (without the prefix).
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