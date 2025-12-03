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
 * The PasswordTagHandler class is a custom JSP tag handler designed to render HTML
 * password input fields within JSP pages. It extends the base functionality provided by
 * AlepoInputTag and implements the DynamicAttributes interface to support additional,
 * custom attributes at runtime.
 *
 * This class provides a secure way to handle password inputs, ensuring that password data
 * is handled appropriately and facilitating integration with other components of the
 * system that manage authentication and user input.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class PasswordTagHandler extends AlepoInputTag implements DynamicAttributes
{

    private static final long serialVersionUID = 1L;
    /**
     * A collection of attributes associated with this custom JSP tag. This map holds all
     * the attributes that are set on the tag, allowing for dynamic attributes to be added
     * at runtime. It is initialized as an empty HashMap and populated through the
     * setDynamicAttribute method.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    Log _logger = LogFactoryUtil.getLog(PasswordTagHandler.class);


    /**
     * Processes the start tag for this custom JSP tag. This method is invoked by the JSP
     * page implementation to signal the start of the tag. It is responsible for emitting
     * any output to the JSP writer and for performing any actions that are required at
     * the start of the tag.
     *
     * @return An integer constant indicating how to proceed with the body content of the
     *         tag. SKIP_BODY to skip the body or EVAL_BODY_INCLUDE to evaluate the body
     *         of the tag.
     * @throws JspException if an error occurs during processing of the start tag.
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
            fixedAttr = fixedAttr + " " + rolebasedAccess.getReadonly(getName());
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
                out.println("<input type='password' id=" + getElementIdentifier() + " name='" + getName() + "' " + attributes.toString() + ""
                        + fixedAttr + " class='required' >");
            }
            else
            {
                out.println("<input type='password' id=" + getElementIdentifier() + " name='" + getName() + "' " + attributes.toString() + ""
                        + fixedAttr + " >");
            }
        }
        catch (Exception e)
        {
            _logger.error(e);
            _logger.debug(e);
        }
        return SKIP_BODY;
    }


    /**
     * Sets a dynamic attribute on the custom JSP tag. This method allows the tag class to
     * accept dynamic attributes that are not statically defined in the tag class. It is
     * typically used to support tag attributes that are determined at runtime.
     *
     * @param arg0 The namespace URI of the attribute to set, or null if the attribute has
     *            no namespace or the tag handler does not need to be namespace-aware.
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
