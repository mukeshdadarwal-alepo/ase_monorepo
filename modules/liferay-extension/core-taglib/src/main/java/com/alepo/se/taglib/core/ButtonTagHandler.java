/*
 * Alepo Copyright
 */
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
 * The class ButtonTagHandler extends support to create custom button tags and implements
 * dynamic tag attributes to get the result.
 */
@SuppressWarnings("serial")
public class ButtonTagHandler extends AlepoBodyTagSupport implements DynamicAttributes
{

    /** The dependson. */
    private String dependson;
    /** The language key. */
    private String languageKey;
    /** The tag attributes. */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    /** The _logger. */
    private static Log _logger = LogFactoryUtil.getLog(ButtonTagHandler.class);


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
                out.println("<input type='button' id=" + getElementIdentifier() + " name='" + dependson + "'" + attributes.toString() + " "
                        + fixedAttr + " value='" + value + "'  /> ");
            }
            else
            {
                out.println("<input type='button' id=" + getElementIdentifier() + " name='" + dependson + "'" + attributes.toString() + " "
                        + fixedAttr + " value='" + value + "' /> ");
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
     * Returns the tag attributes.
     *
     * @return the tag attributes
     */
    public Map<String, Object> getTagAttributes()
    {
        return tagAttributes;
    }


    /**
     * Sets the tag attributes.
     *
     * @param tagAttributes the tag attributes
     */
    public void setTagAttributes(Map<String, Object> tagAttributes)
    {
        this.tagAttributes = tagAttributes;
    }


    /**
     * Returns the dependency.
     *
     * @return the dependson
     */
    public String getDependson()
    {
        return dependson;
    }


    /**
     * Sets the dependency.
     *
     * @param dependson the new dependson
     */
    public void setDependson(String dependson)
    {
        this.dependson = dependson;
    }


    /**
     * Returns the language key.
     *
     * @return the language key
     */
    public String getLanguageKey()
    {
        return languageKey;
    }


    /**
     * Sets the language key.
     *
     * @param languageKey the new language key
     */
    public void setLanguageKey(String languageKey)
    {
        this.languageKey = languageKey;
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
