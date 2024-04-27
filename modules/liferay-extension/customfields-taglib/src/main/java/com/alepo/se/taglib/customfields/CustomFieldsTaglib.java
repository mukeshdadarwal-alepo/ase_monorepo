/*
 * Alepo Copyright
 */
package com.alepo.se.taglib.customfields;

import com.alepo.se.administrator.model.CustomFieldsEntity;
import com.alepo.se.administrator.service.CustomFieldsEntityLocalServiceUtil;
import com.alepo.se.administrator.service.CustomQueryLocalServiceUtil;
import com.alepo.se.administrator.service.persistence.CustomFieldsEntityPK;
import com.alepo.se.taglib.util.FetchRoles;
import com.alepo.se.taglib.util.PortletMapClass;
import com.alepo.se.taglib.util.RoleBasedAccess;
import com.alepo.se.taglib.util.TagInf;
import com.alepo.se.workflow.utils.AjaxHelper;
import com.alepo.se.workflow.utils.UIHelper;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.language.LanguageUtil;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.util.PortalUtil;

import java.lang.reflect.Method;
import java.util.List;

import javax.portlet.RenderResponse;
import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.TagSupport;

import org.apache.commons.lang.StringUtils;


/**
 * The class CustomFieldsTaglib allows to create custom tag fields which can be used in
 * JSP.
 * 
 */
@SuppressWarnings("serial")
public class CustomFieldsTaglib extends TagSupport implements TagInf
{

    /** The entity. */
    private String entity;
    /** The record id. */
    private String recordId;
    /** The logger. */
    private Log logger = LogFactoryUtil.getLog(this.getClass());


    /**
     * Sets the entity.
     *
     * @param entity the new entity
     */
    public void setEntity(String entity)
    {
        this.entity = entity;
    }


    /**
     * Returns the entity.
     *
     * @return the entity
     */
    public String getEntity()
    {
        return entity;
    }


    /**
     * Returns the record id.
     *
     * @return the record id
     */
    public String getRecordId()
    {
        return recordId;
    }


    /**
     * Sets the record id.
     *
     * @param recordId the new record id
     */
    public void setRecordId(String recordId)
    {
        this.recordId = recordId;
    }


    /*
     * (non-Javadoc)
     * 
     * @see javax.servlet.jsp.tagext.TagSupport#doStartTag()
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    @Override
    public int doStartTag() throws JspException
    {
        try
        {
            logger.debug("Entity to get fields =" + entity + ", record id =" + recordId);
            String entity1 = findModelClassesByName(entity);
            String entityName = Class.forName(entity1).getSimpleName();
            Class entityUtilClass = Class
                    .forName(AjaxHelper.getServicePackage(Class.forName(entity1).getPackage().getName()) + entityName + "LocalServiceUtil");
            Method getMethod = null;
            Class returnType = UIHelper.getMethod(Class.forName(entity1), "primaryKey").getReturnType();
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
            String query = String.format(
                    "SELECT fieldName from customFieldsEntity where entityName ='%s' and enabled='1' order by orderNumber,fieldName", entityName);
            List<Object> items = CustomQueryLocalServiceUtil.queryResultSet(query, null, null, null);
            if (items.size() > 0)
            {
                String plns1 = "";
                HttpServletRequest request = (HttpServletRequest) pageContext.getRequest();
                RenderResponse renderResponse = (RenderResponse) pageContext.getAttribute("renderResponse");
                if (request != null)
                {
                    plns1 = renderResponse.getNamespace();
                }
                User user = PortalUtil.getUser(request);
                PortletMapClass portletMapClass = FetchRoles.getPortletMapClass(getPortletId(request), request, user);
                RoleBasedAccess roleBasedAccess = new RoleBasedAccess(portletMapClass);
                JspWriter out = pageContext.getOut();
                out.println("<div class=\"row px-4\">");
                out.println("<div class=\"col-sm-6 pb-2\">");
                // logger.debug(record.toString());
                int i = 1;
                for (Object fieldObj : items)
                {
                    CustomFieldsEntity entity = CustomFieldsEntityLocalServiceUtil
                            .getCustomFieldsEntity(new CustomFieldsEntityPK(entityName, String.valueOf(fieldObj)));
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
                                + "();return false;\" >Show More</a></div>");
                        out.println("<div class=\"row px-4\"  id=\"showMoreTable" + entityName + "\" style=\"display:none\">");
                        out.println("<div class=\"col-sm-6 pb-2 taglib-search-iterator\">");
                    }
                }
                out.println("</div></div>");
                out.println(
                        "<div id=\"showLessDiv" + entityName + "\" style=\"display:none\"> <a href=\"#\" id=\"showLessLink\" onClick=\"showLessRows"
                                + entityName + "();return false;\" >Show Less</a></div>");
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
     * Returns the custom element.
     *
     * @param entity the entity
     * @param recordValue the record value
     * @param request the request
     * @return the custom element
     */
    private String getCustomElement(CustomFieldsEntity entity, String recordValue, ServletRequest request, RoleBasedAccess roleBasedAccess)
    {
        String returnElement = "";
        String fieldClasses = "";
        String expressionString = "";
        String requiredFont = "";
        String roleBaseAccessString = entity.getFieldName();
        // logger.debug(roleBaseAccessString);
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
                    + "' class='" + " " + fieldClasses + "' " + " value=\"" + recordValue + "\"" + expressionString + "/>";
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
                    + fieldClasses + "' " + " value=\"" + recordValue + "\"" + expressionString + "/>";
        }
        String returnString = "<div class=\"row\"><label for='" + entity.getFieldlabel() + "'>" + LanguageUtil.get(request.getLocale(), entity.getFieldlabel()) + requiredFont
                + " </label></div> ";
        returnString += "<div class=\"row pb-2\">" + returnElement + "</div>";
        return returnString;
    }
}
