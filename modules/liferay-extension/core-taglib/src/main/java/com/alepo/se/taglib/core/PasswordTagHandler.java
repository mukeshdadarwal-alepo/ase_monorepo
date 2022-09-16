/*
 * Alepo Copyright
 */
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
 * The class PasswordTagHandler is used to create the password tags.
 */
public class PasswordTagHandler extends AlepoInputTag implements DynamicAttributes
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    /** The tag attributes. */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    /** The _logger. */
    Log _logger = LogFactoryUtil.getLog(PasswordTagHandler.class);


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


    /*
     * (non-Javadoc)
     * 
     * @see javax.servlet.jsp.tagext.DynamicAttributes#setDynamicAttribute(java.lang.
     * String, java.lang.String, java.lang.Object)
     */
    @Override
    public void setDynamicAttribute(String arg0, String localName, Object value) throws JspException
    {
        tagAttributes.put(localName, value);
    }
}
