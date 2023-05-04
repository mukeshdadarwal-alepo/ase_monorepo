/*
 * Alepo Copyright
 */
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
 * The class CheckTagHandler extends Alepo input tag to check the tags and implements
 * dynamic tag attributes to get the value.
 */
public class CheckTagHandler extends AlepoInputTag implements DynamicAttributes
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    /** The checked. */
    private String checked;
    /** The tag attributes. */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    /** The _logger. */
    Log _logger = LogFactoryUtil.getLog(CheckTagHandler.class);


    /*
     * (non-Javadoc)
     * 
     * @see javax.servlet.jsp.tagext.TagSupport#doStartTag()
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
     * Returns the checked.
     *
     * @return the checked
     */
    public String getChecked()
    {
        return checked;
    }


    /**
     * Sets the checked.
     *
     * @param checked the new checked
     */
    public void setChecked(String checked)
    {
        this.checked = checked;
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * javax.servlet.jsp.tagext.DynamicAttributes#setDynamicAttribute(java.lang.String,
     * java.lang.String, java.lang.Object)
     */
    @Override
    public void setDynamicAttribute(String arg0, String localName, Object value) throws JspException
    {
        tagAttributes.put(localName, value);
    }


    /**
     * Returns the checked string.
     *
     * @return the checked string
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