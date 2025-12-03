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
 * The InputTagHandler class extends the functionality of AlepoInputTag to handle dynamic
 * attributes.
 *
 * This class is designed to handle input tags within JSP pages that require custom
 * behavior. It implements the DynamicAttributes interface, allowing the tag to accept
 * additional attributes at runtime. The class provides mechanisms to manage these
 * attributes and integrate them with the standard input tag processing.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public class InputTagHandler extends AlepoInputTag implements DynamicAttributes
{

    private static final long serialVersionUID = 1L;
    /**
     * A map to store the attributes of the custom JSP tag. This map holds the dynamic
     * attributes set by the user on the custom tag, which are not predetermined in the
     * TLD. It allows the tag to handle any additional attributes provided at runtime.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    Log _logger = LogFactoryUtil.getLog(InputTagHandler.class);


    /**
     * Processes the start tag for this instance of the custom JSP tag. The method is
     * invoked by the JSP page's servlet to perform the tag's main processing logic. It
     * may involve setting up required resources or state before the tag's body is
     * processed.
     *
     * @return An integer constant indicating how to proceed with the JSP processing. It
     *         can be Tag.SKIP_BODY to skip the tag's body or Tag.EVAL_BODY_INCLUDE to
     *         process the tag's body.
     * @throws JspException If an error occurs during the start tag processing.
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


    /**
     * Sets a dynamic attribute defined by the user in the custom JSP tag. This method
     * allows the tag to accept any attribute by storing it in a map, typically used for
     * rendering HTML tag attributes.
     *
     * @param arg0 The namespace URI for the dynamic attribute, which can be null if the
     *            attribute has no namespace.
     * @param localName The local name of the dynamic attribute (without prefix or URI).
     * @param value The value of the dynamic attribute to be set on the tag.
     * @throws JspException If an error occurs while setting the dynamic attribute.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void setDynamicAttribute(String arg0, String localName, Object value) throws JspException
    {
        tagAttributes.put(localName, value);
    }
}