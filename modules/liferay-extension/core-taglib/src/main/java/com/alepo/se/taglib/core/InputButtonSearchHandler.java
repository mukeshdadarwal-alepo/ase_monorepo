/*
 * Alepo Copyright
 */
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


/**
 * The class ButtonTagHandler extends support to create custom button tags and implements
 * dynamic tag attributes to get the result.
 */
@SuppressWarnings("serial")
public class InputButtonSearchHandler extends AlepoBodyTagSupport implements DynamicAttributes
{

    /** The dependson. */
    private String dependson;
    /** The language key. */
    private String languageKey;
    private String buttonId;
    private String buttonName;
    private String buttonClass;
    private String preJs;
    private String postJs;
    private String iconClass;
    private String modalurl;
    private String popupwidth;
    private String popupheight;
    private String popuptitle;
    private String popupId;
    private String readOnly;
    private String inputValue;
    private String name;
    private String inputClass;
    /** The tag attributes. */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    /** The _logger. */
    private static Log _logger = LogFactoryUtil.getLog(ButtonTagHandler.class);
    private boolean isReadOnly = true;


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
            RoleBasedAccess rolebasedAccess = new RoleBasedAccess(getAlepoPortletMapClass());
            HttpServletRequest request = (HttpServletRequest) pageContext.getRequest();
            String popupTitleValue = LanguageUtil.get(request.getLocale(), popuptitle);
            JspWriter out = pageContext.getOut();
            StringBuilder attributes = new StringBuilder();
            if (name == null)
            {
                name = "";
            }
            if (inputValue == null)
            {
                inputValue = "";
            }
            if (dependson == null)
            {
                dependson = "";
            }
            if (preJs == null)
            {
                preJs = "";
            }
            if (postJs == null)
            {
                postJs = "";
            }
            if (buttonId == null)
            {
                buttonId = "";
            }
            if (buttonName == null)
            {
                buttonName = "";
            }
            if (buttonClass == null)
            {
                buttonClass = "";
            }
            if (iconClass == null)
            {
                iconClass = "";
            }
            if (readOnly == null || readOnly.isEmpty())
            {
                isReadOnly = false;
            }
            if (modalurl == null)
            {
                modalurl = "";
            }
            else
            {
                modalurl = escapeJavaScript(modalurl);  // Escaping the URL for JavaScript
            }
            if (popupId == null)
            {
                popupId = "";
            }
            if (inputClass == null)
            {
                inputClass = "";
            }
            String fixedAttr = rolebasedAccess.getDisplay(dependson) + " " + rolebasedAccess.getDisabled(dependson);
            for (Entry<String, Object> tagAttribute : tagAttributes.entrySet())
            {
                if (tagAttribute.getKey().equals("name"))
                {
                    setName((String) tagAttribute.getValue());
                }
                else if (tagAttribute.getKey().equals("id"))
                {
                    setId((String) tagAttribute.getValue());
                }
                else if (tagAttribute.getKey().equals("class"))
                {
                    setInputClass((String) tagAttribute.getValue());
                }
                else
                {
                    attributes.append(" " + tagAttribute.getKey() + "='" + tagAttribute.getValue() + "'");
                }
            }
            if (isReadOnly)
            {
                out.println("<input id=" + getElementIdentifier() + " type='text' class='form-control " + getInputClass()
                        + "' readonly='readonly' name='" + getNameSpace(pageContext.getRequest()) + name + "'" + dependson + attributes.toString()
                        + " " + fixedAttr + " value='" + inputValue + "'/><button id='" + buttonId + "' name='" + buttonName
                        + "' type='button' onclick=\"javascript:" + preJs + " modalPopup('" + popupTitleValue + "','" + modalurl + "','" + popupwidth
                        + "','" + popupheight + "', '" + popupId + "');" + postJs + "\" class='btn btn-outline-primary input-search-icon "
                        + buttonClass + "'><i class='fa-solid fa-magnifying-glass " + iconClass + "'></i></button>");
            }
            else
            {
                out.println("<input id=" + getElementIdentifier() + " type='text' class='form-control " + getInputClass() + "' name='"
                        + getNameSpace(pageContext.getRequest()) + name + "'" + dependson + attributes.toString() + " " + fixedAttr + " value='"
                        + inputValue + "'/><button id='" + buttonId + "' name='" + buttonName + "' type='button' onclick=\"javascript:" + preJs
                        + " modalPopup('" + popupTitleValue + "','" + modalurl + "','" + popupwidth + "','" + popupheight + "', '" + popupId + "');"
                        + postJs + "\" class='btn btn-outline-primary input-search-icon " + buttonClass + "'><i class='fa-solid fa-magnifying-glass "
                        + iconClass + "'></i></button>");
            }
        }
        catch (Exception e)
        {
            _logger.error(e);
            _logger.debug(e);
        }
        return EVAL_PAGE;
    }


    private String escapeJavaScript(String input)
    {
        return input.replace("\\", "\\\\").replace("'", "\\'").replace("\"", "\\\"");
    }


    public Map<String, Object> getTagAttributes()
    {
        return tagAttributes;
    }


    public void setTagAttributes(Map<String, Object> tagAttributes)
    {
        this.tagAttributes = tagAttributes;
    }


    public String getDependson()
    {
        return dependson;
    }


    public void setDependson(String dependson)
    {
        this.dependson = dependson;
    }


    public String getLanguageKey()
    {
        return languageKey;
    }


    public void setLanguageKey(String languageKey)
    {
        this.languageKey = languageKey;
    }


    public String getButtonId()
    {
        return buttonId;
    }


    public void setButtonId(String buttonId)
    {
        this.buttonId = buttonId;
    }


    public String getPopupheight()
    {
        return popupheight;
    }


    public void setPopupheight(String popupheight)
    {
        this.popupheight = popupheight;
    }


    public String getPopupwidth()
    {
        return popupwidth;
    }


    public void setPopupwidth(String popupwidth)
    {
        this.popupwidth = popupwidth;
    }


    public String getPopuptitle()
    {
        return popuptitle;
    }


    public void setPopuptitle(String popuptitle)
    {
        this.popuptitle = popuptitle;
    }


    public String getPopupId()
    {
        return popupId;
    }


    public void setPopupId(String popupId)
    {
        this.popupId = popupId;
    }


    public String getButtonName()
    {
        return buttonName;
    }


    public void setButtonName(String buttonName)
    {
        this.buttonName = buttonName;
    }


    public String getInputValue()
    {
        return inputValue;
    }


    public void setInputValue(String inputValue)
    {
        this.inputValue = inputValue;
    }


    public String getReadOnly()
    {
        return readOnly;
    }


    public void setReadOnly(String readOnly)
    {
        this.readOnly = readOnly;
    }


    public String getPostJs()
    {
        return postJs;
    }


    public void setPostJs(String postJs)
    {
        this.postJs = postJs;
    }


    public String getIconClass()
    {
        return iconClass;
    }


    public void setIconClass(String iconClass)
    {
        this.iconClass = iconClass;
    }


    public String getPreJs()
    {
        return preJs;
    }


    public void setPreJs(String preJs)
    {
        this.preJs = preJs;
    }


    private String getModalurl()
    {
        return modalurl;
    }


    public void setModalurl(String modalurl)
    {
        this.modalurl = modalurl;
    }


    public String getButtonClass()
    {
        return buttonClass;
    }


    public void setButtonClass(String buttonClass)
    {
        this.buttonClass = buttonClass;
    }


    public String getName()
    {
        return name;
    }


    public void setName(String name)
    {
        this.name = name;
    }


    private void setInputClass(String inputClass)
    {
        this.inputClass = inputClass;
    }


    private String getInputClass()
    {
        return inputClass;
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
