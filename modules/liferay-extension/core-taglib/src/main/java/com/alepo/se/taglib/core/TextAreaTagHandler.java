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

import javax.servlet.ServletRequest;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.DynamicAttributes;

import org.apache.commons.lang.StringUtils;


/**
 * The class TextAreaTagHandler is used to create the text area tags.
 */
public class TextAreaTagHandler extends AlepoBodyTagSupport implements DynamicAttributes
{

    /** The tag attributes. */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    /** The _logger. */
    Log _logger = LogFactoryUtil.getLog(TextAreaTagHandler.class);


    /*
     * (non-Javadoc)
     * 
     * @see javax.servlet.jsp.tagext.BodyTagSupport#doStartTag()
     */
    public int doStartTag()
    {
        return EVAL_BODY_BUFFERED;
    }


    /*
     * (non-Javadoc)
     * 
     * @see javax.servlet.jsp.tagext.BodyTagSupport#doEndTag()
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
            if (str == null)
            {
                str = "";
            }
            RoleBasedAccess rolebasedAccess = new RoleBasedAccess(getAlepoPortletMapClass());
            JspWriter out = pageContext.getOut();
            StringBuilder attributes = new StringBuilder();
            String fixedAttr = rolebasedAccess.getDisplay(getName());
            fixedAttr = fixedAttr + rolebasedAccess.getReadonly(getName());
            String requiredClass = rolebasedAccess.getRequiredClass(getName());
            boolean requiredAppended = false;
            for (Entry<String, Object> tagAttribute : tagAttributes.entrySet())
            {
                if (tagAttribute.getKey() != null && tagAttribute.getKey().equals("class"))
                {
                    attributes.append(" " + tagAttribute.getKey() + "='" + tagAttribute.getValue() + " " + requiredClass + "'");
                    requiredAppended = true;
                }
                else if (tagAttribute.getKey().equals("id"))
                {
                    setId((String) tagAttribute.getValue());
                }
                else
                {
                    attributes.append(" " + tagAttribute.getKey() + "='" + tagAttribute.getValue() + "'");
                }
            }
            if (!StringUtils.isEmpty(requiredClass) && !requiredAppended)
            {
                out.println("<textarea class='required' id='" + getElementIdentifier() + "'  name='" + getNameSpace(pageContext.getRequest())
                        + getName() + "'" + attributes.toString() + " " + fixedAttr + ">" + str + "</textarea>");
            }
            else
            {
                out.println("<textarea id='" + getElementIdentifier() + "'  name='" + getNameSpace(pageContext.getRequest()) + getName() + "'"
                        + attributes.toString() + " " + fixedAttr + " >" + str + "</textarea>");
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
     * Returns the tag attribute.
     *
     * @return the tag attributes
     */
    public Map<String, Object> getTagAttributes()
    {
        return tagAttributes;
    }


    /**
     * Sets the tag attribute.
     *
     * @param tagAttributes the tag attributes
     */
    public void setTagAttributes(Map<String, Object> tagAttributes)
    {
        this.tagAttributes = tagAttributes;
    }


    /**
     * Returns the _logger.
     *
     * @return the _logger
     */
    public Log get_logger()
    {
        return _logger;
    }


    /**
     * Sets the _logger.
     *
     * @param logger the new _logger
     */
    public void set_logger(Log logger)
    {
        _logger = logger;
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
}