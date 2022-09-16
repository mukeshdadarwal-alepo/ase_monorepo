/*
 * Alepo Copyright
 */
package com.alepo.se.taglib.core;

import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.taglib.util.RoleBasedAccess;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.DynamicAttributes;

import org.apache.commons.lang.StringUtils;


/**
 * The class SpanTagHandler is used to create the span tags.
 */
public class SpanTagHandler extends AlepoBodyTagSupport implements DynamicAttributes
{

    /** The dependson. */
    private String dependson;
    /** The tag attributes. */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    /** The _logger. */
    Log _logger = LogFactoryUtil.getLog(SpanTagHandler.class);


    /*
     * (non-Javadoc)
     * 
     * @see javax.servlet.jsp.tagext.BodyTagSupport#doInitBody()
     */
    @Override
    public void doInitBody() throws JspException
    {
        super.doInitBody();
    }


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
            String str = bodyContent.getString();
            RoleBasedAccess rolebasedAccess = new RoleBasedAccess(getAlepoPortletMapClass());
            JspWriter out = pageContext.getOut();
            StringBuilder attributes = new StringBuilder();
            String fixedAttr = rolebasedAccess.getDisplay(dependson);
            for (Entry<String, Object> tagAttribute : tagAttributes.entrySet())
            {
                if (tagAttribute.getKey().equals("currencyFormat") && tagAttribute.getValue().equals("true"))
                {
                    str = currencyFormatter(str);
                }
                attributes.append(" " + tagAttribute.getKey() + "='" + tagAttribute.getValue() + "'");
            }
            if (!StringUtils.isEmpty(str))
            {
                out.println("<span " + attributes.toString() + " " + fixedAttr + " > " + str + "</span>");
            }
            else
            {
                out.println("<span " + attributes.toString() + " " + fixedAttr + " > " + "" + "</span>");
            }
        }
        catch (Exception e)
        {
            _logger.debug(e.getMessage());
            System.out.println(e);
        }
        return EVAL_PAGE;
    }


    private String currencyFormatter(String tagContent)
    {
        String decimalPlaces = StringPool.BLANK;
        try
        {
            decimalPlaces = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "currencyFormat");
        }
        catch (SystemException e)
        {
            _logger.debug(e.getMessage());
        }
        NumberFormat nFormatter = new DecimalFormat(decimalPlaces);
        return nFormatter.format(Double.parseDouble(tagContent.trim()));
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
     * @see javax.servlet.jsp.tagext.DynamicAttributes#setDynamicAttribute(java.lang.
     * String, java.lang.String, java.lang.Object)
     */
    @Override
    public void setDynamicAttribute(String arg0, String localName, Object value) throws JspException
    {
        tagAttributes.put(localName, value);
    }
}