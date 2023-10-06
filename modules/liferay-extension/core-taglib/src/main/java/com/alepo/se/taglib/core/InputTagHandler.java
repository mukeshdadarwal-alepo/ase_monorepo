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
 * The class InputTagHandler extends support to create the custom input tags.
 */
public class InputTagHandler extends AlepoInputTag implements DynamicAttributes
{

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    /** The tag attributes. */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    /** The _logger. */
    Log _logger = LogFactoryUtil.getLog(InputTagHandler.class);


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
            String attributes = "";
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
                    attributes = attributes + " " + tagAttribute.getKey() + "='" + value + "'";
                    requiredAppended = true;
                }
                else if (tagAttribute.getKey().equals("id"))
                {
                    setId((String) tagAttribute.getValue());
                }
                else
                {
                    attributes = attributes + " " + tagAttribute.getKey() + "='" + value + "'";
                    if (attributes.contains("value='null'"))
                    {
                        attributes = attributes.replace("value='null'", "value=''");
                    }
                }
            }
            if (!requiredAppended && !StringUtils.isEmpty(clas))
            {
                out.println("<input type='text'  id='" + getElementIdentifier() + "' name='" + getNameSpace(pageContext.getRequest()) + getName()
                        + "' " + attributes + "" + fixedAttr + " class='required' >");
            }
            else
            {
                out.println("<input type='text' id='" + getElementIdentifier() + "' name='" + getNameSpace(pageContext.getRequest()) + getName()
                        + "' " + attributes + "" + fixedAttr + " >");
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