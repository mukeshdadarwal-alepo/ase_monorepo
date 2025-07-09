package com.alepo.se.taglib.customfields;

import com.alepo.se.administrator.model.CustomFieldsEntity;
import com.alepo.se.administrator.service.CustomFieldsEntityLocalServiceUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK;
import com.alepo.se.administrator.utils.CommonUtils;
import com.alepo.se.taglib.util.FetchRoles;
import com.alepo.se.taglib.util.PortletMapClass;
import com.alepo.se.taglib.util.RoleBasedAccess;
import com.alepo.se.taglib.util.TagInf;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.SqlQueriesUtil;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.util.PortalUtil;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;

import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.TagSupport;

import org.apache.commons.lang.StringUtils;


/**
 * The CustomFieldsTaglib class is a custom JSP tag library for handling the display and
 * manipulation of custom fields within a JSP page.
 *
 * It extends the TagSupport class and implements the TagInf interface to provide a
 * framework for integrating custom field functionality into JSPs. This class allows for
 * the dynamic rendering of custom fields based on the entity and record information
 * provided, and supports role-based access control.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
@SuppressWarnings("serial")
public class CustomFieldsTaglib extends TagSupport implements TagInf
{

    private String entity;
    private String recordId;
    private Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Sets the name of the entity associated with this tag. The entity name specifies the
     * type of records that the custom fields are related to and is used in rendering the
     * tag content.
     *
     * @param entity The name of the entity to associate with this tag.
     *
     * @AIGeneratedComment.
     */
    public void setEntity(String entity)
    {
        this.entity = entity;
    }


    /**
     * Gets the name of the entity associated with this tag. The entity name is used to
     * identify the type of records that the custom fields belong to.
     *
     * @return The name of the entity associated with this tag.
     *
     * @AIGeneratedComment.
     */
    public String getEntity()
    {
        return entity;
    }


    /**
     * Retrieves the record ID associated with this tag. The record ID is used within the
     * tag to reference the specific database record for custom fields.
     *
     * @return The record ID associated with this tag instance.
     *
     * @AIGeneratedComment.
     */
    public String getRecordId()
    {
        return recordId;
    }


    /**
     * Sets the record ID associated with this tag. The record ID is used to identify the
     * specific database record that the custom fields are associated with when rendering
     * the tag.
     *
     * @param recordId The unique identifier of the database record.
     *
     * @AIGeneratedComment.
     */
    public void setRecordId(String recordId)
    {
        this.recordId = recordId;
    }


    @SuppressWarnings({"unchecked", "rawtypes"})
    /**
     * Begins processing of the tag. This method is called at the start of the tag and is
     * responsible for outputting the tag's content or skipping the body content of the
     * tag.
     *
     * @return An integer indicating whether to evaluate the body content of the tag or to
     *         skip it.
     * @throws JspException If an error occurred while processing the start tag.
     *
     * @AIGeneratedComment.
     */
    @Override
    public int doStartTag() throws JspException
    {
        try
        {
            Long companyId = CompanyThreadLocal.getCompanyId();
            logger.debug("Entity to get fields =" + entity + ", record id =" + recordId);
            Locale locale = CommonUtils.getUserLocale();
            String showMore = LanguageUtil.get(locale, "SHOW_MORE");
            String showLess = LanguageUtil.get(locale, "SHOW_LESS");
            String modelClassName = findModelClassesByName(entity);
            String entityName = Class.forName(modelClassName).getSimpleName();
            Class entityUtilClass = Class
                    .forName(AjaxHelper.getServicePackage(Class.forName(modelClassName).getPackage().getName()) + entityName + "LocalServiceUtil");
            Method getMethod = null;
            Class returnType = UIHelper.getMethod(Class.forName(modelClassName), "primaryKey").getReturnType();
            getMethod = entityUtilClass.getMethod("create" + entityName, returnType);
            Object record = getMethod.invoke(null, AjaxHelper.getValueByType(returnType, recordId));
            getMethod = entityUtilClass.getMethod("get" + entityName, returnType);
            try
            {
                record = getMethod.invoke(null, AjaxHelper.getValueByType(returnType, recordId));
            }
            catch (Exception e)
            {
            }
            String query = SqlQueriesUtil.getInstance().getQuery("CUSTOM_FIELDS.ENTITY.SELECT_ENABLED_FIELDS");
            query = query.replace("${ENTITY_NAME}", "'" + entityName + "'");
            List<Object> items = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null);
            if (items.size() > 0)
            {
                HttpServletRequest request = (HttpServletRequest) pageContext.getRequest();
                User user = PortalUtil.getUser(request);
                PortletMapClass portletMapClass = FetchRoles.getPortletMapClass(getPortletId(request), request, user);
                RoleBasedAccess roleBasedAccess = new RoleBasedAccess(portletMapClass);
                JspWriter out = pageContext.getOut();
                out.println("<div class=\"row px-4\">");
                out.println("<div class=\"col-sm-6 pb-2\">");
                int i = 1;
                for (Object fieldObj : items)
                {
                    CustomFieldsEntity entity = CustomFieldsEntityLocalServiceUtil
                            .getCustomFieldsEntity(new CustomFieldsEntityPK(companyId, entityName, String.valueOf(fieldObj)));
                    out.println(getCustomElement(entity, String.valueOf(UIHelper.invokeMethod(record, entity.getFieldName())),
                            pageContext.getRequest(), roleBasedAccess));
                    double value = items.size() - 10;
                    Double itemOperation = (Math.ceil(value) / 2) + 10;
                    if ((i == 5) || (i > 11 && i == itemOperation.intValue()))
                    {
                        out.println("</div><div class=\"col-sm-6 pb-2\">");
                    }
                    i++;
                    if (i == 11)
                    {
                        out.println("</div></div>");
                        out.println("<div id=\"showMoreDiv" + entityName
                                + "\" style=\"margin:5px 20px;\"> <a href=\"#\" id=\"showMoreLink\" onClick=\"showMoreRows" + entityName
                                + "();return false;\" >" + showMore + "</a></div>");
                        out.println("<div class=\"row px-4\"  id=\"showMoreTable" + entityName + "\" style=\"display:none\">");
                        out.println("<div class=\"col-sm-6 pb-2 taglib-search-iterator\">");
                    }
                }
                out.println("</div></div>");
                out.println(
                        "<div id=\"showLessDiv" + entityName + "\" style=\"display:none\"> <a href=\"#\" id=\"showLessLink\" onClick=\"showLessRows"
                                + entityName + "();return false;\" >" + showLess + "</a></div>");
                out.println("<script type=\"text/javascript\">" + "function showMoreRows" + entityName + "(){" + "$('#showMoreTable" + entityName
                        + "').removeAttr('style');" + "$('#showMoreDiv" + entityName + "').attr('style','display:none');" + "$('#showLessDiv"
                        + entityName + "').removeAttr('style');" + "$('#showLessDiv" + entityName + "').css('margin','5px 20px');return false;" + "}"
                        + "" + "function showLessRows" + entityName + "(){" + "$('#showMoreTable" + entityName + "').attr('style','display:none');"
                        + "$('#showMoreDiv" + entityName + "').removeAttr('style');" + "$('#showLessDiv" + entityName
                        + "').attr('style','display:none');" + "$('#showMoreDiv" + entityName + "').css('margin','5px 20px');"
                        + "return false;}</script>");
            }
            else
            {
                logger.info(" Customfields are not configured in the 'Customfields' table for entity " + entityName);
            }
        }
        catch (RuntimeException e)
        {
            throw e;
        }
        catch (Exception e)
        {
            logger.error(e.getMessage());
            logger.debug(e);
        }
        return SKIP_BODY;
    }


    /**
     * Searches for model classes by a given entity name and returns the associated class
     * name. This method is typically used to map entity names to their corresponding
     * model class names as part of the application's data layer abstraction.
     *
     * @param entity2 The name of the entity to search for.
     * @return The class name of the model associated with the given entity name, or null
     *         if not found.
     *
     * @AIGeneratedComment.
     */
    private String findModelClassesByName(String entity2)
    {
        String fqdnClassName = StringPool.BLANK;
        switch (entity2)
        {
            case "Affiliates" : {
                fqdnClassName = "com.alepo.se.crm.reseller.model.Affiliates";
                break;
            }
            case "Plan" : {
                fqdnClassName = "com.alepo.se.crm.pc.model.Plan";
                break;
            }
            case "Subscriber" : {
                fqdnClassName = "com.alepo.se.crm.subscriber.model.Subscriber";
                break;
            }
            case "SubscriberDetail" : {
                fqdnClassName = "com.alepo.se.crm.subscriber.model.SubscriberDetail";
                break;
            }
            case "SystemConfigurations" : {
                fqdnClassName = "com.alepo.se.administrator.model.SystemConfigurations";
                break;
            }
            case "SystemUserExtended" : {
                fqdnClassName = "com.alepo.se.extension.model.SystemUserExtended";
                break;
            }
            case "AAAUsers" : {
                fqdnClassName = "com.alepo.aaa.ems.server.model.AAAUsers";
                break;
            }
            case "TroubleTickets" : {
                fqdnClassName = "com.alepo.se.crm.tt.model.TroubleTickets";
                break;
            }
        }
        return fqdnClassName;
    }


    /**
     * Retrieves a custom formatted element based on the provided entity and record value.
     * This method considers user's role-based access control to determine the visibility
     * and editability of the custom field within the generated element.
     *
     * @param entity The CustomFieldsEntity object containing metadata about the custom
     *            field.
     * @param recordValue The current value of the custom field for the given record.
     * @param request The ServletRequest object providing request information for HTTP
     *            servlets.
     * @param roleBasedAccess The RoleBasedAccess object containing the access control
     *            rules for the current user.
     * @return A String representing the custom formatted HTML element.
     *
     * @AIGeneratedComment.
     */
    private String getCustomElement(CustomFieldsEntity entity, String recordValue, ServletRequest request, RoleBasedAccess roleBasedAccess)
    {
        String returnElement = "";
        String fieldClasses = "";
        String expressionString = "";
        String requiredFont = "";
        String roleBaseAccessString = entity.getFieldName();
        if (!(roleBasedAccess.isShowable(roleBaseAccessString)))
        {
            return "";
        }
        if (recordValue == null || "null".equalsIgnoreCase(recordValue))
        {
            recordValue = "";
        }
        if (StringUtils.isNotEmpty(entity.getValidation()))
        {
            if (entity.getValidation().equals("regex"))
            {
                expressionString = " expression = '" + entity.getExpression() + "' ";
                fieldClasses += " RegularExpression";
            }
            else
            {
                fieldClasses += " " + entity.getValidation();
            }
        }
        if (entity.getFieldtype() == null || entity.getFieldtype().equalsIgnoreCase("text"))
        {
            if (entity.getRequired())
            {
                fieldClasses += " required";
                if (requiredFont.equals(""))
                {
                    requiredFont = "<font color=\"red\">*</font>";
                }
            }
            int fieldLenth = entity.getFieldLength() == 0 ? 250 : entity.getFieldLength();
            String readOnly = "";
            if (entity.isReadonly())
            {
                readOnly = "readonly='readonly'";
            }
            returnElement += "<input type='text' maxchars='" + fieldLenth + "' " + readOnly + " size='30' name='" + entity.getFieldName()
                    + "' class='" + " " + fieldClasses + "' " + " value=\"" + recordValue.replace("`", "&#96;").replace("\"", "&quot;") + "\""
                    + expressionString + "/>";
        }
        else if (entity.getFieldtype().equalsIgnoreCase("textarea"))
        {
            if (entity.getRequired())
            {
                fieldClasses += " required";
                if (requiredFont.equals(""))
                {
                    requiredFont = "<font color=\"red\">*</font>";
                }
            }
            int fieldLenth = entity.getFieldLength() == 0 ? 250 : entity.getFieldLength();
            returnElement += "<textarea maxchars='" + fieldLenth + "' name='" + entity.getFieldName() + "' class='" + " " + fieldClasses + "' "
                    + expressionString + ">" + recordValue + "</textarea>";
        }
        else if (entity.getFieldtype().equalsIgnoreCase("select"))
        {
            String[] keyVals = entity.getFieldvalues().split(",", -1);
            StringBuilder ele = new StringBuilder("<select name='" + entity.getFieldName() + "' class='" + " " + fieldClasses + "' " + ">");
            for (String keyVal : keyVals)
            {
                String[] valOption = keyVal.split("=", -1);
                if (valOption.length == 2)
                {
                    ele.append("<option value='" + valOption[0].trim() + "' "
                            + (valOption[0].trim().equalsIgnoreCase(recordValue) ? " selected='selected'" : "") + ">" + valOption[1]);
                    ele.append("</option>");
                }
            }
            ele.append("</select>");
            returnElement = ele.toString();
        }
        else if (entity.getFieldtype().equalsIgnoreCase("date"))
        {
            returnElement += "<input type='text' size='30' name='" + entity.getFieldName() + "' class='dateTime " + " " + fieldClasses + "' "
                    + " value='" + recordValue + "'" + expressionString + "/>";
        }
        else
        {
            if (entity.getRequired())
            {
                fieldClasses += " required";
                if (requiredFont.equals(""))
                {
                    requiredFont = "<font color=\"red\">*</font>";
                }
            }
            int fieldLenth = entity.getFieldLength() == 0 ? 250 : entity.getFieldLength();
            returnElement += "<input type='text'  maxchars='" + fieldLenth + "' size='30' name='" + entity.getFieldName() + "' class='" + " "
                    + fieldClasses + "' " + " value=\"" + recordValue.replace("`", "&#96;").replace("\"", "&quot;") + "\"" + expressionString + "/>";
        }
        String returnString = "<div class=\"row\"><label for='" + entity.getFieldlabel() + "'>"
                + LanguageUtil.get(request.getLocale(), entity.getFieldlabel()) + requiredFont + " </label></div> ";
        returnString += "<div class=\"row pb-2\">" + returnElement + "</div>";
        return returnString;
    }
}
