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
 * Represents a custom tag handler for processing 'check' input tags within JSP pages.
 *
 * The CheckTagHandler extends the functionality of AlepoInputTag to provide additional
 * support for handling the 'checked' attribute dynamically. It also implements the
 * DynamicAttributes interface to allow for arbitrary HTML attributes to be passed to the
 * tag at runtime.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class CheckTagHandler extends AlepoInputTag implements DynamicAttributes
{

    private static final long serialVersionUID = 1L;
    private String checked;
    /**
     * A map to hold the dynamic attributes set on the CheckTagHandler. This map stores
     * additional attributes that are not statically defined in the tag class, allowing
     * for a more flexible and dynamic JSP tag.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    Log _logger = LogFactoryUtil.getLog(CheckTagHandler.class);


    /**
     * Processes the start tag for this instance of the CheckTagHandler. This method is
     * called when the JSP engine encounters the start tag of the associated tag. It
     * controls the processing of the tag's body (if any) and can manipulate the JSP
     * output.
     *
     * @return An integer constant indicating how to proceed with the body content of the
     *         tag. SKIP_BODY to skip the body or EVAL_BODY_INCLUDE to evaluate it.
     * @throws JspException If an error occurs during processing the tag.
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
                if (tagAttribute.getKey().equals("id"))
                {
                    setId((String) tagAttribute.getValue());
                }
                else if (tagAttribute.getKey().equals("class"))
                {
                    value = value + " " + clas;
                    requiredAppended = true;
                    attributes.append(" " + tagAttribute.getKey() + "='" + value + "'");
                }
                else
                {
                    attributes.append(" " + tagAttribute.getKey() + "='" + value + "'");
                }
            }
            if (!requiredAppended && !StringUtils.isEmpty(clas))
            {
                if (getChecked().equalsIgnoreCase("true"))
                {
                    out.println("<input id='" + getElementIdentifier() + "'  type='checkbox'  " + getCheckedString()
                            + "  onChange='setHiddenFiledValue(\"" + getNameSpace(pageContext.getRequest()) + getName() + "\")'  name='"
                            + getNameSpace(pageContext.getRequest()) + getName() + "_checkBox" + "' " + attributes.toString() + "" + fixedAttr
                            + " class='required' >");
                    out.println("<input type='hidden'  value='true' name='" + getNameSpace(pageContext.getRequest()) + getName() + "' >");
                }
                else
                {
                    out.println("<input type='checkbox' id='" + getElementIdentifier() + "' onChange='setHiddenFiledValue(\""
                            + getNameSpace(pageContext.getRequest()) + getName() + "\")' name='" + getNameSpace(pageContext.getRequest()) + getName()
                            + "_checkBox" + "' " + attributes.toString() + "" + fixedAttr + " class='required' >");
                    out.println("<input type='hidden'   name='" + getNameSpace(pageContext.getRequest()) + getName() + "' >");
                }
            }
            else
            {
                if (getChecked().equalsIgnoreCase("true"))
                {
                    out.println("<input type='checkbox'  id='" + getElementIdentifier() + "'   " + getCheckedString()
                            + "  onChange='setHiddenFiledValue(\"" + getNameSpace(pageContext.getRequest()) + getName() + "\")' name='"
                            + getNameSpace(pageContext.getRequest()) + getName() + "_checkBox" + "' " + attributes.toString() + "" + fixedAttr
                            + " >");
                    out.println("<input type='hidden'  value='true' name='" + getNameSpace(pageContext.getRequest()) + getName() + "' >");
                }
                else
                {
                    out.println(
                            "<input type='checkbox'  " + getCheckedString() + " id='" + getElementIdentifier() + "'  onChange='setHiddenFiledValue(\""
                                    + getNameSpace(pageContext.getRequest()) + getName() + "\")' " + "name='" + getNameSpace(pageContext.getRequest())
                                    + getName() + "_checkBox" + "' " + attributes.toString() + "" + fixedAttr + " >");
                    out.println("<input type='hidden'   name='" + getNameSpace(pageContext.getRequest()) + getName() + "' >");
                }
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
     * Returns the current state of the 'checked' attribute of the CheckTagHandler. This
     * method can be used to retrieve the value set by setChecked(String checked) or to
     * determine the initial state of the tag.
     *
     * @return The string representing the checked state of the tag.
     *
     * @AIGeneratedComment.
     */
    public String getChecked()
    {
        return checked;
    }


    /**
     * Sets the 'checked' attribute of the CheckTagHandler. This method allows the
     * developer to programmatically control whether the tag should be rendered as checked
     * or not, typically based on some business logic or condition.
     *
     * @param checked The string value representing the checked state; usually 'checked'
     *            or 'true' to indicate a checked state.
     *
     * @AIGeneratedComment.
     */
    public void setChecked(String checked)
    {
        this.checked = checked;
    }


    /**
     * Sets a dynamic attribute to the tag, allowing additional HTML attributes to be set
     * on the tag. This method is part of the DynamicAttributes interface and allows for a
     * flexible tag structure.
     *
     * @param arg0 The namespace URI of the attribute, which is ignored as it's not
     *            relevant for HTML attributes.
     * @param localName The local name of the attribute (i.e., without namespace prefix).
     * @param value The value to be assigned to the attribute.
     * @throws JspException If an error occurs while setting the dynamic attribute.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void setDynamicAttribute(String arg0, String localName, Object value) throws JspException
    {
        tagAttributes.put(localName, value);
    }


    /**
     * Retrieves a string indicating the checked state of the tag. This method is used
     * internally to determine the value that should be output for the 'checked' attribute
     * of an input tag when the tag is rendered.
     *
     * @return A string that is either 'checked' if the CheckTagHandler's state is marked
     *         as checked, or an empty string if it is not checked.
     *
     * @AIGeneratedComment.
     */
    private String getCheckedString()
    {
        if (getChecked().equalsIgnoreCase("true"))
        {
            return "checked=\'checked\'";
        }
        else
        {
            return "";
        }
    }
}