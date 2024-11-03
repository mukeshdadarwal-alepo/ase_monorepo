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
 * The InputButtonSearchHandler class, a subclass of AlepoBodyTagSupport, is designed to
 * handle the rendering and behavior of an input button within a web application, with
 * support for dynamic attributes.
 *
 * This class provides a mechanism for processing search requests triggered by an input
 * button. It extends the functionality of the AlepoBodyTagSupport class to allow for the
 * handling of dynamic attributes. These attributes can be used to enhance the input
 * button with additional HTML attributes at runtime, offering flexibility in presentation
 * and functionality. The implementation of the DynamicAttributes interface allows the
 * class to programmatically manage these attributes.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@SuppressWarnings("serial")
public class InputButtonSearchHandler extends AlepoBodyTagSupport implements DynamicAttributes
{

    private String dependson;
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
    /**
     * A map to hold tag attributes and their corresponding values for the input button
     * search functionality. This private member variable is used to store dynamic
     * attributes that can be added to the input button in a dynamic fashion, facilitating
     * the addition of HTML attributes such as 'class', 'style', 'data-*' etc.
     *
     * @AIGeneratedComment.
     */
    private Map<String, Object> tagAttributes = new HashMap<String, Object>();
    private static Log _logger = LogFactoryUtil.getLog(ButtonTagHandler.class);
    private boolean isReadOnly = true;


    /**
     * Initiates the processing of the tag at the start of its scope.
     *
     * This method is called when the start tag is encountered in the JSP file. It
     * performs initial processing like setting up the necessary environment or state for
     * the tag.
     *
     * @return An integer constant indicating how to proceed with the JSP processing
     *         lifecycle.
     *
     * @AIGeneratedComment.
     */
    public int doStartTag()
    {
        return EVAL_BODY_BUFFERED;
    }


    /**
     * Completes the processing of the tag at the end of its scope.
     *
     * This method is called when the end tag is encountered in the JSP file. It performs
     * any necessary finalization such as releasing resources or forwarding to another
     * page.
     *
     * @return An integer constant indicating the next step in the JSP processing
     *         lifecycle.
     *
     * @AIGeneratedComment.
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
                out.println("<div class=\"search-input-container\"><input id=" + getElementIdentifier() + " type='text' class='form-control " + getInputClass()
                        + "' readonly='readonly' name='" + getNameSpace(pageContext.getRequest()) + name + "'" + dependson + attributes.toString()
                        + " " + fixedAttr + " value='" + inputValue + "'/><button id='" + buttonId + "' name='" + buttonName
                        + "' type='button' onclick=\"javascript:" + preJs + " modalPopup('" + popupTitleValue + "','" + modalurl + "','" + popupwidth
                        + "','" + popupheight + "', '" + popupId + "');" + postJs + "\" class='search-icon-button "
                        + buttonClass + "'><i class='fa-solid fa-magnifying-glass gray-icon " + iconClass + "'></i></button></div>");
            }
            else
            {
                out.println("<div class=\"search-input-container\"><input id=" + getElementIdentifier() + " type='text' class='form-control " + getInputClass() + "' name='"
                        + getNameSpace(pageContext.getRequest()) + name + "'" + dependson + attributes.toString() + " " + fixedAttr + " value='"
                        + inputValue + "'/><button id='" + buttonId + "' name='" + buttonName + "' type='button' onclick=\"javascript:" + preJs
                        + " modalPopup('" + popupTitleValue + "','" + modalurl + "','" + popupwidth + "','" + popupheight + "', '" + popupId + "');"
                        + postJs + "\" class='search-icon-button " + buttonClass + "'><i class='fa-solid fa-magnifying-glass gray-icon "
                        + iconClass + "'></i></button></div>");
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
     * Escapes JavaScript code within a string to prevent execution.
     *
     * This method is used for security purposes to sanitize input strings that will be
     * inserted into HTML or JavaScript code. It helps prevent cross-site scripting (XSS)
     * attacks by escaping special characters.
     *
     * @param input The string containing JavaScript code to be escaped.
     * @return The escaped string with JavaScript code made safe for insertion into
     *         HTML/JavaScript.
     *
     * @AIGeneratedComment.
     */
    private String escapeJavaScript(String input)
    {
        return input.replace("\\", "\\\\").replace("'", "\\'").replace("\"", "\\\"");
    }


    /**
     * Retrieves the attributes associated with the UI tag.
     *
     * This method returns a map containing the attributes of a UI tag. The attributes can
     * be used for rendering the tag with specific properties or behaviors.
     *
     * @return The map of attributes where the key is the attribute name and the value is
     *         the attribute value.
     *
     * @AIGeneratedComment.
     */
    public Map<String, Object> getTagAttributes()
    {
        return tagAttributes;
    }


    /**
     * Assigns a map of attributes to the UI tag.
     *
     * This method is used to set a collection of attributes that will be applied to a UI
     * tag. The attributes are provided as a map where the key is the attribute name and
     * the value is the attribute value.
     *
     * @param tagAttributes The map of attributes to set for the UI tag.
     *
     * @AIGeneratedComment.
     */
    public void setTagAttributes(Map<String, Object> tagAttributes)
    {
        this.tagAttributes = tagAttributes;
    }


    /**
     * Retrieves the dependency information of the UI element.
     *
     * This method returns a string that represents the IDs of other UI elements that the
     * current element depends on. It is used to understand the interdependencies between
     * UI components.
     *
     * @return A string containing the IDs of dependent elements.
     *
     * @AIGeneratedComment.
     */
    public String getDependson()
    {
        return dependson;
    }


    /**
     * Sets the dependency information for the UI element.
     *
     * This method is used to define which other UI elements the current element depends
     * on. The dependency is typically defined as a string that references other elements'
     * IDs.
     *
     * @param dependson A string representing the IDs of elements that this element
     *            depends on.
     *
     * @AIGeneratedComment.
     */
    public void setDependson(String dependson)
    {
        this.dependson = dependson;
    }


    /**
     * Retrieves the current language key used for internationalization.
     *
     * This method returns the language key that has been set for localizing UI text. It
     * is used to fetch the current localization settings for the UI components.
     *
     * @return The string representing the current language key.
     *
     * @AIGeneratedComment.
     */
    public String getLanguageKey()
    {
        return languageKey;
    }


    /**
     * Sets the language key for internationalization.
     *
     * This method is used to assign a specific language key that will be used to localize
     * the UI text. The language key is typically a string that corresponds to a set of
     * translations.
     *
     * @param languageKey The key representing the language and regional settings.
     *
     * @AIGeneratedComment.
     */
    public void setLanguageKey(String languageKey)
    {
        this.languageKey = languageKey;
    }


    /**
     * Retrieves the identifier of the button.
     *
     * This method returns the unique ID associated with a button element in the UI. It is
     * used for identifying the button for event handling and other interactions.
     *
     * @return The string representing the button's ID.
     *
     * @AIGeneratedComment.
     */
    public String getButtonId()
    {
        return buttonId;
    }


    /**
     * Sets the identifier for the button.
     *
     * This method assigns a unique ID to the button which can be used to reference or
     * manipulate the button instance.
     *
     * @param buttonId The unique identifier for the button.
     *
     * @AIGeneratedComment.
     */
    public void setButtonId(String buttonId)
    {
        this.buttonId = buttonId;
    }


    /**
     * Retrieves the height of the popup.
     *
     * This method returns the height that has been set for the popup window, which
     * determines how much vertical space the popup will occupy on the screen.
     *
     * @return The height of the popup or a default value if the height has not been set.
     *
     * @AIGeneratedComment.
     */
    public String getPopupheight()
    {
        return popupheight;
    }


    /**
     * Sets the height for the popup.
     *
     * This method specifies the height of the popup window, which can be used to control
     * its size on the UI.
     *
     * @param popupheight The height to be set for the popup, typically in pixels or
     *            percentage.
     *
     * @AIGeneratedComment.
     */
    public void setPopupheight(String popupheight)
    {
        this.popupheight = popupheight;
    }


    /**
     * Retrieves the width of the popup.
     *
     * This method returns the width that has been set for the popup window, which
     * determines how much horizontal space the popup will occupy on the screen.
     *
     * @return The width of the popup or a default value if the width has not been set.
     *
     * @AIGeneratedComment.
     */
    public String getPopupwidth()
    {
        return popupwidth;
    }


    /**
     * Sets the width for the popup.
     *
     * This method specifies the width of the popup window, which can be used to control
     * its size on the UI.
     *
     * @param popupwidth The width to be set for the popup, typically in pixels or
     *            percentage.
     *
     * @AIGeneratedComment.
     */
    public void setPopupwidth(String popupwidth)
    {
        this.popupwidth = popupwidth;
    }


    /**
     * Retrieves the title of the popup.
     *
     * This method returns the title text of the popup which is displayed on the top
     * section of the popup window.
     *
     * @return The title of the popup or an empty string if the title has not been set.
     *
     * @AIGeneratedComment.
     */
    public String getPopuptitle()
    {
        return popuptitle;
    }


    /**
     * Sets the title for the popup.
     *
     * This method defines the title that will be displayed on the top section of the
     * popup window.
     *
     * @param popuptitle The title to be set for the popup.
     *
     * @AIGeneratedComment.
     */
    public void setPopuptitle(String popuptitle)
    {
        this.popuptitle = popuptitle;
    }


    /**
     * Retrieves the identifier of the popup.
     *
     * This method returns the unique ID associated with the popup, which can be used to
     * identify the popup in the system.
     *
     * @return The identifier of the popup or an empty string if the ID has not been set.
     *
     * @AIGeneratedComment.
     */
    public String getPopupId()
    {
        return popupId;
    }


    /**
     * Sets the identifier for the popup.
     *
     * This method assigns a unique ID to the popup which can be used to reference or
     * manipulate the popup instance.
     *
     * @param popupId The unique identifier for the popup.
     *
     * @AIGeneratedComment.
     */
    public void setPopupId(String popupId)
    {
        this.popupId = popupId;
    }


    /**
     * Retrieves the name of the button.
     *
     * This method returns the text label associated with the button that can be displayed
     * on the UI.
     *
     * @return The name of the button or an empty string if the name has not been set.
     *
     * @AIGeneratedComment.
     */
    public String getButtonName()
    {
        return buttonName;
    }


    /**
     * Sets the name attribute of a button element in the UI. This method is used to
     * specify the name of a button, which can be used to identify it in client-side
     * scripts or server-side processing.
     *
     * @param buttonName The name to set for the button element as a String.
     *
     * @AIGeneratedComment.
     */
    public void setButtonName(String buttonName)
    {
        this.buttonName = buttonName;
    }


    /**
     * Retrieves the value of an input element in the UI. This method is used to get the
     * current value of an input field, such as a text box.
     *
     * @return The value of the input element as a String, or null if no value is set.
     *
     * @AIGeneratedComment.
     */
    public String getInputValue()
    {
        return inputValue;
    }


    /**
     * Sets the value of an input element in the UI. This method is used to
     * programmatically change the value of an input field, such as a text box.
     *
     * @param inputValue The value to set for the input element as a String.
     *
     * @AIGeneratedComment.
     */
    public void setInputValue(String inputValue)
    {
        this.inputValue = inputValue;
    }


    /**
     * Retrieves the read-only state of a UI element. This method is used to determine if
     * the element is currently set to be modifiable by the user.
     *
     * @return The read-only state as a String, usually 'true' or 'false'.
     *
     * @AIGeneratedComment.
     */
    public String getReadOnly()
    {
        return readOnly;
    }


    /**
     * Sets the read-only state of a UI element. This method is used to control whether
     * the user can modify the value of a UI element.
     *
     * @param readOnly The read-only state as a String ('true' or 'false').
     *
     * @AIGeneratedComment.
     */
    public void setReadOnly(String readOnly)
    {
        this.readOnly = readOnly;
    }


    /**
     * Retrieves the JavaScript code to be executed after a specific event. This method is
     * used to get the client-side scripts that are run after an event has occurred.
     *
     * @return The JavaScript code as a String to be executed post-event, or null if not
     *         set.
     *
     * @AIGeneratedComment.
     */
    public String getPostJs()
    {
        return postJs;
    }


    /**
     * Sets the JavaScript code to be executed after a specific event. This method is
     * typically used to set client-side scripts for tasks like cleanup or additional
     * validation after an event.
     *
     * @param postJs The JavaScript code as a String to be executed post-event.
     *
     * @AIGeneratedComment.
     */
    public void setPostJs(String postJs)
    {
        this.postJs = postJs;
    }


    /**
     * Retrieves the CSS class of the icon associated with a UI element. This method is
     * used to obtain the class name that can be used to style the icon.
     *
     * @return The CSS class name for the icon, or null if no class is set.
     *
     * @AIGeneratedComment.
     */
    public String getIconClass()
    {
        return iconClass;
    }


    /**
     * Sets the CSS class for an icon associated with a UI element. This method is used to
     * dynamically change the icon displayed on a user interface.
     *
     * @param iconClass The CSS class representing the icon to be set.
     *
     * @AIGeneratedComment.
     */
    public void setIconClass(String iconClass)
    {
        this.iconClass = iconClass;
    }


    /**
     * Retrieves the JavaScript code to be executed before a specific event. This method
     * is typically used to get client-side validation or initialization scripts.
     *
     * @return The JavaScript code as a String to be executed pre-event, or null if not
     *         set.
     *
     * @AIGeneratedComment.
     */
    public String getPreJs()
    {
        return preJs;
    }


    /**
     * Sets the JavaScript code to be executed before the modal dialog opens. This method
     * allows the injection of custom JavaScript code that will run prior to the display
     * of the modal dialog triggered by this tag.
     *
     * @param preJs The JavaScript code to execute before the modal dialog opens.
     *
     * @AIGeneratedComment.
     */
    public void setPreJs(String preJs)
    {
        this.preJs = preJs;
    }


    /**
     * Retrieves the URL configured for the modal dialog. This method is used internally
     * to obtain the URL that has been set to load content into the modal dialog
     * associated with this tag.
     *
     * @return The URL assigned for the modal dialog content.
     *
     * @AIGeneratedComment.
     */
    private String getModalurl()
    {
        return modalurl;
    }


    /**
     * Sets the URL for the modal dialog. This method configures the URL that will be used
     * to load content into the modal dialog when it is triggered by this tag.
     *
     * @param modalurl The URL to set for loading content into the modal dialog.
     *
     * @AIGeneratedComment.
     */
    public void setModalurl(String modalurl)
    {
        this.modalurl = modalurl;
    }


    /**
     * Retrieves the CSS class name for the button element. This method is used to get the
     * class name that has been set for the button element rendered by this tag, which
     * determines its styling.
     *
     * @return The CSS class name assigned to the button element.
     *
     * @AIGeneratedComment.
     */
    public String getButtonClass()
    {
        return buttonClass;
    }


    /**
     * Sets the CSS class name for the button element. This method allows setting the
     * class name that will be applied to the button element rendered by this tag,
     * affecting its appearance and styling.
     *
     * @param buttonClass The CSS class name to set for the button element.
     *
     * @AIGeneratedComment.
     */
    public void setButtonClass(String buttonClass)
    {
        this.buttonClass = buttonClass;
    }


    /**
     * Retrieves the name attribute of the HTML element. This method is used to obtain the
     * name that has been set for the HTML element rendered by this tag, which is used as
     * a key for form data submission.
     *
     * @return The name assigned to the HTML element.
     *
     * @AIGeneratedComment.
     */
    public String getName()
    {
        return name;
    }


    /**
     * Sets the name attribute for the HTML element. This method allows setting the name
     * that will be used for the HTML element rendered by this tag, which is important for
     * form submission and request parameter retrieval.
     *
     * @param name The name to assign to the HTML element.
     *
     * @AIGeneratedComment.
     */
    public void setName(String name)
    {
        this.name = name;
    }


    /**
     * Sets the CSS class name for the input element. This method is used internally to
     * define the class name that will be applied to the input element rendered by this
     * tag.
     *
     * @param inputClass The CSS class name to set for the input element.
     *
     * @AIGeneratedComment.
     */
    private void setInputClass(String inputClass)
    {
        this.inputClass = inputClass;
    }


    /**
     * Retrieves the CSS class name for the input element. This method is used internally
     * to get the class name that will be applied to the input element rendered by this
     * tag.
     *
     * @return A string representing the CSS class for the input element.
     *
     * @AIGeneratedComment.
     */
    private String getInputClass()
    {
        return inputClass;
    }


    /**
     * Sets a dynamic attribute in the JSP tag component. This method allows custom
     * attributes that are not predefined in the tag class to be set.
     *
     * @param arg0 The namespace URI of the attribute to set, or null if it belongs to no
     *            namespace.
     * @param localName The local name of the attribute (without prefix).
     * @param value The value to assign to the attribute.
     * @throws JspException if an error occurs while attempting to set the attribute.
     *
     * @AIGeneratedComment.
     */
    @Override
    public void setDynamicAttribute(String arg0, String localName, Object value) throws JspException
    {
        tagAttributes.put(localName, value);
    }
}
